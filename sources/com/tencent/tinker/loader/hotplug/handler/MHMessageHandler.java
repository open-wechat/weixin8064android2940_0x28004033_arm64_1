package com.tencent.tinker.loader.hotplug.handler;

import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.Message;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tinker.loader.hotplug.IncrementComponentManager;
import com.tencent.tinker.loader.hotplug.interceptor.HandlerMessageInterceptor;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.ShareReflectUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* loaded from: classes11.dex */
public class MHMessageHandler implements HandlerMessageInterceptor.MessageHandler {
    private static final int LAUNCH_ACTIVITY;
    private static final String TAG = "Tinker.MHMsgHndlr";
    private final Context mContext;

    static {
        int i16 = 100;
        if (Build.VERSION.SDK_INT < 27) {
            try {
                i16 = ShareReflectUtil.findField(Class.forName("android.app.ActivityThread$H"), "LAUNCH_ACTIVITY").getInt(null);
            } catch (Throwable unused) {
            }
        }
        LAUNCH_ACTIVITY = i16;
    }

    public MHMessageHandler(Context context) {
        Context baseContext;
        while ((context instanceof ContextWrapper) && (baseContext = ((ContextWrapper) context).getBaseContext()) != null) {
            context = baseContext;
        }
        this.mContext = context;
    }

    private <T> void copyInstanceFields(T t16, T t17) throws SecurityException {
        if (t16 == null || t17 == null) {
            return;
        }
        for (Class<?> superclass = t16.getClass(); !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                if (!field.isSynthetic() && !Modifier.isStatic(field.getModifiers())) {
                    if (!field.isAccessible()) {
                        field.setAccessible(true);
                    }
                    try {
                        field.set(t17, field.get(t16));
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    private void fixActivityScreenOrientation(Object obj, int i16) {
        if (i16 == -1) {
            i16 = 2;
        }
        try {
            Object obj2 = ShareReflectUtil.findField(obj, "token").get(obj);
            Object objInvoke = ShareReflectUtil.findMethod(Class.forName("android.app.ActivityManagerNative"), "getDefault", (Class<?>[]) new Class[0]).invoke(null, new Object[0]);
            ShareReflectUtil.findMethod(objInvoke, "setRequestedOrientation", (Class<?>[]) new Class[]{IBinder.class, Integer.TYPE}).invoke(objInvoke, obj2, Integer.valueOf(i16));
        } catch (Throwable th6) {
            ShareTinkerLog.e(TAG, "Failed to fix screen orientation.", th6);
        }
    }

    private void fixStubActivityInfo(ActivityInfo activityInfo, ActivityInfo activityInfo2) throws SecurityException {
        copyInstanceFields(activityInfo2, activityInfo);
    }

    @Override // com.tencent.tinker.loader.hotplug.interceptor.HandlerMessageInterceptor.MessageHandler
    public boolean handleMessage(Message message) {
        if (message.what == LAUNCH_ACTIVITY) {
            try {
                Object obj = message.obj;
                if (obj == null) {
                    ShareTinkerLog.w(TAG, "msg: [" + message.what + "] has no 'obj' value.", new Object[0]);
                    return false;
                }
                Intent intent = (Intent) ShareReflectUtil.findField(obj, "intent").get(obj);
                if (intent == null) {
                    ShareTinkerLog.w(TAG, "cannot fetch intent from message received by mH.", new Object[0]);
                    return false;
                }
                ShareIntentUtil.fixIntentClassLoader(intent, this.mContext.getClassLoader());
                ComponentName componentName = (ComponentName) intent.getParcelableExtra(EnvConsts.INTENT_EXTRA_OLD_COMPONENT);
                if (componentName == null) {
                    ShareTinkerLog.w(TAG, "oldComponent was null, start " + intent.getComponent() + " next.", new Object[0]);
                    return false;
                }
                ActivityInfo activityInfo = (ActivityInfo) ShareReflectUtil.findField(obj, "activityInfo").get(obj);
                if (activityInfo == null) {
                    return false;
                }
                ActivityInfo activityInfoQueryActivityInfo = IncrementComponentManager.queryActivityInfo(componentName.getClassName());
                if (activityInfoQueryActivityInfo == null) {
                    ShareTinkerLog.e(TAG, "Failed to query target activity's info, perhaps the target is not hotpluged component. Target: " + componentName.getClassName(), new Object[0]);
                    return false;
                }
                fixActivityScreenOrientation(obj, activityInfoQueryActivityInfo.screenOrientation);
                fixStubActivityInfo(activityInfo, activityInfoQueryActivityInfo);
                intent.setComponent(componentName);
                intent.removeExtra(EnvConsts.INTENT_EXTRA_OLD_COMPONENT);
            } catch (Throwable th6) {
                ShareTinkerLog.e(TAG, "exception in handleMessage.", th6);
            }
        }
        return false;
    }
}

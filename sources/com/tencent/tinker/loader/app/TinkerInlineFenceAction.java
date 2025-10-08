package com.tencent.tinker.loader.app;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Message;

/* loaded from: classes11.dex */
public final class TinkerInlineFenceAction {
    public static final int ACTION_GET_ASSETS = 9;
    public static final int ACTION_GET_BASE_CONTEXT = 8;
    public static final int ACTION_GET_CLASSLOADER = 7;
    public static final int ACTION_GET_RESOURCES = 10;
    public static final int ACTION_GET_SYSTEM_SERVICE = 11;
    public static final int ACTION_GET_THEME = 13;
    public static final int ACTION_MZ_NIGHTMODE_USE_OF = 12;
    public static final int ACTION_ON_BASE_CONTEXT_ATTACHED = 1;
    public static final int ACTION_ON_CONFIGURATION_CHANGED = 3;
    public static final int ACTION_ON_CREATE = 2;
    public static final int ACTION_ON_LOW_MEMORY = 5;
    public static final int ACTION_ON_TERMINATE = 6;
    public static final int ACTION_ON_TRIM_MEMORY = 4;

    public static AssetManager callGetAssets(Handler handler, AssetManager assetManager) throws Throwable {
        Message messageObtain;
        try {
            messageObtain = Message.obtain(handler, 9, assetManager);
        } catch (Throwable th6) {
            th = th6;
            messageObtain = null;
        }
        try {
            handler.handleMessage(messageObtain);
            AssetManager assetManager2 = (AssetManager) messageObtain.obj;
            messageObtain.recycle();
            return assetManager2;
        } catch (Throwable th7) {
            th = th7;
            messageObtain.recycle();
            throw th;
        }
    }

    public static Context callGetBaseContext(Handler handler, Context context) throws Throwable {
        Message messageObtain;
        try {
            messageObtain = Message.obtain(handler, 8, context);
        } catch (Throwable th6) {
            th = th6;
            messageObtain = null;
        }
        try {
            handler.handleMessage(messageObtain);
            Context context2 = (Context) messageObtain.obj;
            messageObtain.recycle();
            return context2;
        } catch (Throwable th7) {
            th = th7;
            messageObtain.recycle();
            throw th;
        }
    }

    public static ClassLoader callGetClassLoader(Handler handler, ClassLoader classLoader) throws Throwable {
        Message messageObtain;
        try {
            messageObtain = Message.obtain(handler, 7, classLoader);
        } catch (Throwable th6) {
            th = th6;
            messageObtain = null;
        }
        try {
            handler.handleMessage(messageObtain);
            ClassLoader classLoader2 = (ClassLoader) messageObtain.obj;
            messageObtain.recycle();
            return classLoader2;
        } catch (Throwable th7) {
            th = th7;
            messageObtain.recycle();
            throw th;
        }
    }

    public static Resources callGetResources(Handler handler, Resources resources) throws Throwable {
        Message messageObtain;
        try {
            messageObtain = Message.obtain(handler, 10, resources);
        } catch (Throwable th6) {
            th = th6;
            messageObtain = null;
        }
        try {
            handler.handleMessage(messageObtain);
            Resources resources2 = (Resources) messageObtain.obj;
            messageObtain.recycle();
            return resources2;
        } catch (Throwable th7) {
            th = th7;
            messageObtain.recycle();
            throw th;
        }
    }

    public static Object callGetSystemService(Handler handler, String str, Object obj) {
        Message messageObtain = null;
        try {
            messageObtain = Message.obtain(handler, 11, new Object[]{str, obj});
            handler.handleMessage(messageObtain);
            return messageObtain.obj;
        } finally {
            messageObtain.recycle();
        }
    }

    public static Resources.Theme callGetTheme(Handler handler, Resources.Theme theme) throws Throwable {
        Message messageObtain;
        try {
            messageObtain = Message.obtain(handler, 13, theme);
        } catch (Throwable th6) {
            th = th6;
            messageObtain = null;
        }
        try {
            handler.handleMessage(messageObtain);
            Resources.Theme theme2 = (Resources.Theme) messageObtain.obj;
            messageObtain.recycle();
            return theme2;
        } catch (Throwable th7) {
            th = th7;
            messageObtain.recycle();
            throw th;
        }
    }

    public static int callMZNightModeUseOf(Handler handler) throws Throwable {
        Message messageObtain;
        try {
            messageObtain = Message.obtain(handler, 12);
        } catch (Throwable th6) {
            th = th6;
            messageObtain = null;
        }
        try {
            handler.handleMessage(messageObtain);
            int iIntValue = ((Integer) messageObtain.obj).intValue();
            messageObtain.recycle();
            return iIntValue;
        } catch (Throwable th7) {
            th = th7;
            messageObtain.recycle();
            throw th;
        }
    }

    public static void callOnBaseContextAttached(Handler handler, Context context) throws Throwable {
        Message messageObtain;
        try {
            messageObtain = Message.obtain(handler, 1, context);
        } catch (Throwable th6) {
            th = th6;
            messageObtain = null;
        }
        try {
            handler.handleMessage(messageObtain);
            messageObtain.recycle();
        } catch (Throwable th7) {
            th = th7;
            messageObtain.recycle();
            throw th;
        }
    }

    public static void callOnConfigurationChanged(Handler handler, Configuration configuration) throws Throwable {
        Message messageObtain;
        try {
            messageObtain = Message.obtain(handler, 3, configuration);
        } catch (Throwable th6) {
            th = th6;
            messageObtain = null;
        }
        try {
            handler.handleMessage(messageObtain);
            messageObtain.recycle();
        } catch (Throwable th7) {
            th = th7;
            messageObtain.recycle();
            throw th;
        }
    }

    public static void callOnCreate(Handler handler) throws Throwable {
        Message messageObtain;
        try {
            messageObtain = Message.obtain(handler, 2);
        } catch (Throwable th6) {
            th = th6;
            messageObtain = null;
        }
        try {
            handler.handleMessage(messageObtain);
            messageObtain.recycle();
        } catch (Throwable th7) {
            th = th7;
            messageObtain.recycle();
            throw th;
        }
    }

    public static void callOnLowMemory(Handler handler) throws Throwable {
        Message messageObtain;
        try {
            messageObtain = Message.obtain(handler, 5);
        } catch (Throwable th6) {
            th = th6;
            messageObtain = null;
        }
        try {
            handler.handleMessage(messageObtain);
            messageObtain.recycle();
        } catch (Throwable th7) {
            th = th7;
            messageObtain.recycle();
            throw th;
        }
    }

    public static void callOnTerminate(Handler handler) throws Throwable {
        Message messageObtain;
        try {
            messageObtain = Message.obtain(handler, 6);
        } catch (Throwable th6) {
            th = th6;
            messageObtain = null;
        }
        try {
            handler.handleMessage(messageObtain);
            messageObtain.recycle();
        } catch (Throwable th7) {
            th = th7;
            messageObtain.recycle();
            throw th;
        }
    }

    public static void callOnTrimMemory(Handler handler, int i16) {
        Message messageObtain = null;
        try {
            messageObtain = Message.obtain(handler, 4, Integer.valueOf(i16));
            handler.handleMessage(messageObtain);
        } finally {
            messageObtain.recycle();
        }
    }
}

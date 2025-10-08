package com.tencent.tinker.loader.hotplug.handler;

import android.content.ComponentName;
import android.content.Intent;
import com.tencent.tinker.loader.hotplug.IncrementComponentManager;
import com.tencent.tinker.loader.hotplug.interceptor.ServiceBinderInterceptor;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class PMSInterceptHandler implements ServiceBinderInterceptor.BinderInvocationHandler {
    private static final String TAG = "Tinker.PMSIntrcptHndlr";

    private Object handleGetActivityInfo(Object obj, Method method, Object[] objArr) throws Throwable {
        ComponentName componentName;
        Class<?>[] exceptionTypes = method.getExceptionTypes();
        try {
            Object objInvoke = method.invoke(obj, objArr);
            if (objInvoke != null) {
                return objInvoke;
            }
            int i16 = 0;
            while (true) {
                if (i16 >= objArr.length) {
                    componentName = null;
                    break;
                }
                if (objArr[i16] instanceof ComponentName) {
                    ShareTinkerLog.i(TAG, "locate componentName field of " + method.getName() + " done at idx: " + i16, new Object[0]);
                    componentName = (ComponentName) objArr[i16];
                    break;
                }
                i16++;
            }
            if (componentName != null) {
                return IncrementComponentManager.queryActivityInfo(componentName.getClassName());
            }
            ShareTinkerLog.w(TAG, "failed to locate componentName field of " + method.getName() + ", notice any crashes or mistakes after resolve works.", new Object[0]);
            return null;
        } catch (InvocationTargetException e16) {
            e = e16;
            Throwable targetException = e.getTargetException();
            if (exceptionTypes != null && exceptionTypes.length > 0) {
                if (targetException != null) {
                    throw targetException;
                }
                throw e;
            }
            Object[] objArr2 = new Object[1];
            if (targetException != null) {
                e = targetException;
            }
            objArr2[0] = e;
            ShareTinkerLog.e(TAG, "unexpected exception.", objArr2);
            return null;
        } catch (Throwable th6) {
            ShareTinkerLog.e(TAG, "unexpected exception.", th6);
            return null;
        }
    }

    private Object handleResolveIntent(Object obj, Method method, Object[] objArr) throws Throwable {
        Intent intent;
        Class<?>[] exceptionTypes = method.getExceptionTypes();
        try {
            Object objInvoke = method.invoke(obj, objArr);
            if (objInvoke != null) {
                return objInvoke;
            }
            ShareTinkerLog.w(TAG, "failed to resolve activity in base package, try again in patch package.", new Object[0]);
            int i16 = 0;
            while (true) {
                if (i16 >= objArr.length) {
                    intent = null;
                    break;
                }
                if (objArr[i16] instanceof Intent) {
                    ShareTinkerLog.i(TAG, "locate intent field of " + method.getName() + " done at idx: " + i16, new Object[0]);
                    intent = (Intent) objArr[i16];
                    break;
                }
                i16++;
            }
            if (intent != null) {
                return IncrementComponentManager.resolveIntent(intent);
            }
            ShareTinkerLog.w(TAG, "failed to locate intent field of " + method.getName() + ", notice any crashes or mistakes after resolve works.", new Object[0]);
            return null;
        } catch (InvocationTargetException e16) {
            e = e16;
            Throwable targetException = e.getTargetException();
            if (exceptionTypes != null && exceptionTypes.length > 0) {
                if (targetException != null) {
                    throw targetException;
                }
                throw e;
            }
            Object[] objArr2 = new Object[1];
            if (targetException != null) {
                e = targetException;
            }
            objArr2[0] = e;
            ShareTinkerLog.e(TAG, "unexpected exception.", objArr2);
            return null;
        } catch (Throwable th6) {
            ShareTinkerLog.e(TAG, "unexpected exception.", th6);
            return null;
        }
    }

    @Override // com.tencent.tinker.loader.hotplug.interceptor.ServiceBinderInterceptor.BinderInvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        return "getActivityInfo".equals(name) ? handleGetActivityInfo(obj, method, objArr) : "resolveIntent".equals(name) ? handleResolveIntent(obj, method, objArr) : method.invoke(obj, objArr);
    }
}

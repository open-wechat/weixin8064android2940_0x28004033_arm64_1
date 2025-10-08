package com.tencent.liteav.live;

import com.tencent.rtmp.ui.TXCloudVideoView;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static Method f28023a;

    /* renamed from: b, reason: collision with root package name */
    private static Method f28024b;

    static {
        try {
            Method declaredMethod = TXCloudVideoView.class.getDeclaredMethod("setShowLogCallback", WeakReference.class);
            f28023a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = TXCloudVideoView.class.getDeclaredMethod("isShowLogEnabled", new Class[0]);
            f28024b = declaredMethod2;
            declaredMethod2.setAccessible(true);
        } catch (Exception unused) {
        }
    }

    public static boolean a(TXCloudVideoView tXCloudVideoView) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (tXCloudVideoView == null) {
            return false;
        }
        try {
            Object objInvoke = f28024b.invoke(tXCloudVideoView, new Object[0]);
            if (objInvoke != null && (objInvoke instanceof Boolean)) {
                return ((Boolean) objInvoke).booleanValue();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static void a(TXCloudVideoView tXCloudVideoView, WeakReference<TXCloudVideoView.b> weakReference) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (tXCloudVideoView == null) {
            return;
        }
        try {
            f28023a.invoke(tXCloudVideoView, weakReference);
        } catch (Exception unused) {
        }
    }
}

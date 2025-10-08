package fh;

import com.tencent.matrix.hook.jnihook.JniHookJni;
import java.lang.reflect.Method;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import vi.j;

/* loaded from: classes10.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f229222d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws NoSuchMethodException, SecurityException {
        int iInitJniHookByPlaceHolderMethod;
        try {
            JniHookJni.jniPlaceHolder();
            Method placeHolderMethod = JniHookJni.class.getDeclaredMethod("jniPlaceHolder", new Class[0]);
            o.f(placeHolderMethod, "placeHolderMethod");
            iInitJniHookByPlaceHolderMethod = JniHookJni.initJniHookByPlaceHolderMethod(placeHolderMethod);
        } catch (NoSuchMethodException e16) {
            j.f("Matrix.JniHookJni", "initJniHook err:" + e16, new Object[0]);
            iInitJniHookByPlaceHolderMethod = -1;
        }
        return Integer.valueOf(iInitJniHookByPlaceHolderMethod);
    }
}

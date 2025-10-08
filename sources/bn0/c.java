package bn0;

import android.hardware.camera2.CaptureResult;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static Constructor f17109a;

    public static final CaptureResult.Key a(String name, Class klass) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        o.g(name, "name");
        o.g(klass, "klass");
        try {
            if (f17109a == null) {
                Constructor constructor = CaptureResult.Key.class.getConstructor(String.class, klass.getClass());
                f17109a = constructor;
                o.d(constructor);
                constructor.setAccessible(true);
            }
            try {
                Constructor constructor2 = f17109a;
                o.d(constructor2);
                Object objNewInstance = constructor2.newInstance(name, klass);
                o.e(objNewInstance, "null cannot be cast to non-null type android.hardware.camera2.CaptureResult.Key<T of com.tencent.mm.media.widget.camera2.effect.result.WCResultKeyCreator.resultKey>");
                return (CaptureResult.Key) objNewInstance;
            } catch (Exception e16) {
                e16.getMessage();
                return null;
            }
        } catch (NoSuchMethodException e17) {
            e17.getMessage();
            return null;
        }
    }
}

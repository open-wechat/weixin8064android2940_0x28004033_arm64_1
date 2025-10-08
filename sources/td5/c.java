package td5;

import java.lang.reflect.Field;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.p1;

/* loaded from: classes8.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public static final c f363786d = new c();

    public c() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = p1.class.getDeclaredField("c");
            declaredField.setAccessible(true);
            d.a(declaredField);
            return declaredField;
        } catch (NoSuchFieldException e16) {
            d.b(e16);
            return null;
        }
    }
}

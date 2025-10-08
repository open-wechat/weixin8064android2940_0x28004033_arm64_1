package td5;

import java.lang.reflect.Field;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public static final a f363784d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = Field.class.getDeclaredField("modifiers");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (NoSuchFieldException e16) {
            d.b(e16);
            return null;
        }
    }
}

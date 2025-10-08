package ph1;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.reflect.Field;

/* loaded from: classes6.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h1 f327179d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(h1 h1Var) {
        super(0);
        this.f327179d = h1Var;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField = o9.i.class.getDeclaredField("f");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(this.f327179d);
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<*>");
        return (BottomSheetBehavior) obj;
    }
}

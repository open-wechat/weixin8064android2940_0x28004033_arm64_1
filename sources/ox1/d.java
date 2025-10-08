package ox1;

import android.view.View;
import java.lang.ref.WeakReference;
import wq4.pm6;

/* loaded from: classes14.dex */
public final class d implements ie0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f323010a;

    public d(e eVar) {
        this.f323010a = eVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if (obj == null || !(obj instanceof View) || objArr == null || objArr.length < 2) {
            return;
        }
        Object obj2 = objArr[0];
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj2).intValue();
        Object obj3 = objArr[1];
        kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        ((Boolean) obj3).booleanValue();
        e eVar = this.f323010a;
        if (iIntValue > 0 || eVar.f323012b != -1) {
            eVar.f323012b = iIntValue;
            pm6 pm6Var = new pm6();
            String str4 = "Horizontal-Scroll-" + iIntValue;
            pm6Var.f407502d = str4;
            pm6Var.f407503e = str4;
            pm6Var.f407504f = str4;
            WeakReference weakReference = fx1.a.a().f233981c;
            Object obj4 = weakReference == null ? null : weakReference.get();
            String name = obj4 != null ? obj4.getClass().getName() : null;
            if (name != null) {
                str = name;
            }
            pm6Var.f407505g = str;
            pm6Var.f407506h = obj.getClass().getName();
            g gVar = g.f323015e;
            pm6Var.f407507i = 10;
            View view = (View) obj;
            pm6Var.f407508m = view.hashCode();
            pm6Var.f407509n = view.hashCode();
            pm6Var.f407510o = System.currentTimeMillis();
            pm6Var.f407516u = 1;
            pm6Var.f407512q = iIntValue;
            f fVar = eVar.f323011a;
            if (fVar != null) {
                ((j) fVar).a(view, pm6Var);
            }
        }
    }
}

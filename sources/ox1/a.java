package ox1;

import android.view.MotionEvent;
import wk5.n0;

/* loaded from: classes11.dex */
public final class a implements ie0.b {

    /* renamed from: a */
    public final /* synthetic */ c f323003a;

    public a(c cVar) {
        this.f323003a = cVar;
    }

    @Override // ie0.b
    public void a(String str, String str2, String str3, String str4, String str5, Object obj, Object obj2) {
        if (this.f323003a.f323007b == 0) {
            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            if (bool != null) {
                bool.booleanValue();
                c.f323005e = bool.booleanValue();
            }
        }
    }

    @Override // ie0.b
    public void b(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        boolean z16 = false;
        Object obj2 = objArr != null ? objArr[0] : null;
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type android.view.MotionEvent");
        int action = ((MotionEvent) obj2).getAction();
        c cVar = this.f323003a;
        cVar.f323007b = action;
        if (cVar.f323007b == 0) {
            cVar.getClass();
            Boolean boolValueOf = str != null ? Boolean.valueOf(n0.y(str, "$OnTouchListener", false)) : null;
            if (boolValueOf != null && boolValueOf.booleanValue() && kotlin.jvm.internal.o.b(str2, "onTouch") && kotlin.jvm.internal.o.b(str3, "(Landroid/view/View;Landroid/view/MotionEvent;)Z")) {
                z16 = true;
            }
            c.f323005e = z16;
        }
    }
}

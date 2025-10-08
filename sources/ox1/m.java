package ox1;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes14.dex */
public final class m implements ie0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f323036a;

    public m(o oVar) {
        this.f323036a = oVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
        o oVar = this.f323036a;
        if (oVar.f323043f && obj != null && (obj instanceof View) && obj2 != null && (obj2 instanceof Boolean) && ((Boolean) obj2).booleanValue()) {
            oVar.f323043f = false;
            o.a(oVar, (View) obj, str, obj, g.f323015e);
        }
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if (objArr != null) {
            if (objArr.length == 0) {
                return;
            }
            Object obj2 = objArr[0];
            if (obj2 instanceof MotionEvent) {
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type android.view.MotionEvent");
                this.f323036a.f323043f = ((MotionEvent) obj2).getAction() == 0;
            }
        }
    }
}

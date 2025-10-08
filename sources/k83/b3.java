package k83;

import android.widget.TextView;

/* loaded from: classes12.dex */
public final class b3 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ g3 f287313d;

    public b3(g3 g3Var) {
        this.f287313d = g3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        m83.b0 b0Var;
        m83.a0 a0Var;
        String str = (String) obj;
        g3 g3Var = this.f287313d;
        o83.a aVar = g3Var.f287411t;
        if (aVar != null && (b0Var = aVar.f317321f) != null && (a0Var = b0Var.f303374h) != null) {
            a0Var.b();
        }
        if (g3Var.f287409r.length() == 0) {
            ((TextView) ((oh5.n) g3Var.f287407p).getValue()).setText(str);
        }
    }
}

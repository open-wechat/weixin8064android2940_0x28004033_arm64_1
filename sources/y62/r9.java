package y62;

import org.json.JSONException;
import wq4.dp1;

/* loaded from: classes.dex */
public final class r9 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t9 f431617a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dp1 f431618b;

    public r9(t9 t9Var, dp1 dp1Var) {
        this.f431617a = t9Var;
        this.f431618b = dp1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) throws JSONException {
        t9.N3(this.f431617a, 7, this.f431618b.getString(0), null, null, 12, null);
        ah0.v.T(500L, new q9(this.f431617a));
    }
}

package cc2;

import org.json.JSONException;
import pp2.qa;

/* loaded from: classes.dex */
public final class n9 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Integer f22470a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o9 f22471b;

    public n9(Integer num, o9 o9Var) {
        this.f22470a = num;
        this.f22471b = o9Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) throws JSONException {
        c7.f22139a.b(4, 0, 1, z16 ? 2 : 3, this.f22470a);
        md2.k4.f304092a.U2(z16);
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.q1 q1Var = yc2.q1.f434310q;
        oh5.l[] lVarArr = new oh5.l[1];
        lVarArr[0] = new oh5.l("button_click_type", z16 ? "1" : "0");
        qa.j5(qaVar, q1Var, ph5.c1.k(lVarArr), null, null, null, null, false, 124, null);
        dc2.e.e(this.f22471b, false, 1, null);
    }
}

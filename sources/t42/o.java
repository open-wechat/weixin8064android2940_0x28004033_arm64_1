package t42;

import java.util.Map;
import wq4.al2;

/* loaded from: classes.dex */
public final class o implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f361123a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f361124b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ al2 f361125c;

    public o(long j16, Object obj, al2 al2Var) {
        this.f361123a = j16;
        this.f361124b = obj;
        this.f361125c = al2Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t(this.f361123a));
        lVarArr[1] = new oh5.l("report_extra_data", this.f361124b);
        al2 al2Var = this.f361125c;
        lVarArr[2] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[3] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[4] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        return ph5.c1.j(lVarArr);
    }
}

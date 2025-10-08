package t42;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Map;
import wq4.al2;

/* loaded from: classes2.dex */
public final class j implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ al2 f360995a;

    /* renamed from: b */
    public final /* synthetic */ long f360996b;

    /* renamed from: c */
    public final /* synthetic */ y42.l0 f360997c;

    /* renamed from: d */
    public final /* synthetic */ Object f360998d;

    /* renamed from: e */
    public final /* synthetic */ boolean f360999e;

    public j(al2 al2Var, long j16, y42.l0 l0Var, Object obj, boolean z16) {
        this.f360995a = al2Var;
        this.f360996b = j16;
        this.f360997c = l0Var;
        this.f360998d = obj;
        this.f360999e = z16;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[7];
        al2 al2Var = this.f360995a;
        lVarArr[0] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[1] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[2] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(this.f360996b));
        BaseFinderFeed baseFinderFeed = this.f360997c.f429616f;
        lVarArr[4] = new oh5.l("session_buffer", baseFinderFeed != null ? baseFinderFeed.c0() : null);
        lVarArr[5] = new oh5.l("biz_bypass_data", this.f360998d);
        lVarArr[6] = new oh5.l("button_status", Boolean.valueOf(this.f360999e));
        return ph5.c1.j(lVarArr);
    }
}

package ri2;

import bv4.n0;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import lq1.v;
import oh5.f0;
import ph5.c1;
import wq4.al2;

/* loaded from: classes14.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f346356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f346357e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(h hVar, al2 al2Var) {
        super(0);
        this.f346356d = hVar;
        this.f346357e = al2Var;
    }

    @Override // di5.a
    public Object invoke() {
        bv4.m mVarC = n0.c(v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        h hVar = this.f346356d;
        oh5.l lVar = new oh5.l("feed_id", ah0.v.t(hVar.f346338o));
        oh5.l lVar2 = new oh5.l("jank", Integer.valueOf(hVar.f()));
        oh5.l lVar3 = new oh5.l("big_jank", Integer.valueOf(hVar.c()));
        oh5.l lVar4 = new oh5.l("stutter", Float.valueOf(hVar.g()));
        oh5.l lVar5 = new oh5.l(V2TXJSAdapterConstants.PUSHER_KEY_FPS, Integer.valueOf(hVar.e()));
        oh5.l lVar6 = new oh5.l("display_fps", Integer.valueOf(hVar.f346325b));
        oh5.l lVar7 = new oh5.l(oa.b.SCORE, 0);
        oh5.l lVar8 = new oh5.l("duration_ms", Long.valueOf(hVar.d()));
        al2 al2Var = this.f346357e;
        ((kq1.a) ((v) mVarC)).lc("end_scroll_in_feed", c1.j(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, new oh5.l("finder_tab_context_id", al2Var.getString(2)), new oh5.l("finder_context_id", al2Var.getString(1)), new oh5.l("comment_scene", Integer.valueOf(al2Var.getInteger(5)))), 34937);
        return f0.f319900a;
    }
}

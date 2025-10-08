package om2;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import im2.e0;
import wq4.v04;

/* loaded from: classes2.dex */
public final class m extends km2.e {

    /* renamed from: h */
    public e30 f320977h;

    /* renamed from: i */
    public final String f320978i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(e30 draftItem) {
        super("draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f320977h = draftItem;
        this.f320978i = "LogPost.FinderDraftPrepareStage";
    }

    @Override // lm2.g
    public int a() {
        return 1;
    }

    @Override // lm2.m
    public void d(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void e(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    @Override // km2.e
    public lm2.g j() {
        String str = "start localId:" + this.f320977h.field_localId;
        String str2 = this.f320978i;
        m2.j(str2, str, null);
        e30 e30VarO0 = ((w6) n0.c(w6.class)).Wc().O0(this.f320977h.field_localId);
        if (e30VarO0 == null) {
            m2.j(str2, "draftItem is deleted, " + this.f320977h.E0(), null);
            return new c(this.f320977h, 1);
        }
        m2.j(str2, "refresh draftItem, " + this.f320977h.E0(), null);
        this.f320977h = e30VarO0;
        v04 postInfo = e30VarO0.getPostInfo();
        a20 a20Var = a20.f118939a;
        if (((Boolean) a20Var.P0().p()).booleanValue() && m2.g() >= 0) {
            m2.j(str2, "debug failed", null);
            a20Var.P0().m();
            return new a(this.f320977h, -1, -1, "failed for debug");
        }
        e0 e0Var = e0.f270956a;
        if (e0Var.l(postInfo)) {
            return new a(this.f320977h, -1, -1, "try to post this feed too many times!");
        }
        boolean zIsLongVideo = this.f320977h.y0().isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 17L, 1L);
        if (zIsLongVideo) {
            if ((1718 == 1718 ? 1719L : 0L) > 0) {
                g0Var.B(1718 == 1718 ? 1719L : 0L, 17L, 1L);
            }
        }
        e0Var.t(this.f320977h);
        m2.j(str2, "try post need upload task " + this.f320977h.field_localId, null);
        if (this.f320977h.y0().getFinderObject().getObjectDesc() == null) {
            return new l(this.f320977h, null);
        }
        im2.q.f271016a.n(this.f320977h);
        if (((w6) n0.c(w6.class)).Wc().O0(this.f320977h.field_localId) != null) {
            return ((Boolean) ((o32.g) ((oh5.n) c70.A).getValue()).p()).booleanValue() ? new i(this.f320977h) : new h(this.f320977h);
        }
        m2.j(str2, "post before mediaprocess cancel because feed is deleted", null);
        return new c(this.f320977h, 1);
    }
}

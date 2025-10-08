package om2;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import im2.e0;
import wq4.v04;

/* loaded from: classes2.dex */
public final class y extends km2.e {

    /* renamed from: h */
    public final e30 f321032h;

    /* renamed from: i */
    public final String f321033i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(e30 draftItem) {
        super("draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        this.f321032h = draftItem;
        this.f321033i = "LogPost.MvDraftPrepareStage";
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
        StringBuilder sb6 = new StringBuilder("start localId:");
        e30 e30Var = this.f321032h;
        sb6.append(e30Var.field_localId);
        String string = sb6.toString();
        String str = this.f321033i;
        m2.j(str, string, null);
        v04 postInfo = e30Var.getPostInfo();
        a20 a20Var = a20.f118939a;
        if (((Boolean) a20Var.P0().p()).booleanValue() && m2.g() >= 0) {
            m2.j(str, "debug failed", null);
            a20Var.P0().m();
            return new a(e30Var, -1, -1, "failed for debug");
        }
        e0 e0Var = e0.f270956a;
        if (e0Var.l(postInfo)) {
            return new a(e30Var, -1, -1, "try to post this feed too many times!");
        }
        boolean zIsLongVideo = e30Var.y0().isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 17L, 1L);
        if (zIsLongVideo) {
            if ((1718 == 1718 ? 1719L : 0L) > 0) {
                g0Var.B(1718 == 1718 ? 1719L : 0L, 17L, 1L);
            }
        }
        e0Var.t(e30Var);
        im2.q.f271016a.n(e30Var);
        if (((w6) n0.c(w6.class)).Wc().O0(e30Var.field_localId) != null) {
            return new x(e30Var);
        }
        m2.j(str, "post before mediaprocess cancel because feed is deleted", null);
        return new c(e30Var, 1);
    }
}

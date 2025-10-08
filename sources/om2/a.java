package om2;

import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import im2.e0;

/* loaded from: classes2.dex */
public final class a extends lm2.d {

    /* renamed from: e, reason: collision with root package name */
    public final e30 f320900e;

    /* renamed from: f, reason: collision with root package name */
    public final int f320901f;

    /* renamed from: g, reason: collision with root package name */
    public final int f320902g;

    /* renamed from: h, reason: collision with root package name */
    public final String f320903h;

    /* renamed from: i, reason: collision with root package name */
    public final String f320904i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e30 draftItem, int i16, int i17, String errMsg) {
        super("draft_" + draftItem.field_localId);
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f320900e = draftItem;
        this.f320901f = i16;
        this.f320902g = i17;
        this.f320903h = errMsg;
        this.f320904i = "LogPost.FinderDraftFailedStage";
    }

    @Override // lm2.g
    public int a() {
        return 100;
    }

    @Override // lm2.a
    public void c() {
        StringBuilder sb6 = new StringBuilder("post failed, localId:");
        e30 e30Var = this.f320900e;
        sb6.append(e30Var.field_localId);
        sb6.append(", errType %d, errCode %d, errMsg %s");
        m2.s(this.f320904i, sb6.toString(), Integer.valueOf(this.f320901f), Integer.valueOf(this.f320902g), this.f320903h);
        e30Var.field_localFlag = (e30Var.field_localFlag | 2) & (-2);
        dl2.n.f214857a.b(e30Var);
        fk2.y.f230689a.a(e30Var);
        e0 e0Var = e0.f270956a;
        ah0.v.V(new im2.t(e30Var.field_localId, false));
        boolean zIsLongVideo = e30Var.y0().isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1718L, 16L, 1L);
        if (zIsLongVideo) {
            g0Var.B(1719L, 16L, 1L);
        }
    }
}

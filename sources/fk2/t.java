package fk2;

import com.tencent.mm.plugin.finder.storage.ld0;
import java.util.Map;

/* loaded from: classes2.dex */
public final class t implements oq1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f230624a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lq1.v f230625b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f230626c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f230627d;

    public t(c75.s0 s0Var, lq1.v vVar, u uVar, String str) {
        this.f230624a = s0Var;
        this.f230625b = vVar;
        this.f230626c = uVar;
        this.f230627d = str;
    }

    @Override // oq1.b
    public final void a(long j16, String str, Map map) {
        ld0 ld0Var;
        sf2.y0 y0Var = (sf2.y0) this.f230624a.f20435i;
        boolean z16 = false;
        if (y0Var != null && (ld0Var = y0Var.f355659d) != null && ld0Var.p1()) {
            z16 = true;
        }
        if (z16) {
            u uVar = this.f230626c;
            ((kq1.a) this.f230625b).gc(uVar.f230652e, str, ph5.c1.j(new oh5.l("feed_id", this.f230627d), new oh5.l("expose_time_ms", Long.valueOf(j16 - uVar.f230651d)), new oh5.l("promotion_buffer", uVar.f230653f)), 1, false);
        }
    }
}

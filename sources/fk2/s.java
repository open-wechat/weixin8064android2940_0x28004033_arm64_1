package fk2;

import com.tencent.mm.plugin.finder.storage.ld0;
import java.util.Map;

/* loaded from: classes2.dex */
public final class s implements oq1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f230596a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f230597b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ lq1.v f230598c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f230599d;

    public s(c75.s0 s0Var, u uVar, lq1.v vVar, String str) {
        this.f230596a = s0Var;
        this.f230597b = uVar;
        this.f230598c = vVar;
        this.f230599d = str;
    }

    @Override // oq1.b
    public final void a(long j16, String str, Map map) {
        ld0 ld0Var;
        sf2.y0 y0Var = (sf2.y0) this.f230596a.f20435i;
        boolean z16 = false;
        if (y0Var != null && (ld0Var = y0Var.f355659d) != null && ld0Var.p1()) {
            z16 = true;
        }
        if (z16) {
            u uVar = this.f230597b;
            uVar.f230651d = j16;
            ((kq1.a) this.f230598c).gc(uVar.f230652e, str, ph5.c1.j(new oh5.l("feed_id", this.f230599d), new oh5.l("promotion_buffer", uVar.f230653f)), 1, false);
        }
    }
}

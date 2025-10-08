package bu0;

import r53.i3;

/* loaded from: classes7.dex */
public class w0 implements ht4.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f17964d;

    public w0(a1 a1Var) {
        this.f17964d = a1Var;
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (obj == null || !(obj instanceof String)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportLocation", "onNotifyChange obj not String event:%d stg:%s obj:%s", Integer.valueOf(i16), y0Var, obj);
            return;
        }
        a1 a1Var = this.f17964d;
        if (a1Var.f17785a.equals((String) obj) && a1Var.f17786b == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportLocation", "contactStgUpdate, %s", a1Var.f17785a);
            a1Var.f(a1Var.f17785a);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().e(a1Var.f17791g);
        }
    }
}

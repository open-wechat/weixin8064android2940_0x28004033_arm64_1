package j85;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.voip.model.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.o;
import u75.t2;
import wq4.op6;

/* loaded from: classes13.dex */
public final class f extends n {

    /* renamed from: r */
    public final e f278563r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e floatCardManager) {
        super(floatCardManager);
        o.g(floatCardManager, "floatCardManager");
        this.f278563r = floatCardManager;
    }

    @Override // com.tencent.mm.plugin.voip.model.n
    public void B() {
        super.B();
        this.f278563r.D = false;
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public boolean a() {
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public boolean d(boolean z16) {
        t2 t2Var = t2.f371180d;
        return t2.f371189p;
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public boolean f() {
        op6 op6Var = this.f166710n;
        return op6Var != null && op6Var.f406726m == 1;
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public void h(op6 roomInfo) {
        o.g(roomInfo, "roomInfo");
        t2 t2Var = t2.f371180d;
        t2Var.f(!f(), true);
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        t2.u(t2Var, context, false, this.f278563r.A, false, 10, null);
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public void i(op6 roomInfo) {
        o.g(roomInfo, "roomInfo");
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public boolean isEnable() {
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_ilink_new_incoming, true);
        m2.j("MicroMsg.ILinkVoIPNewInComingFloatCardManager", "clicfg_android_ilink_new_incoming value:" + zNa, null);
        return zNa;
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public void j(int i16, op6 roomInfo) {
        o.g(roomInfo, "roomInfo");
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public boolean n(boolean z16) {
        t2 t2Var = t2.f371180d;
        return z75.c.f442582e;
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public void o() {
    }

    @Override // com.tencent.mm.plugin.voip.model.n
    public void s() {
        t2.f371180d.f(!f(), true);
    }
}

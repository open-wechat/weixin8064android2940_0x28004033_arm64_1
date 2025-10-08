package ix4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nt0.kc;
import pb3.o0;
import ph5.c1;
import ph5.e1;
import ph5.n0;

@ym.c(exportInterface = k0.class)
/* loaded from: classes7.dex */
public final class c0 extends com.tencent.mm.ui.chatting.component.a implements k0 {

    /* renamed from: e */
    public boolean f274989e;

    /* renamed from: f */
    public z f274990f = new z();

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        this.f274990f.f275055c = kc.c();
        z zVar = this.f274990f;
        m2.j("MicroMsg.ChattingMonitorComponent", "initMs:" + zVar.f275053a + ",onListFirstLayout:" + zVar.f275054b + ",exitAnimEndMs:" + zVar.f275055c + ",cost:" + Math.max(zVar.f275054b - zVar.f275053a, 0L) + "ms,loadingHasShow:" + zVar.f275057e + ",stage:" + n0.e0(e1.t(e0.b(zVar.f275056d)), null, null, null, 0, null, y.f275052d, 31, null), null);
        boolean z16 = hi5.e.f262034d.d(1000) == 0;
        m2.j("MicroMsg.ChattingMonitorComponent", "hitSampling: " + z16, null);
        if (z16 || this.f274990f.f275057e) {
            z zVar2 = this.f274990f;
            Map mapK = c1.k(new oh5.l("initMs", Long.valueOf(zVar2.f275053a)), new oh5.l("firstFrameShowMs", Long.valueOf(zVar2.f275054b)), new oh5.l("exitAnimEndMs", Long.valueOf(zVar2.f275055c)), new oh5.l("cost", Long.valueOf(Math.max(zVar2.f275054b - zVar2.f275053a, 0L))), new oh5.l("loadingHasShow", Boolean.valueOf(zVar2.f275057e)));
            mapK.putAll(e0.b(zVar2.f275056d));
            String strG1 = x8.G1(this.f186947d.v());
            kotlin.jvm.internal.o.f(strG1, "secPrint(...)");
            mapK.put("talker", strG1);
            ml.a.a("chatting_msg_load_rpt", mapK);
        }
    }

    @Override // ym.d
    public void P(o0 o0Var) {
        if (this.f274989e) {
            return;
        }
        this.f274989e = true;
        this.f186947d.f315257e.Y();
    }

    @Override // ym.d
    public void Y() {
        i0("onFirstDataLoadFinsih", hy4.m.ACTION_ENTER);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        z zVar = new z();
        this.f274990f = zVar;
        zVar.f275053a = kc.c();
        this.f274989e = false;
    }

    @Override // ym.d
    public void b0() {
        this.f274990f.f275054b = kc.c();
        i0("onListFirstLayout", hy4.m.ACTION_ENTER);
    }

    public void i0(String stage, hy4.m mVar) {
        kotlin.jvm.internal.o.g(stage, "stage");
        if (mVar != hy4.m.ACTION_ENTER) {
            return;
        }
        m2.j("MicroMsg.ChattingMonitorComponent", "recordMsgLoad[" + stage + ']', null);
        this.f274990f.f275056d.put(stage, Long.valueOf(kc.c()));
    }
}

package te1;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.p27;
import wq4.q27;

/* loaded from: classes13.dex */
public final class s implements vw.h {
    @Override // vw.h
    public void a() {
        m2.j("MicroMsg.WMPFVoip.WMPFVoipCallInManager", "onInterruptBegin", null);
        f fVar = t.f363835c;
        if (fVar != null) {
            String roomId = fVar.f363803b;
            kotlin.jvm.internal.o.g(roomId, "roomId");
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            p27 p27Var = new p27();
            p27Var.f407017e = 9;
            p27Var.f407016d = roomId;
            lVar.f66574a = p27Var;
            lVar.f66575b = new q27();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaruntime/updatenativevoiproomstatus";
            lVar.f66577d = 5036;
            c3.d(lVar.a(), se1.a.f354985d, true);
        }
        t tVar = t.f363833a;
        tVar.c();
        tVar.d();
    }

    @Override // vw.h
    public void b() {
        m2.j("MicroMsg.WMPFVoip.WMPFVoipCallInManager", "onInterruptEnd", null);
    }
}

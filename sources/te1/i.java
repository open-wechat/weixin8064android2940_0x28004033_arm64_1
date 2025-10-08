package te1;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.p27;
import wq4.q27;

/* loaded from: classes13.dex */
public final class i implements l5 {

    /* renamed from: a, reason: collision with root package name */
    public static final i f363821a = new i();

    @Override // com.tencent.mm.sdk.platformtools.l5
    public final void a(int i16) {
        if (i16 == 2) {
            m2.j("MicroMsg.WMPFVoip.WMPFVoipCallInManager", "phone calling broke voip calling", null);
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
                t tVar = t.f363833a;
                tVar.c();
                tVar.d();
            }
        }
    }
}

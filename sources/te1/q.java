package te1;

import bv4.n0;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.p27;
import wq4.q27;

/* loaded from: classes13.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f363829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f363830e;

    public q(int i16, String str) {
        this.f363829d = i16;
        this.f363830e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.WMPFVoip.WMPFVoipCallInManager", "Timeout Reason[didn't accept the call in " + this.f363829d + " seconds]", null);
        t.f363833a.c();
        String roomId = this.f363830e;
        kotlin.jvm.internal.o.g(roomId, "roomId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        p27 p27Var = new p27();
        p27Var.f407017e = 10;
        p27Var.f407016d = roomId;
        lVar.f66574a = p27Var;
        lVar.f66575b = new q27();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaruntime/updatenativevoiproomstatus";
        lVar.f66577d = 5036;
        c3.d(lVar.a(), se1.a.f354985d, true);
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).f(41);
    }
}

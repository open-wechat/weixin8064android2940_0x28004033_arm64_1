package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.kd;
import wq4.oh5;
import wq4.ok1;
import wq4.ts4;
import wq4.vl1;
import wq4.wl1;

/* loaded from: classes3.dex */
public final class r extends qp2.j {

    /* renamed from: t */
    public final String f267348t;

    public /* synthetic */ r(long j16, long j17, com.tencent.mm.protobuf.g gVar, String str, int i16, String str2, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        this(j16, j17, gVar, str, (i17 & 16) != 0 ? 2 : i16, (i17 & 32) != 0 ? null : str2, (i17 & 64) != 0 ? false : z16);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        wl1 resp = (wl1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(" thread=");
        sb6.append(Thread.currentThread());
        sb6.append(" resp = ");
        Object obj = (ok1) resp.getCustom(1);
        if (obj == null) {
            obj = "";
        }
        sb6.append(ah0.b0.g(obj));
        m2.j(this.f267348t, sb6.toString(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(long j16, long j17, com.tencent.mm.protobuf.g liveCookies, String nonceId, int i16, String str, boolean z16) {
        super(null, null, 2, null);
        kotlin.jvm.internal.o.g(liveCookies, "liveCookies");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        this.f267348t = "Finder.CgiFinderLiveGetGameTeamInfo";
        vl1 vl1Var = new vl1();
        vl1Var.set(1, i4.f235504a.a(4159));
        vl1Var.set(2, Long.valueOf(j16));
        vl1Var.set(3, Long.valueOf(j17));
        vl1Var.set(4, liveCookies);
        vl1Var.set(5, nonceId);
        vl1Var.set(6, np2.c.f(this.f338750n));
        vl1Var.set(7, Integer.valueOf(i16));
        ts4 ts4Var = new ts4();
        ts4Var.set(0, Boolean.valueOf(z16));
        ts4Var.set(1, str);
        vl1Var.set(8, ts4Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = vl1Var;
        wl1 wl1Var = new wl1();
        wl1Var.set(0, new kd());
        kd kdVar = (kd) wl1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = wl1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetgameteaminfo";
        lVar.f66577d = 4159;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveGetGameTeamInfo", "init feedId:" + j16 + ", liveId:" + j17 + ", nonceId:" + nonceId + ", liveCookies size:" + liveCookies.f181696a.length, null);
    }
}

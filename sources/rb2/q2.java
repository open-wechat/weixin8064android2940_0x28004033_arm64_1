package rb2;

import com.tencent.midas.data.APMidasPluginInfo;
import g32.i4;
import java.util.LinkedList;
import wq4.kd;
import wq4.ll1;
import wq4.ml1;
import wq4.oh5;
import wq4.pd3;
import wq4.px1;
import wq4.tx1;
import wq4.vd3;
import wq4.z15;

/* loaded from: classes.dex */
public final class q2 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final px1 f344035u;

    /* renamed from: v, reason: collision with root package name */
    public final String f344036v;

    /* renamed from: w, reason: collision with root package name */
    public final ll1 f344037w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(tb2.e buContext, px1 coverInfo) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(coverInfo, "coverInfo");
        this.f344035u = coverInfo;
        this.f344036v = "Finder.CgiUpdateRedPacketCoverInfo";
        ll1 ll1Var = new ll1();
        this.f344037w = ll1Var;
        ll1Var.set(1, i4.f235504a.a(8259));
        ll1Var.set(2, ((zd2.v0) buContext.a(zd2.v0.class)).f444185n);
        String strF = np2.c.f(this.f338750n);
        if (strF != null) {
            strF = (strF.length() == 0) ^ true ? strF : null;
            if (strF != null) {
                ll1Var.set(3, strF);
            }
        }
        ll1Var.set(4, new com.tencent.mm.protobuf.g(((zd2.x0) buContext.a(zd2.x0.class)).f444314n));
        ll1Var.set(5, Long.valueOf(((zd2.x0) buContext.a(zd2.x0.class)).f444313m));
        ll1Var.set(6, Long.valueOf(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0)));
        LinkedList linkedList = new LinkedList();
        pd3 pd3Var = new pd3();
        pd3Var.set(0, 1);
        pd3Var.set(1, new com.tencent.mm.protobuf.g(coverInfo.toByteArray()));
        linkedList.add(pd3Var);
        ll1Var.set(7, linkedList);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ll1Var;
        ml1 ml1Var = new ml1();
        ml1Var.set(0, new kd());
        kd kdVar = (kd) ml1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ml1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetextrainfo";
        lVar.f66577d = 8259;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiUpdateRedPacketCoverInfo", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        String string;
        ml1 resp = (ml1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = "[onCgiBack] scene:" + this.f344037w.getLong(6) + ",errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread();
        String str3 = this.f344036v;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (i16 == 0 && i17 == 0) {
            LinkedList list = resp.getList(1);
            kotlin.jvm.internal.o.f(list, "getGet_resp_list(...)");
            vd3 vd3Var = (vd3) ph5.n0.X(list);
            if (vd3Var != null) {
                tx1 tx1Var = new tx1();
                com.tencent.mm.protobuf.g byteString = vd3Var.getByteString(2);
                byte[] bArrG = byteString != null ? byteString.g() : null;
                if (bArrG != null) {
                    try {
                        tx1Var.parseFrom(bArrG);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(str3, "status = " + ah0.b0.b(tx1Var), null);
                LinkedList list2 = this.f344035u.getList(0);
                kotlin.jvm.internal.o.f(list2, "getInfos(...)");
                z15 z15Var = (z15) ph5.n0.X(list2);
                if (z15Var == null || (string = z15Var.getString(2)) == null) {
                    return;
                }
                ld2.f0 f0Var = ld2.f0.f297609a;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRedPacketCache", "[saveStatus] status:" + ah0.b0.g(tx1Var) + ", url:" + string, null);
                ld2.f0.f297610b.put(string, tx1Var);
            }
        }
    }
}

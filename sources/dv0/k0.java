package dv0;

import java.util.LinkedList;
import java.util.List;
import wq4.ao3;
import wq4.bo3;
import wq4.t13;
import wq4.u13;

/* loaded from: classes8.dex */
public class k0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f216360d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f216361e;

    public k0(List list, long j16, bo3 bo3Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new t13();
        lVar.f66575b = new u13();
        lVar.f66576c = "/cgi-bin/mmo2o-bin/getbeaconspushmessage";
        lVar.f66577d = 1708;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f216361e = oVarA;
        t13 t13Var = (t13) oVarA.f66620a.f66594a;
        t13Var.f410389d.addAll(list);
        t13Var.f410391f = j16;
        t13Var.f410390e = bo3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetBeaconsPushMessage", "[kevinkma]getBeaconsPushMessageReq.beacons.size:%d", Integer.valueOf(t13Var.f410389d.size()));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f216360d = u0Var;
        return dispatch(sVar, this.f216361e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1708;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetBeaconsPushMessage", "[kevinkma][NetSceneGetBeaconsPushMessage]:netId:%s,errType:%s,errCode:%s,errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f216360d.onSceneEnd(i17, i18, str, this);
        t13 t13Var = (t13) this.f216361e.f66620a.f66594a;
        LinkedList linkedList = t13Var.f410389d;
        ao3 ao3Var = (ao3) linkedList.get(0);
        bo3 bo3Var = t13Var.f410390e;
        u13 u13Var = (u13) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12659, 1, Integer.valueOf(linkedList.size()), ao3Var.f394936d, Integer.valueOf(ao3Var.f394937e), Integer.valueOf(ao3Var.f394938f), String.valueOf(bo3Var.f395778d), String.valueOf(bo3Var.f395779e), 1, Integer.valueOf(u13Var.f411225g));
        } else if (u13Var.f411225g != 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12659, 1, Integer.valueOf(linkedList.size()), ao3Var.f394936d, Integer.valueOf(ao3Var.f394937e), Integer.valueOf(ao3Var.f394938f), String.valueOf(bo3Var.f395778d), String.valueOf(bo3Var.f395779e), 2, Integer.valueOf(u13Var.f411225g));
        }
    }
}

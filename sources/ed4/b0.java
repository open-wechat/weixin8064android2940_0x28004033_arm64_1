package ed4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.voip.model.g1;
import com.tencent.mm.plugin.voip.model.h3;
import com.tencent.mm.plugin.voip.model.i3;
import com.tencent.mm.plugin.voip.model.j3;
import com.tencent.mm.plugin.voip.model.l1;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.LinkedList;
import nt0.w1;
import rg0.j1;
import wq4.aq6;
import wq4.bq6;
import wq4.gp6;
import wq4.hp6;
import wq4.hq6;
import wq4.nh5;
import wq4.sq6;
import wq4.tq6;
import wq4.uq6;

/* loaded from: classes13.dex */
public class b0 implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f220536d;

    public b0(c0 c0Var) {
        this.f220536d = c0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        g1 g1Var;
        boolean z16;
        aq6 aq6Var;
        nd4.d0.c("MicroMsg.NetSceneVoipSync", "onSceneEnd type:" + n1Var.getType() + " errType:" + i16 + " errCode:" + i17);
        c0 c0Var = this.f220536d;
        l1 l1Var = c0Var.f220548g.f166478x.Q1;
        l1Var.getClass();
        l1Var.g((long) ((int) (System.currentTimeMillis() - l1Var.O)));
        g1 g1Var2 = c0Var.f220548g;
        if (i16 != 0) {
            nd4.d0.b("MicroMsg.NetSceneVoipSync", "VoipSync Failed, type:" + n1Var.getType() + " errType:" + i16 + " errCode:" + i17);
            if (i16 == 4) {
                try {
                    uq6 uq6Var = (uq6) c0Var.N();
                    if (uq6Var.f411884d != g1Var2.f166478x.f166832q) {
                        nd4.d0.b("MicroMsg.NetSceneVoipSync", "syncOnSceneEnd: recv roomId %d " + uq6Var.f411884d + " != current roomid %d " + g1Var2.f166478x.f166832q);
                        return;
                    }
                } catch (Exception unused) {
                }
                l1 l1Var2 = g1Var2.f166478x.Q1;
                l1Var2.f166682s = 3;
                l1Var2.f166663a = 11;
                l1Var2.f166666c = i17;
                l1Var2.f166665b = i17;
                if (i16 == 1) {
                    l1Var2.f166676m = 8;
                } else {
                    l1Var2.f166676m = 99;
                }
                g1Var2.v(1, -9004, "", 3);
                return;
            }
            return;
        }
        j3 j3Var = g1Var2.B;
        j3Var.getClass();
        m2.j("MicroMsg.Voip.VoipSyncHandle", "____VoipSyncResp", null);
        g1 g1Var3 = j3Var.f166638a;
        g1Var3.F = false;
        c0 c0Var2 = (c0) n1Var;
        uq6 uq6Var2 = (uq6) c0Var2.N();
        byte[] bArr = g1Var3.C;
        if (bArr == null) {
            return;
        }
        v2protocal v2protocalVar = g1Var3.f166478x;
        v2protocalVar.parseSyncKeyBuff(bArr, bArr.length);
        int i18 = v2protocalVar.field_statusSyncKey;
        int i19 = v2protocalVar.field_relayDataSyncKey;
        int i26 = v2protocalVar.field_connectingStatusKey;
        v2protocalVar.parseSyncKeyBuff(uq6Var2.f411885e.f405660f.g(), uq6Var2.f411885e.f405658d);
        int i27 = v2protocalVar.field_statusSyncKey;
        int i28 = v2protocalVar.field_relayDataSyncKey;
        int i29 = v2protocalVar.field_connectingStatusKey;
        m2.j("MicroMsg.Voip.VoipSyncHandle", "VoipSyncResp: oldStatusSyncKey:" + i18 + " oldRelayDataSyncKey:" + i19 + " oldConnectingStatusSyncKey:" + i26, null);
        m2.j("MicroMsg.Voip.VoipSyncHandle", "VoipSyncResp: newStatusSyncKey:" + i27 + " newRelayDataSyncKey:" + i28 + " newConnectingStatusSyncKey:" + i29, null);
        g1Var3.C = uq6Var2.f411885e.f405660f.g();
        StringBuilder sb6 = new StringBuilder("voipSync response: continueflag=");
        sb6.append(uq6Var2.f411887g);
        m2.j("MicroMsg.Voip.VoipSyncHandle", sb6.toString(), null);
        LinkedList linkedList = uq6Var2.f411886f.f400955e;
        if (linkedList != null && linkedList.size() != 0) {
            m2.j("MicroMsg.Voip.VoipSyncHandle", " syncOnSceneEnd cmdlist size" + linkedList.size(), null);
            m2.j("MicroMsg.Voip.VoipSyncHandle", " syncOnSceneEnd cmdlist size:" + linkedList.size() + ",selector = " + ((tq6) c0Var2.f220545d.f66620a.f66594a).f410957i, null);
            int i36 = 0;
            while (i36 < linkedList.size()) {
                gp6 gp6Var = (gp6) linkedList.get(i36);
                int i37 = gp6Var.f400141d;
                LinkedList linkedList2 = linkedList;
                m2.j("MicroMsg.Voip.VoipSyncHandle", "__parse sync resp, item cmdid:" + i37, null);
                if (i37 == 1) {
                    if (i27 > i18) {
                        if (v2protocalVar.f166832q == 0) {
                            nd4.d0.b("MicroMsg.Voip.VoipSyncHandle", "voipSyncStatus ignored , roomid = 0");
                        } else {
                            try {
                                sq6 sq6Var = (sq6) new sq6().parseFrom(gp6Var.f400142e.f405660f.g());
                                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onVoipSyncStatus in...from user=" + gp6Var.f400143f + ",itemStatus =  " + sq6Var.f410113e);
                                j3Var.c(sq6Var, 3);
                                g1Var = g1Var3;
                            } catch (IOException e16) {
                                m2.n("MicroMsg.Voip.VoipSyncHandle", e16, "", new Object[0]);
                            }
                            i36++;
                            linkedList = linkedList2;
                            g1Var3 = g1Var;
                        }
                    }
                    g1Var = g1Var3;
                } else if (i37 == 2) {
                    if (i28 <= i19) {
                        g1Var = g1Var3;
                    } else {
                        if (v2protocalVar.f166832q == 0) {
                            nd4.d0.b("MicroMsg.Voip.VoipSyncHandle", "RelayData ignored , roomid = 0");
                        } else {
                            try {
                                hq6 hq6Var = (hq6) new hq6().parseFrom(gp6Var.f400142e.f405660f.g());
                                nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "onVoipSyncRelayData ...relayType = " + hq6Var.f400975d + ",from user = " + gp6Var.f400143f);
                                int i38 = hq6Var.f400975d;
                                if (i38 == 5) {
                                    j1.e().j(new i3(j3Var, hq6Var));
                                } else {
                                    bq6 bq6Var = j3Var.f166639b;
                                    if (i38 == 3) {
                                        g1Var3.M(hq6Var.f400976e.f405660f.g());
                                        nh5 nh5Var = hq6Var.f400976e;
                                        if (nh5Var != null && nh5Var.f405660f != null) {
                                            bq6Var.f395832e = hq6Var;
                                        }
                                    } else if (i38 == 2) {
                                        g1Var3.N(hq6Var.f400976e.f405660f.g());
                                        nh5 nh5Var2 = hq6Var.f400976e;
                                        if (nh5Var2 != null && nh5Var2.f405660f != null) {
                                            bq6Var.f395831d = hq6Var;
                                        }
                                    } else if (i38 == 1) {
                                        g1Var3.f166478x.f166853x = hq6Var.f400976e.f405660f.g();
                                        g1Var3.o();
                                    } else if (i38 == 6) {
                                        try {
                                            aq6Var = (aq6) new aq6().parseFrom(hq6Var.f400976e.f405660f.g());
                                            z16 = false;
                                        } catch (IOException e17) {
                                            z16 = false;
                                            m2.n("MicroMsg.Voip.VoipSyncHandle", e17, "", new Object[0]);
                                            aq6Var = null;
                                        }
                                        if (aq6Var != null) {
                                            j3 j3Var2 = g1Var3.B;
                                            j3Var2.getClass();
                                            g1Var = g1Var3;
                                            j1.e().j(new h3(j3Var2, aq6Var, z16));
                                        }
                                    }
                                }
                            } catch (IOException e18) {
                                g1Var = g1Var3;
                                m2.n("MicroMsg.Voip.VoipSyncHandle", e18, "", new Object[0]);
                            }
                        }
                        g1Var = g1Var3;
                    }
                    i36++;
                    linkedList = linkedList2;
                    g1Var3 = g1Var;
                } else {
                    g1Var = g1Var3;
                    if (i37 == 3 && i29 > i26) {
                        if (v2protocalVar.f166832q == 0) {
                            m2.e("MicroMsg.Voip.VoipSyncHandle", "voipSync(ClientStatus) ignored , roomid = 0", null);
                        } else {
                            try {
                                nh5 nh5Var3 = new nh5();
                                nh5Var3.b(gp6Var.f400142e.f405660f.g());
                                if (gp6Var.f400143f.equals(w1.s())) {
                                    nd4.d0.b("MicroMsg.Voip.VoipSyncHandle", "svr response: local connecting status changed.");
                                } else {
                                    j3Var.b(nh5Var3);
                                }
                            } catch (IOException e19) {
                                m2.n("MicroMsg.Voip.VoipSyncHandle", e19, "", new Object[0]);
                            }
                        }
                    }
                    i36++;
                    linkedList = linkedList2;
                    g1Var3 = g1Var;
                }
                i36++;
                linkedList = linkedList2;
                g1Var3 = g1Var;
            }
        }
        m2.j("MicroMsg.Voip.VoipSyncHandle", "__parse sync resp end", null);
        hp6 hp6Var = j3Var.f166640c;
        if ((hp6Var == null || hp6Var.f400954d <= 0) && j3Var.f166641d <= 0) {
            return;
        }
        j3Var.a(null, false, 7);
    }
}

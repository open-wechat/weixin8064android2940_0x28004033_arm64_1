package dv0;

import com.tencent.mm.storage.d3;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import r53.i3;
import wq4.ef;
import wq4.ff;
import wq4.vc4;
import wq4.wc4;

/* loaded from: classes4.dex */
public class j0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final List f216345d;

    /* renamed from: e */
    public final List f216346e = new LinkedList();

    /* renamed from: f */
    public final int f216347f;

    /* renamed from: g */
    public final int f216348g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f216349h;

    /* renamed from: i */
    public com.tencent.mm.modelbase.o f216350i;

    /* renamed from: m */
    public final int f216351m;

    /* renamed from: n */
    public final int f216352n;

    /* renamed from: o */
    public final List f216353o;

    public j0(List list, int i16, int i17, int i18) {
        LinkedList linkedList = new LinkedList();
        this.f216353o = linkedList;
        this.f216345d = list;
        this.f216347f = i16;
        this.f216348g = i17;
        this.f216352n = list.size();
        this.f216351m = i18;
        linkedList.addAll(list);
    }

    public ff K() {
        return (ff) this.f216350i.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        int i16;
        this.f216349h = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchmodcontacttype";
        lVar.f66577d = 3990;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66574a = new ef();
        lVar.f66575b = new ff();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f216350i = oVarA;
        ef efVar = (ef) oVarA.f66620a.f66594a;
        efVar.f398148e = new LinkedList();
        int i17 = 0;
        while (true) {
            int i18 = this.f216351m;
            i16 = this.f216347f;
            if (i17 >= i18) {
                break;
            }
            List list = this.f216345d;
            if (list.size() <= 0) {
                break;
            }
            vc4 vc4Var = new vc4();
            vc4Var.f412404d = (String) list.remove(0);
            vc4Var.f412405e = i16;
            vc4Var.f412406f = this.f216348g;
            efVar.f398148e.add(vc4Var);
            i17++;
        }
        efVar.f398147d = efVar.f398148e.size();
        if (i16 == 134217728 || i16 == 33554432) {
            efVar.f398149f = 1;
        }
        return dispatch(sVar, this.f216350i, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3990;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchModContactType", "errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        int i19 = 0;
        if (i17 == 0 && i18 == 0) {
            Iterator it = ((ff) this.f216350i.f66621b.f66604a).f399017e.iterator();
            while (it.hasNext()) {
                wc4 wc4Var = (wc4) it.next();
                if (com.tencent.mm.sdk.platformtools.m2.k()) {
                    int i26 = wc4Var.f413287d;
                    String str2 = wc4Var.f413288e.f412404d;
                }
                if (wc4Var.f413287d == 0) {
                    rg0.j1.i();
                    d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(wc4Var.f413288e.f412404d, true);
                    com.tencent.mm.sdk.platformtools.m2.k();
                    if (d3VarN != null && d3VarN.u2()) {
                        vc4 vc4Var = wc4Var.f413288e;
                        int i27 = vc4Var.f412405e;
                        if (i27 != 8388608) {
                            if (i27 != 33554432) {
                                if (i27 == 134217728) {
                                    if (vc4Var.f412406f == 1) {
                                        d3VarN.setType(d3VarN.getType() | 134217728);
                                    } else {
                                        d3VarN.setType(d3VarN.getType() & (-134217729));
                                    }
                                }
                            } else if (vc4Var.f412406f == 1) {
                                d3VarN.setType(d3VarN.getType() | TPMediaCodecProfileLevel.HEVCHighTierLevel62);
                            } else {
                                d3VarN.setType(d3VarN.getType() & (-33554433));
                            }
                        } else if (vc4Var.f412406f == 1) {
                            d3VarN.i3();
                        } else {
                            d3VarN.setType(d3VarN.getType() & (-8388609));
                        }
                        rg0.j1.i();
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().o0(d3VarN.h1(), d3VarN);
                        ((LinkedList) this.f216346e).add(d3VarN.h1());
                    }
                } else {
                    i19++;
                }
            }
            if (i19 == 0 && this.f216345d.size() > 0) {
                if (doScene(dispatcher(), this.f216349h) < 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneBatchModContactType", "onGYNetEnd : doScene fail", null);
                    this.f216349h.onSceneEnd(3, -1, "", this);
                    return;
                }
                return;
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f216349h;
        if (i19 > 0) {
            i18 = -3500;
        }
        u0Var.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 10;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }
}

package com.tencent.mm.plugin.remittance.model;

import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import ox0.i2;
import r53.i3;
import wq4.rv;
import wq4.sv;

/* loaded from: classes8.dex */
public class o1 extends com.tencent.mm.wallet_core.model.y0 {

    /* renamed from: r, reason: collision with root package name */
    public sv f147614r;

    /* renamed from: s, reason: collision with root package name */
    public final double f147615s;

    public o1(String str, String str2, double d16, String str3, String str4, String str5) {
        this.f147615s = 0.0d;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new rv();
        lVar.f66575b = new sv();
        lVar.f66577d = NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE;
        lVar.f66576c = "/cgi-bin/mmpay-bin/mmpayweworkuniontransferappsvr_transfer_placeorder";
        int i16 = 0;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200676n = oVarA;
        rv rvVar = (rv) oVarA.f66620a.f66594a;
        rvVar.f409313d = str;
        rvVar.f409314e = str2;
        this.f147615s = d16;
        rvVar.f409315f = Math.round(d16 * 100.0d);
        rvVar.f409316g = str3;
        if (!x8.K0(str4) && !x8.K0(str5)) {
            int i17 = 0;
            loop0: while (true) {
                if (i17 >= str4.length()) {
                    break;
                }
                for (int i18 = 0; i18 < str5.length(); i18++) {
                    if (str4.charAt(i17) == str5.charAt(i18)) {
                        m2.j("MicroMsg.NetSceneUnionTransferPlaceOrder", "find equal char: %s, %s, %s", Character.valueOf(str4.charAt(i17)), Integer.valueOf(i17), Integer.valueOf(i18));
                        i16 = 1;
                        break loop0;
                    }
                }
                i17++;
            }
        }
        rvVar.f409318i = i16;
        rvVar.f409317h = str4;
        if (d3.d4(str)) {
            d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true);
            rvVar.f409319m = ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(d3VarN.V0(), d3VarN.O0());
        }
        rvVar.f409320n = com.tencent.mm.wallet_core.ui.r1.z(str);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneUnionTransferPlaceOrder", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        sv svVar = (sv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147614r = svVar;
        Integer numValueOf = Integer.valueOf(svVar.f410201d);
        sv svVar2 = this.f147614r;
        m2.j("MicroMsg.NetSceneUnionTransferPlaceOrder", "ret_code: %s, ret_msg: %s prepay_id:%s", numValueOf, svVar2.f410202e, svVar2.f410207m);
        com.tencent.mm.modelbase.u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(com.tencent.mm.network.v0 v0Var) {
        sv svVar = (sv) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = svVar.f410201d;
        this.f200673h = svVar.f410202e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE;
    }
}

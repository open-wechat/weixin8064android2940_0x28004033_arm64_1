package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import java.math.RoundingMode;
import wq4.vt;

/* loaded from: classes10.dex */
public class r5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f264073a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f264074b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ep1.b3 f264075c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264076d;

    public r5(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.a3 a3Var, int i16, ep1.b3 b3Var) {
        this.f264076d = walletCollectQrCodeUI;
        this.f264073a = a3Var;
        this.f264074b = i16;
        this.f264075c = b3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "CgiF2fShortTermQrcodeMch cgiBack.errType:%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b));
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264076d;
        if (walletCollectQrCodeUI.isFinishing() || walletCollectQrCodeUI.isDestroyed() || (fVar = fVar2.f66523d) == null) {
            return null;
        }
        ep1.a3 a3Var = this.f264073a;
        if (a3Var.C) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "has show error", null);
            return null;
        }
        a3Var.C = true;
        int i16 = fVar2.f66520a;
        ep1.b3 b3Var = this.f264075c;
        if (i16 == 0 && fVar2.f66521b == 0) {
            Integer numValueOf = Integer.valueOf(((vt) fVar).f412813f);
            vt vtVar = (vt) fVar2.f66523d;
            String str = vtVar.f412811d;
            Long lValueOf = Long.valueOf(vtVar.f412814g);
            vt vtVar2 = (vt) fVar2.f66523d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "resp qrcode_type:%s\uff0curl\uff1a%s,fixed_fee :%s\uff0cfixed_desc:%s\uff0cpayer_desc_placeholder\uff1a%s", numValueOf, str, lValueOf, vtVar2.f412815h, vtVar2.f412818n);
            WalletCollectQrCodeUI walletCollectQrCodeUI2 = this.f264076d;
            vt vtVar3 = (vt) fVar2.f66523d;
            double d16 = vtVar3.f412814g;
            String str2 = vtVar3.f412815h;
            boolean z16 = vtVar3.f412817m;
            String str3 = vtVar3.f412818n;
            int i17 = WalletCollectQrCodeUI.V;
            boolean zN7 = walletCollectQrCodeUI2.n7(d16, str2, z16, str3);
            vt vtVar4 = (vt) fVar2.f66523d;
            if (vtVar4.f412813f == 2 || zN7) {
                a3Var.f222657i = vtVar4.f412811d;
                a3Var.f222664p = vtVar4.f412812e;
                a3Var.f222659k = com.tencent.mm.wallet_core.ui.r1.j("" + ((vt) fVar2.f66523d).f412814g, "100", 2, RoundingMode.HALF_UP);
                vt vtVar5 = (vt) fVar2.f66523d;
                a3Var.f222658j = vtVar5.f412816i;
                a3Var.f222661m = vtVar5.f412815h;
                a3Var.f222662n = vtVar5.f412818n;
                a3Var.f222663o = vtVar5.f412817m;
                a3Var.E = System.currentTimeMillis();
            } else {
                a3Var.f222647a = vtVar4.f412811d;
                a3Var.f222652d = vtVar4.f412812e;
                a3Var.f222649b = vtVar4.f412816i;
                a3Var.D = System.currentTimeMillis();
                walletCollectQrCodeUI.v7(a3Var);
            }
            int i18 = this.f264074b;
            walletCollectQrCodeUI.t7(i18);
            walletCollectQrCodeUI.G7(i18);
            ep1.y2.d(b3Var);
        } else {
            ep1.y2.e(b3Var, a3Var, fVar2.f66522c, walletCollectQrCodeUI.getContext());
        }
        return Boolean.TRUE;
    }
}

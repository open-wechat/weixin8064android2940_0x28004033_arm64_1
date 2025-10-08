package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import java.math.RoundingMode;
import wq4.xt;

/* loaded from: classes10.dex */
public class q5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f264058a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f264059b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ep1.b3 f264060c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264061d;

    public q5(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.a3 a3Var, int i16, ep1.b3 b3Var) {
        this.f264061d = walletCollectQrCodeUI;
        this.f264058a = a3Var;
        this.f264059b = i16;
        this.f264060c = b3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "CgiF2fShortTermQrcode cgiBack.errType:%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b));
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264061d;
        if (walletCollectQrCodeUI.isFinishing() || walletCollectQrCodeUI.isDestroyed() || (fVar = fVar2.f66523d) == null) {
            return null;
        }
        ep1.a3 a3Var = this.f264058a;
        if (a3Var.C) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "has show error", null);
            return null;
        }
        a3Var.C = true;
        int i16 = fVar2.f66520a;
        ep1.b3 b3Var = this.f264060c;
        if (i16 == 0 && fVar2.f66521b == 0) {
            Integer numValueOf = Integer.valueOf(((xt) fVar).f414626f);
            xt xtVar = (xt) fVar2.f66523d;
            String str = xtVar.f414624d;
            Long lValueOf = Long.valueOf(xtVar.f414627g);
            xt xtVar2 = (xt) fVar2.f66523d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "resp qrcode_type:%s\uff0curl\uff1a%s,fixed_fee :%s\uff0cfixed_desc:%s\uff0cpayer_desc_placeholder\uff1a%s", numValueOf, str, lValueOf, xtVar2.f414628h, xtVar2.f414630m);
            WalletCollectQrCodeUI walletCollectQrCodeUI2 = this.f264061d;
            xt xtVar3 = (xt) fVar2.f66523d;
            double d16 = xtVar3.f414627g;
            String str2 = xtVar3.f414628h;
            boolean z16 = xtVar3.f414629i;
            String str3 = xtVar3.f414630m;
            int i17 = WalletCollectQrCodeUI.V;
            boolean zN7 = walletCollectQrCodeUI2.n7(d16, str2, z16, str3);
            xt xtVar4 = (xt) fVar2.f66523d;
            if (xtVar4.f414626f == 2 || zN7) {
                a3Var.f222657i = xtVar4.f414624d;
                a3Var.f222664p = xtVar4.f414625e;
                a3Var.f222659k = com.tencent.mm.wallet_core.ui.r1.j("" + ((xt) fVar2.f66523d).f414627g, "100", 2, RoundingMode.HALF_UP);
                xt xtVar5 = (xt) fVar2.f66523d;
                a3Var.f222661m = xtVar5.f414628h;
                a3Var.f222662n = xtVar5.f414630m;
                a3Var.f222663o = xtVar5.f414629i;
                a3Var.E = System.currentTimeMillis();
            } else {
                a3Var.f222647a = xtVar4.f414624d;
                a3Var.f222652d = xtVar4.f414625e;
                a3Var.D = System.currentTimeMillis();
                walletCollectQrCodeUI.v7(a3Var);
            }
            int i18 = this.f264059b;
            walletCollectQrCodeUI.t7(i18);
            walletCollectQrCodeUI.G7(i18);
            ep1.y2.d(b3Var);
        } else {
            ep1.y2.e(b3Var, a3Var, fVar2.f66522c, walletCollectQrCodeUI.getContext());
        }
        return Boolean.TRUE;
    }
}

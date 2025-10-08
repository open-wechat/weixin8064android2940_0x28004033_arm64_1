package hp1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.ba4;

/* loaded from: classes10.dex */
public class s3 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ u3 f264081d;

    public s3(u3 u3Var) {
        this.f264081d = u3Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        u3 u3Var = this.f264081d;
        g0Var.c(25983, 7, Integer.valueOf(u3Var.f264102a));
        if (WalletCollectQrCodeUI.N6(u3Var.f264104c, u3Var.f264102a)) {
            g4Var.add(0, 1, 0, R.string.b_1);
        } else {
            g4Var.add(0, 1, 0, R.string.b_c);
        }
        for (int i16 = 0; i16 < u3Var.f264103b.size(); i16++) {
            ba4 ba4Var = (ba4) u3Var.f264103b.get(i16);
            if (!x8.K0(ba4Var.f395390e)) {
                g4Var.add(0, i16 + 1 + 1, 0, ba4Var.f395390e);
            }
        }
    }
}

package hp1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import java.util.LinkedList;
import wq4.ca4;
import wq4.g85;

/* loaded from: classes6.dex */
public final class k6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f263990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f263991f;

    public k6(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.a3 a3Var, int i16) {
        this.f263989d = walletCollectQrCodeUI;
        this.f263990e = a3Var;
        this.f263991f = i16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g85 g85Var;
        LinkedList linkedList;
        int i16 = this.f263991f;
        ep1.a3 a3Var = this.f263990e;
        int i17 = 0;
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263989d;
        if (g4Var != null) {
            ((tw4.h4) g4Var.f(0, walletCollectQrCodeUI.getString(R.string.b_7))).f367669y = new i6(walletCollectQrCodeUI, a3Var, i16);
        }
        if (a3Var == null || (g85Var = a3Var.f222650b0) == null || (linkedList = g85Var.f399718e) == null) {
            return;
        }
        for (Object obj : linkedList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            ca4 ca4Var = (ca4) obj;
            if (g4Var != null) {
                ((tw4.h4) g4Var.f(i18, ca4Var != null ? ca4Var.f396280e : null)).f367669y = new j6(ca4Var, walletCollectQrCodeUI, i16);
            }
            i17 = i18;
        }
    }
}

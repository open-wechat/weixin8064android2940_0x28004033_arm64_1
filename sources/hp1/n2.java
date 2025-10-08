package hp1;

import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import wq4.sj3;

/* loaded from: classes10.dex */
public final class n2 extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3(ep1.a3 a3Var, ep1.b3 b3Var) {
        boolean z16;
        RelativeLayout relativeLayout;
        if (b3Var == null) {
            vc5.g.a("MicroMsg.WalletCollectQrCodeGiftEntranceUIC", "[setGiftEntranceBtnStyle] collectViewModel is null");
            return;
        }
        if (a3Var == null) {
            vc5.g.a("MicroMsg.WalletCollectQrCodeGiftEntranceUIC", "[setGiftEntranceBtnStyle] collectDataModel is null");
            RelativeLayout relativeLayout2 = b3Var.f222711y;
            if (relativeLayout2 == null) {
                return;
            }
            relativeLayout2.setVisibility(8);
            return;
        }
        if (a3Var.H == null) {
            vc5.g.a("MicroMsg.WalletCollectQrCodeGiftEntranceUIC", "[shouldEnableCollectGiftEntrance] collectDataModel.gift_guide_info is null");
            z16 = false;
        } else {
            vc5.g.c("MicroMsg.WalletCollectQrCodeGiftEntranceUIC", "[shouldEnableCollectGiftEntrance] gift_guide_entrance is " + a3Var.F);
            z16 = a3Var.F;
        }
        if (!z16) {
            vc5.g.c("MicroMsg.WalletCollectQrCodeGiftEntranceUIC", "[setGiftEntranceBtnStyle] shouldEnableCollectGiftEntrance return false");
            RelativeLayout relativeLayout3 = b3Var.f222711y;
            if (relativeLayout3 == null) {
                return;
            }
            relativeLayout3.setVisibility(8);
            return;
        }
        RelativeLayout relativeLayout4 = b3Var.f222711y;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(0);
        }
        sj3 sj3Var = a3Var.H;
        if ((sj3Var != null ? sj3Var.f409903d : null) != null) {
            com.tencent.mm.plugin.wallet_core.utils.y1.g(b3Var.f222712z, sj3Var.f409903d, -1, 0, 0, true, 1.0f);
        }
        sj3 sj3Var2 = a3Var.H;
        if ((sj3Var2 != null ? sj3Var2.f409904e : null) != null) {
            com.tencent.mm.plugin.wallet_core.utils.y1.j(b3Var.A, sj3Var2.f409904e);
        }
        sj3 sj3Var3 = a3Var.H;
        if ((sj3Var3 != null ? sj3Var3.f409905f : null) != null) {
            com.tencent.mm.plugin.wallet_core.utils.y1.g(b3Var.B, sj3Var3.f409905f, -1, 0, 0, true, 1.0f);
        }
        sj3 sj3Var4 = a3Var.H;
        if ((sj3Var4 != null ? sj3Var4.f409906g : null) == null || (relativeLayout = b3Var.f222711y) == null) {
            return;
        }
        relativeLayout.setOnClickListener(new m2(this, a3Var, b3Var));
    }
}

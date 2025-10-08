package hp1;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class g5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ep1.b3 f263933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f263934e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f263935f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263936g;

    public g5(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.b3 b3Var, ViewGroup.LayoutParams layoutParams, ep1.a3 a3Var) {
        this.f263936g = walletCollectQrCodeUI;
        this.f263933d = b3Var;
        this.f263934e = layoutParams;
        this.f263935f = a3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = WalletCollectQrCodeUI.V;
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263936g;
        boolean zB7 = walletCollectQrCodeUI.B7();
        ep1.a3 a3Var = this.f263935f;
        ViewGroup.LayoutParams layoutParams = this.f263934e;
        ep1.b3 b3Var = this.f263933d;
        if (!zB7) {
            if (b3Var.f222697k.getHeight() != 0) {
                layoutParams.height = b3Var.f222697k.getHeight();
            } else {
                layoutParams.height = (int) a3Var.f222673y;
            }
        }
        float f16 = a3Var.f222673y;
        b3Var.f222697k.getHeight();
        b3Var.C.getHeight();
        is4.a.b(walletCollectQrCodeUI.getContext(), 1);
        b3Var.O.setLayoutParams(layoutParams);
        b3Var.O.setBackgroundResource(R.drawable.f38085pd);
        b3Var.P.setBackgroundResource(R.drawable.f38085pd);
    }
}

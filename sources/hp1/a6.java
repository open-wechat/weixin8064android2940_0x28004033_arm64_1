package hp1;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class a6 extends ep1.z2 {

    /* renamed from: f */
    public final /* synthetic */ WalletCollectQrCodeUI f263866f;

    public a6(WalletCollectQrCodeUI walletCollectQrCodeUI) {
        this.f263866f = walletCollectQrCodeUI;
    }

    @Override // ep1.z2
    public void a() {
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263866f;
        this.f222935e = (ImageView) walletCollectQrCodeUI.findViewById(R.id.c4h);
        walletCollectQrCodeUI.f91032v.setOnClickListener(new z5(this));
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "facingreceiveremerchantapplydot";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f263866f.f91032v;
    }
}

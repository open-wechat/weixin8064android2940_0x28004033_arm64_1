package jg4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_payu.bind.model.NetScenePayUElementQuery$PayUBankcardElement;
import com.tencent.mm.plugin.wallet_payu.bind.ui.WalletPayUCardElementUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public boolean f279848a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f279849b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f279850c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUCardElementUI f279851d;

    public g(WalletPayUCardElementUI walletPayUCardElementUI) {
        this.f279851d = walletPayUCardElementUI;
    }

    public void a() {
        boolean z16;
        WalletPayUCardElementUI walletPayUCardElementUI = this.f279851d;
        this.f279848a = walletPayUCardElementUI.f171200e.n();
        this.f279849b = walletPayUCardElementUI.f171201f.n();
        boolean zN = walletPayUCardElementUI.f171202g.n();
        this.f279850c = zN;
        if (!walletPayUCardElementUI.f171208p || zN) {
            walletPayUCardElementUI.f171204i.setVisibility(4);
        } else {
            walletPayUCardElementUI.f171204i.setVisibility(0);
            walletPayUCardElementUI.f171204i.setText(R.string.khq);
        }
        if (walletPayUCardElementUI.f171207o) {
            if (!this.f279848a) {
                walletPayUCardElementUI.f171203h.setVisibility(0);
                walletPayUCardElementUI.f171203h.setTextColor(walletPayUCardElementUI.getResources().getColor(R.color.a2y));
                walletPayUCardElementUI.f171203h.setText(R.string.kh9);
            } else if (!walletPayUCardElementUI.f171209q.containsKey(walletPayUCardElementUI.f171200e.getText()) || walletPayUCardElementUI.f171210r.contains(walletPayUCardElementUI.f171200e.getText())) {
                walletPayUCardElementUI.doSceneProgress(new ig4.b(walletPayUCardElementUI.f171200e.getText()), false);
                walletPayUCardElementUI.f171210r.add(walletPayUCardElementUI.f171200e.getText());
                walletPayUCardElementUI.f171203h.setVisibility(0);
                walletPayUCardElementUI.f171203h.setTextColor(walletPayUCardElementUI.getResources().getColor(R.color.f36062tk));
                walletPayUCardElementUI.f171203h.setText(walletPayUCardElementUI.getString(R.string.kgp));
                z16 = true;
            } else {
                NetScenePayUElementQuery$PayUBankcardElement netScenePayUElementQuery$PayUBankcardElement = (NetScenePayUElementQuery$PayUBankcardElement) walletPayUCardElementUI.f171209q.get(walletPayUCardElementUI.f171200e.getText());
                walletPayUCardElementUI.f171203h.setVisibility(0);
                if (x8.K0(netScenePayUElementQuery$PayUBankcardElement.f171195d)) {
                    walletPayUCardElementUI.f171203h.setTextColor(walletPayUCardElementUI.getResources().getColor(R.color.a2y));
                    walletPayUCardElementUI.f171203h.setText(netScenePayUElementQuery$PayUBankcardElement.f171197f);
                    this.f279848a = false;
                } else {
                    walletPayUCardElementUI.f171203h.setTextColor(walletPayUCardElementUI.getResources().getColor(R.color.f36062tk));
                    walletPayUCardElementUI.f171203h.setText(netScenePayUElementQuery$PayUBankcardElement.f171197f);
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        if (this.f279848a && this.f279849b && this.f279850c && !z16) {
            walletPayUCardElementUI.f171205m.setEnabled(true);
        } else {
            walletPayUCardElementUI.f171205m.setEnabled(false);
        }
    }
}

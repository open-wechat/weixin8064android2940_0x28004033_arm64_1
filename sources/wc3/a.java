package wc3;

import android.view.MenuItem;
import com.tencent.mm.plugin.nfc_open.ui.NfcWebViewUI;

/* loaded from: classes9.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NfcWebViewUI f390533d;

    public a(NfcWebViewUI nfcWebViewUI) {
        this.f390533d = nfcWebViewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        NfcWebViewUI nfcWebViewUI = this.f390533d;
        if (nfcWebViewUI.f143569r3) {
            nfcWebViewUI.b9();
            return true;
        }
        nfcWebViewUI.finish();
        return true;
    }
}

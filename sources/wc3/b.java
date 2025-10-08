package wc3;

import com.tencent.mm.plugin.nfc_open.ui.NfcWebViewUI;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f390534d;

    public b(NfcWebViewUI nfcWebViewUI, String str) {
        this.f390534d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        g0.INSTANCE.c(12794, this.f390534d, 0);
    }
}

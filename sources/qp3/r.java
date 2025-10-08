package qp3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.qrcode.ShowQRCodeStep1UI;

/* loaded from: classes6.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowQRCodeStep1UI f338795d;

    public r(ShowQRCodeStep1UI showQRCodeStep1UI) {
        this.f338795d = showQRCodeStep1UI;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(this.f338795d, R.string.i87, 1).show();
    }
}

package qp3;

import bv4.n0;
import com.tencent.mm.plugin.setting.ui.qrcode.ShowQRCodeStep1UI;
import n70.b0;
import tw4.c1;

/* loaded from: classes6.dex */
public class p implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShowQRCodeStep1UI f338793a;

    public p(ShowQRCodeStep1UI showQRCodeStep1UI) {
        this.f338793a = showQRCodeStep1UI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        ShowQRCodeStep1UI showQRCodeStep1UI = this.f338793a;
        if (i16 == 0) {
            showQRCodeStep1UI.K6();
        } else {
            if (i16 != 1) {
                return;
            }
            showQRCodeStep1UI.getClass();
            ((m70.g) ((b0) n0.c(b0.class))).ma(showQRCodeStep1UI, new q(showQRCodeStep1UI), new r(showQRCodeStep1UI));
        }
    }
}

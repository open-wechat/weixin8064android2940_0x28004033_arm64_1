package qp3;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.qrcode.ShowQRCodeStep1UI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ShowQRCodeStep1UI f338794d;

    public q(ShowQRCodeStep1UI showQRCodeStep1UI) {
        this.f338794d = showQRCodeStep1UI;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        ShowQRCodeStep1UI showQRCodeStep1UI = this.f338794d;
        byte[] bArr = showQRCodeStep1UI.f150735h;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        ((i70.e) ((j70.o) n0.c(j70.o.class))).getClass();
        sb6.append(mt4.c.d());
        sb6.append("mmqrcode");
        sb6.append(System.currentTimeMillis());
        sb6.append(".png");
        String string = sb6.toString();
        OutputStream outputStreamL = null;
        try {
            try {
                outputStreamL = w6.L(string, false);
                outputStreamL.write(bArr);
                co.a.makeText(showQRCodeStep1UI, showQRCodeStep1UI.getString(R.string.g00, mt4.c.c(string)), 1).show();
                ((i70.e) ((j70.o) n0.c(j70.o.class))).getClass();
                mt4.c.f(string, showQRCodeStep1UI);
            } catch (Exception e16) {
                m2.n("MicroMsg.ShowQRCodeStep1UI", e16, "", new Object[0]);
                if (outputStreamL == null) {
                    return;
                }
            }
            try {
                outputStreamL.close();
            } catch (Exception unused) {
            }
        } catch (Throwable th6) {
            if (outputStreamL != null) {
                try {
                    outputStreamL.close();
                } catch (Exception unused2) {
                }
            }
            throw th6;
        }
    }
}

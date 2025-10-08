package xp4;

import android.graphics.Bitmap;
import android.os.Message;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class h0 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CdnImageView f425977a;

    public h0(CdnImageView cdnImageView) {
        this.f425977a = cdnImageView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) throws Throwable {
        int i16;
        int i17;
        String string = message.getData().getString("k_url");
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        CdnImageView cdnImageView = this.f425977a;
        String str = cdnImageView.f179601d;
        String str2 = str != null ? str : "";
        cdnImageView.f179601d = str2;
        if (x8.K0(str2) && x8.K0(string)) {
            cdnImageView.setImageBitmap(null);
            cdnImageView.setImageBitmapCompleted(null);
            return;
        }
        if (cdnImageView.f179601d.equals(string)) {
            byte[] byteArray = message.getData().getByteArray("k_data");
            if (byteArray == null || byteArray.length == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnImageView", "handleMsg fail, data is null", null);
                return;
            }
            Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(byteArray);
            ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).ya(cdnImageView.f179601d, bitmapC);
            if (cdnImageView.f179607m) {
                CdnImageView.a(cdnImageView, bitmapC);
            }
            if (bitmapC != null && (i16 = cdnImageView.f179602e) > 0 && (i17 = cdnImageView.f179603f) > 0) {
                bitmapC = com.tencent.mm.sdk.platformtools.x.N(bitmapC, i17, i16, true, false);
            }
            if (cdnImageView.f179606i && bitmapC != null) {
                bitmapC = cdnImageView.f179608n > 0.0f ? com.tencent.mm.sdk.platformtools.x.o0(bitmapC, false, bitmapC.getWidth() * cdnImageView.f179608n) : com.tencent.mm.sdk.platformtools.x.o0(bitmapC, false, bitmapC.getWidth() * 0.5f);
            }
            if (bitmapC != null) {
                cdnImageView.setImageBitmap(bitmapC);
            }
            cdnImageView.setImageBitmapCompleted(bitmapC);
        }
    }
}

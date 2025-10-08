package p91;

import android.graphics.Bitmap;
import com.tencent.mm.graphics.e;
import com.tencent.mm.plugin.appbrand.luggage.export.wmpf.WMPFAccessibleProvider;
import com.tencent.mm.plugin.appbrand.luggage.export.wmpf.WMPFQRCodeDetectProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.w6;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f325818d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WMPFAccessibleProvider f325819e;

    public a(byte[] bArr, WMPFAccessibleProvider wMPFAccessibleProvider) {
        this.f325818d = bArr;
        this.f325819e = wMPFAccessibleProvider;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        byte[] bArr = this.f325818d;
        Bitmap bitmapA = e.a(bArr, 0, bArr.length);
        String str = vj0.b.i() + "wmpf_qrcode.png";
        w6.v(vj0.b.i());
        x.z0(bitmapA, 100, Bitmap.CompressFormat.PNG, str, true);
        try {
            WMPFQRCodeDetectProxyUI.f80772f.a(this.f325819e.getContext(), str);
        } catch (Throwable th6) {
            m2.n("MicroMsg.AppBrand.WMPFAccessibleProvider", th6, "WMPFQRCodeDetectProxyUI.waitFor", new Object[0]);
        }
    }
}

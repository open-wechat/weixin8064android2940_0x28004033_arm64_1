package b13;

import android.graphics.Bitmap;
import android.os.Message;
import com.tencent.mm.plugin.location.ui.SimpleImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class b0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ SimpleImageView f10981a;

    public b0(SimpleImageView simpleImageView) {
        this.f10981a = simpleImageView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) throws Throwable {
        int i16;
        int i17;
        byte[] bArr = (byte[]) message.obj;
        if (bArr == null || bArr.length == 0) {
            m2.e("MicroMsg.SimpleImageView", "handleMsg fail, data is null", null);
            return;
        }
        Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(bArr);
        StringBuilder sb6 = new StringBuilder();
        SimpleImageView simpleImageView = this.f10981a;
        sb6.append(simpleImageView.f135993d);
        sb6.append(rj.k.g(simpleImageView.f135994e.getBytes()));
        w6.T(sb6.toString(), bArr, 0, bArr.length);
        if (bitmapC != null && (i16 = simpleImageView.f135995f) > 0 && (i17 = simpleImageView.f135996g) > 0) {
            bitmapC = com.tencent.mm.sdk.platformtools.x.N(bitmapC, i17, i16, true, false);
        }
        simpleImageView.setImageBitmap(bitmapC);
    }
}

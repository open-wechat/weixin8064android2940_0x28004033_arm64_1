package cv;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;

/* loaded from: classes.dex */
public final class d2 implements d30.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f206199a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f206200b;

    public d2(String str, di5.l lVar) {
        this.f206199a = str;
        this.f206200b = lVar;
    }

    @Override // d30.y
    public final void a(Bitmap bitmap, byte[] bArr) {
        String str = this.f206199a;
        di5.l lVar = this.f206200b;
        if (bitmap == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizFlutterShareMsgHelper", "downloadImage result is null", null);
            if (lVar != null) {
                lVar.invoke(null);
                return;
            }
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, str, true);
            if (lVar != null) {
                lVar.invoke(str);
            }
        } catch (IOException e16) {
            StringBuilder sb6 = new StringBuilder("downloadImage save image cause io exception:");
            boolean z16 = x8.f182599a;
            sb6.append(c4.c(e16));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizFlutterShareMsgHelper", sb6.toString(), null);
            if (lVar != null) {
                lVar.invoke(null);
            }
        } catch (Exception e17) {
            StringBuilder sb7 = new StringBuilder("downloadImage save image cause exception:");
            boolean z17 = x8.f182599a;
            sb7.append(c4.c(e17));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizFlutterShareMsgHelper", sb7.toString(), null);
            if (lVar != null) {
                lVar.invoke(null);
            }
        }
    }
}

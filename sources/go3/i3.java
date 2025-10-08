package go3;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class i3 {

    /* renamed from: a */
    public static final i3 f254922a = new i3();

    static {
        String str = rg0.j1.u().e() + "scan_product_tmp/";
        if (w6.k(str)) {
            return;
        }
        w6.v(str);
    }

    public static byte[] a(byte[] yuv, int i16, Point targetSize, int i17, Rect rect, int i18, Object obj) throws IOException {
        if ((i18 & 16) != 0) {
            rect = null;
        }
        kotlin.jvm.internal.o.g(yuv, "yuv");
        kotlin.jvm.internal.o.g(targetSize, "targetSize");
        System.currentTimeMillis();
        if (rect == null) {
            rect = new Rect(0, 0, targetSize.x, targetSize.y);
        }
        YuvImage yuvImage = new YuvImage(yuv, i16, targetSize.x, targetSize.y, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            yuvImage.compressToJpeg(rect, i17, byteArrayOutputStream);
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            System.currentTimeMillis();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            int length = byteArray.length;
            return byteArray;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanYuvUtils", e16, "convertYUVToJpeg exception %s", e16.getMessage());
            return null;
        }
    }

    public final String b(String str) {
        return rg0.j1.u().e() + "scan_product_tmp/" + str;
    }
}

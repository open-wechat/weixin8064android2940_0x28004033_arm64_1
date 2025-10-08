package si4;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Base64;
import bv4.n0;
import c30.i;
import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.graphics.e;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.y1;
import d30.c0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a */
    public static final b f356657a = new b();

    /* renamed from: b */
    public static final String f356658b = j1.u().h() + "mediaOpt/imageQuery/crop/";

    public final int a(int i16) {
        switch (i16) {
            case 1:
                return 4001;
            case 2:
                return 4002;
            case 3:
                return WearableStatusCodes.DATA_ITEM_TOO_LARGE;
            case 4:
                return WearableStatusCodes.INVALID_TARGET_NODE;
            case 5:
                return WearableStatusCodes.ASSET_UNAVAILABLE;
            case 6:
                return WearableStatusCodes.DUPLICATE_CAPABILITY;
            case 7:
                return WearableStatusCodes.UNKNOWN_CAPABILITY;
            case 8:
                return WearableStatusCodes.WIFI_CREDENTIAL_SYNC_NO_CREDENTIAL_FETCHED;
            case 9:
                return 4009;
            case 10:
                return 4010;
            case 11:
                return 4011;
            case 12:
                return 4012;
            case 13:
                return 4013;
            default:
                return 0;
        }
    }

    public final String b(Bitmap bmp, int i16, boolean z16) throws IOException {
        Bitmap bitmapCreateScaledBitmap;
        o.g(bmp, "bmp");
        int width = bmp.getWidth();
        int height = bmp.getHeight();
        if (Math.min(width, height) > i16) {
            int iMax = Math.max(width / height, 1) * i16;
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bmp, iMax, (height * iMax) / width, false);
        } else {
            bitmapCreateScaledBitmap = bmp;
        }
        o.d(bitmapCreateScaledBitmap);
        String strE = e(bitmapCreateScaledBitmap, false);
        if (z16) {
            bmp.recycle();
        }
        if (!o.b(bmp, bitmapCreateScaledBitmap)) {
            bitmapCreateScaledBitmap.recycle();
        }
        return strE;
    }

    public final String c(String path) {
        o.g(path, "path");
        if (!y1.g(path)) {
            return path;
        }
        ((i) ((c0) n0.c(c0.class))).getClass();
        String strD1 = c2.ya().d1(path);
        o.d(strD1);
        return strD1;
    }

    public final String d(String data) {
        o.g(data, "data");
        if (wk5.n0.I(data, ";base64,", 0, false, 6, null) >= 0) {
            data = data.substring(wk5.n0.I(data, ";base64,", 0, false, 6, null) + 8);
            o.f(data, "substring(...)");
        }
        byte[] bArrDecode = Base64.decode(data, 0);
        Bitmap bitmapA = e.a(bArrDecode, 0, bArrDecode.length);
        if (bitmapA != null) {
            return f356657a.e(bitmapA, true);
        }
        return null;
    }

    public final String e(Bitmap bmp, boolean z16) throws IOException {
        o.g(bmp, "bmp");
        String fileName = System.currentTimeMillis() + '_' + bmp.getWidth() + '_' + bmp.getHeight() + ResourcesUtils.JPG;
        o.g(fileName, "fileName");
        String str = f356658b + fileName;
        x.z0(bmp, 75, Bitmap.CompressFormat.JPEG, str, z16);
        return str;
    }

    public final String f(byte[] data, boolean z16) {
        o.g(data, "data");
        Bitmap bitmapA = e.a(data, 0, data.length);
        if (bitmapA != null) {
            return f356657a.e(bitmapA, z16);
        }
        return null;
    }

    public final String g(byte[] data, Point imgSize, boolean z16) {
        o.g(data, "data");
        o.g(imgSize, "imgSize");
        int i16 = imgSize.x;
        int i17 = imgSize.y;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/websearch/utils/FTSImageRecognizeUtils", "saveTmpRGBAImageData", "([BLandroid/graphics/Point;Z)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/websearch/utils/FTSImageRecognizeUtils", "saveTmpRGBAImageData", "([BLandroid/graphics/Point;Z)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(data));
        return e(bitmapCreateBitmap, z16);
    }

    public final String h(byte[] data, Point imgSize, boolean z16) throws IOException {
        o.g(data, "data");
        o.g(imgSize, "imgSize");
        YuvImage yuvImage = new YuvImage(data, 17, imgSize.x, imgSize.y, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, imgSize.x, imgSize.y), 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        o.d(byteArray);
        return f(byteArray, z16);
    }
}

package gc5;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes9.dex */
public abstract class s0 extends a0 {

    /* renamed from: a */
    public static final String[] f237435a = {"small_eye.png", "small_black_eye.png", "small_module.png", "small_black_module.png", "small_logo.png", "small_black_logo.png"};

    /* renamed from: b */
    public static final r6 f237436b = new r6(new r6(q7.b("qrcode")).o(), "qrResDif");

    public static Bitmap a(String str, int i16, boolean z16) throws Throwable {
        boolean z17;
        String[] strArr;
        boolean z18;
        int i17;
        int i18;
        Bitmap bitmapCreateBitmap;
        if (!Arrays.asList(2, 1).contains(Integer.valueOf(i16))) {
            return null;
        }
        r6 r6Var = f237436b;
        if (!r6Var.m()) {
            r6Var.H();
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = f237435a;
        for (int i19 = 0; i19 < 6; i19++) {
            arrayList.add(new r6(r6Var, strArr2[i19]).o());
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z17 = true;
                break;
            }
            if (!w6.k((String) it.next())) {
                z17 = false;
                break;
            }
        }
        if (z17) {
            strArr = (String[]) arrayList.toArray(new String[0]);
        } else {
            try {
                for (String str2 : a3.f181960a.getAssets().list("personalQrCodeRes")) {
                    String str3 = "assets:///personalQrCodeRes/" + str2;
                    String str4 = r6Var.o() + "/" + str2;
                    m2.j("MicroMsg.WxQBar", "copy from:%s to:%s copyLen:%s", str3, str4, String.valueOf(w6.d(str3, str4, false)));
                }
                Iterator it5 = arrayList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z18 = true;
                        break;
                    }
                    if (!w6.k((String) it5.next())) {
                        z18 = false;
                        break;
                    }
                }
            } catch (IOException e16) {
                m2.n("MicroMsg.WxQBar", e16, "createResPath get IOException", new Object[0]);
            }
            if (z18) {
                strArr = (String[]) arrayList.toArray(new String[0]);
            } else {
                m2.e("MicroMsg.WxQBar", "createResPath: copy but still not exist", null);
                strArr = null;
            }
        }
        if (strArr == null) {
            return null;
        }
        int[] iArr = new int[2];
        Bitmap bitmapB = b(strArr[0]);
        Bitmap bitmapB2 = b(strArr[1]);
        Bitmap bitmapB3 = b(strArr[2]);
        Bitmap bitmapB4 = b(strArr[3]);
        Bitmap bitmapB5 = b(strArr[4]);
        Bitmap bitmapB6 = b(strArr[5]);
        if (x8.L0(Arrays.asList(bitmapB, bitmapB2, bitmapB3, bitmapB4, bitmapB5, bitmapB6))) {
            Object[] objArr = new Object[6];
            objArr[0] = Boolean.valueOf(bitmapB == null);
            objArr[1] = Boolean.valueOf(bitmapB2 == null);
            objArr[2] = Boolean.valueOf(bitmapB3 == null);
            objArr[3] = Boolean.valueOf(bitmapB4 == null);
            objArr[4] = Boolean.valueOf(bitmapB5 == null);
            objArr[5] = Boolean.valueOf(bitmapB6 == null);
            m2.e("MicroMsg.WxQBar", "encodeCustom() has null res! eye:%s b_eye:%s module:%s b_module:%s logo:%s b_logo:%s ", objArr);
            return null;
        }
        boolean z19 = lc5.h.f297479a;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4194304);
        System.currentTimeMillis();
        if (byteBufferAllocateDirect != null && byteBufferAllocateDirect.hasArray()) {
            if (lc5.h.f297479a) {
                ByteBuffer byteBufferD = lc5.h.d(bitmapB);
                ByteBuffer byteBufferD2 = lc5.h.d(bitmapB2);
                ByteBuffer byteBufferD3 = lc5.h.d(bitmapB3);
                ByteBuffer byteBufferD4 = lc5.h.d(bitmapB4);
                ByteBuffer byteBufferD5 = lc5.h.d(bitmapB5);
                ByteBuffer byteBufferD6 = lc5.h.d(bitmapB6);
                if (byteBufferD == null || byteBufferD2 == null || byteBufferD3 == null || byteBufferD4 == null || byteBufferD5 == null || byteBufferD6 == null) {
                    m2.e("MicroMsg.WxQBarUtil", "EncodeCustom failed buffer null", null);
                } else {
                    com.tencent.wechat.aff.iam_scan.f fVar = new com.tencent.wechat.aff.iam_scan.f();
                    lc5.h.b(fVar, bitmapB);
                    lc5.h.b(fVar, bitmapB2);
                    lc5.h.b(fVar, bitmapB3);
                    lc5.h.b(fVar, bitmapB4);
                    lc5.h.b(fVar, bitmapB5);
                    lc5.h.b(fVar, bitmapB6);
                    com.tencent.wechat.aff.iam_scan.k kVarB = com.tencent.wechat.aff.iam_scan.c.f202782b.b(str, 12, 1, ProtocolPackage.ServerEncoding, 5, i16, z16, byteBufferD, byteBufferD2, byteBufferD3, byteBufferD4, byteBufferD5, byteBufferD6, fVar, byteBufferAllocateDirect);
                    if (kVarB == null) {
                        m2.e("MicroMsg.WxQBarUtil", "EncodeCustom failed, result null", null);
                    } else {
                        iArr[0] = kVarB.f202875e;
                        iArr[1] = kVarB.f202876f;
                        System.currentTimeMillis();
                        i17 = kVarB.f202874d;
                    }
                }
            }
            byte[] bArrF = lc5.h.f(byteBufferAllocateDirect);
            c(bitmapB);
            c(bitmapB2);
            c(bitmapB3);
            c(bitmapB4);
            c(bitmapB5);
            c(bitmapB6);
            if (i17 == 0 || (i18 = iArr[0]) == 0) {
                m2.e("MicroMsg.WxQBar", "result:%d sizeOut:%d", Integer.valueOf(i17), Integer.valueOf(iArr[0]));
                return null;
            }
            int i26 = i18 * iArr[1] * 4;
            byte[] bArr = new byte[i26];
            System.arraycopy(bArrF, 0, bArr, 0, i26);
            int i27 = iArr[0];
            int i28 = iArr[1];
            boolean z26 = com.tencent.mm.sdk.platformtools.x.f182570a;
            int i29 = i26 / 4;
            int[] iArr2 = new int[i29];
            int i36 = 0;
            int i37 = 0;
            while (i36 < i29) {
                int i38 = i37 + 1;
                int i39 = i38 + 1;
                int i46 = i39 + 1;
                iArr2[i36] = ((bArr[i37] & 255) << 16) | ((bArr[i46] & 255) << 24) | ((bArr[i38] & 255) << 8) | (bArr[i39] & 255);
                i36++;
                i37 = i46 + 1;
            }
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i28));
                arrayList2.add(Integer.valueOf(i27));
                Object obj = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "bitmapFromRgba", "(II[B)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "bitmapFromRgba", "(II[B)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap.setPixels(iArr2, 0, i27, 0, 0, i27, i28);
            } catch (Exception e17) {
                m2.n("MicroMsg.BitmapUtil", e17, "bitmapFromRgba throw Exception", new Object[0]);
                bitmapCreateBitmap = null;
            }
            if (bitmapCreateBitmap == null) {
                m2.e("MicroMsg.WxQBar", "encodeCustom: decode Bitmap error, return null", null);
            }
            return bitmapCreateBitmap;
        }
        m2.e("MicroMsg.WxQBarUtil", "EncodeCustom data null", null);
        i17 = -1;
        byte[] bArrF2 = lc5.h.f(byteBufferAllocateDirect);
        c(bitmapB);
        c(bitmapB2);
        c(bitmapB3);
        c(bitmapB4);
        c(bitmapB5);
        c(bitmapB6);
        if (i17 == 0) {
        }
        m2.e("MicroMsg.WxQBar", "result:%d sizeOut:%d", Integer.valueOf(i17), Integer.valueOf(iArr[0]));
        return null;
    }

    public static Bitmap b(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (IOException e16) {
            e = e16;
            fileInputStream = null;
        } catch (Throwable th6) {
            th = th6;
            e8.c(fileInputStream2);
            throw th;
        }
        try {
            try {
                Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.K(fileInputStream);
                e8.c(fileInputStream);
                return bitmapK;
            } catch (Throwable th7) {
                th = th7;
                fileInputStream2 = fileInputStream;
                e8.c(fileInputStream2);
                throw th;
            }
        } catch (IOException e17) {
            e = e17;
            m2.n("MicroMsg.WxQBar", e, "pathToBitmap error! path:" + str, new Object[0]);
            e8.c(fileInputStream);
            return null;
        }
    }

    public static void c(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                bitmap.recycle();
            } catch (Throwable unused) {
            }
        }
    }
}

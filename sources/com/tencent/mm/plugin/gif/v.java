package com.tencent.mm.plugin.gif;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public abstract class v {
    public static Bitmap a(byte[] bArr) {
        if (x8.M0(bArr)) {
            return null;
        }
        int[] iArr = new int[4];
        int[] iArr2 = new int[4];
        long jNativeInitWxAMDecoder = MMWXGFJNI.nativeInitWxAMDecoder();
        if (jNativeInitWxAMDecoder == 0) {
            m2.s("MicroMsg.GIF.MMWXGFUtil", "Cpan init wxam decoder failed.", null);
        }
        int iNativeDecodeBufferHeader = MMWXGFJNI.nativeDecodeBufferHeader(jNativeInitWxAMDecoder, bArr, bArr.length);
        if (iNativeDecodeBufferHeader != 0) {
            m2.s("MicroMsg.GIF.MMWXGFUtil", "Cpan WXGF decode buffer header failed. result:%d", Integer.valueOf(iNativeDecodeBufferHeader));
        }
        int iNativeGetOption = MMWXGFJNI.nativeGetOption(jNativeInitWxAMDecoder, bArr, bArr.length, iArr);
        if (iNativeGetOption != 0) {
            m2.s("MicroMsg.GIF.MMWXGFUtil", "Cpan WXGF get option failed. result:%d", Integer.valueOf(iNativeGetOption));
        }
        int i16 = iArr[1];
        int i17 = iArr[2];
        if (i16 <= 0 || i17 <= 0) {
            return null;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/gif/MMWXGFUtil", "getWXGFFirstBitmap", "([B)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/gif/MMWXGFUtil", "getWXGFFirstBitmap", "([B)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        MMWXGFJNI.nativeDecodeBufferFrame(jNativeInitWxAMDecoder, null, 0, bitmapCreateBitmap, iArr2);
        MMWXGFJNI.nativeUninit(jNativeInitWxAMDecoder);
        return bitmapCreateBitmap;
    }
}

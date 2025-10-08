package com.tencent.mm.plugin.webview.ui.tools;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Base64;
import io.flutter.embedding.android.KeyboardMap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class z0 {

    /* renamed from: a */
    public static final HashMap f177500a = new HashMap();

    public static Bitmap a(String str) {
        Bitmap bitmapDecodeByteArray;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        HashMap map = f177500a;
        WeakReference weakReference = (WeakReference) map.get(str);
        if (weakReference != null && weakReference.get() != null && !((Bitmap) weakReference.get()).isRecycled()) {
            return (Bitmap) weakReference.get();
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        if (bArrDecode == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        int length = bArrDecode.length;
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(length));
        arrayList.add(0);
        arrayList.add(bArrDecode);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/RemoteUtil", "getBitmapFromBase64DataString", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        ie0.a.e(obj, BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), (BitmapFactory.Options) arrayList.get(3)), "com/tencent/mm/plugin/webview/ui/tools/RemoteUtil", "getBitmapFromBase64DataString", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        int width = options.outWidth;
        int height = options.outHeight;
        int iMin = Math.min(width, height);
        options.inJustDecodeBounds = false;
        if (iMin > 96) {
            options.inSampleSize = Math.max((int) ((iMin * 1.0f) / 96.0f), 1);
            int length2 = bArrDecode.length;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(options);
            arrayList2.add(Integer.valueOf(length2));
            arrayList2.add(0);
            arrayList2.add(bArrDecode);
            Object obj2 = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/RemoteUtil", "getBitmapFromBase64DataString", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), ((Integer) arrayList2.get(2)).intValue(), (BitmapFactory.Options) arrayList2.get(3));
            ie0.a.e(obj2, bitmapDecodeByteArray, "com/tencent/mm/plugin/webview/ui/tools/RemoteUtil", "getBitmapFromBase64DataString", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            if (bitmapDecodeByteArray == null) {
                return null;
            }
            width = bitmapDecodeByteArray.getWidth();
            height = bitmapDecodeByteArray.getHeight();
            iMin = Math.min(width, height);
        } else {
            int length3 = bArrDecode.length;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(options);
            arrayList3.add(Integer.valueOf(length3));
            arrayList3.add(0);
            arrayList3.add(bArrDecode);
            Object obj3 = new Object();
            Collections.reverse(arrayList3);
            ie0.a.d(obj3, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/RemoteUtil", "getBitmapFromBase64DataString", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList3.get(0), ((Integer) arrayList3.get(1)).intValue(), ((Integer) arrayList3.get(2)).intValue(), (BitmapFactory.Options) arrayList3.get(3));
            ie0.a.e(obj3, bitmapDecodeByteArray, "com/tencent/mm/plugin/webview/ui/tools/RemoteUtil", "getBitmapFromBase64DataString", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            if (bitmapDecodeByteArray == null) {
                return null;
            }
        }
        int i16 = iMin / 2;
        int iMax = Math.max((width / 2) - i16, 0);
        int iMax2 = Math.max((height / 2) - i16, 0);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(iMin));
        arrayList4.add(Integer.valueOf(iMin));
        arrayList4.add(Integer.valueOf(iMax2));
        arrayList4.add(Integer.valueOf(iMax));
        arrayList4.add(bitmapDecodeByteArray);
        Object obj4 = new Object();
        Collections.reverse(arrayList4);
        ie0.a.d(obj4, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/RemoteUtil", "getBitmapFromBase64DataString", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList4.get(0), ((Integer) arrayList4.get(1)).intValue(), ((Integer) arrayList4.get(2)).intValue(), ((Integer) arrayList4.get(3)).intValue(), ((Integer) arrayList4.get(4)).intValue());
        ie0.a.e(obj4, bitmapCreateBitmap, "com/tencent/mm/plugin/webview/ui/tools/RemoteUtil", "getBitmapFromBase64DataString", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        if (bitmapCreateBitmap != bitmapDecodeByteArray) {
            bitmapDecodeByteArray.recycle();
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, 96, 96, false);
        if (bitmapCreateBitmap != bitmapCreateScaledBitmap) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebView.RemoteUtil", "bitmap recycle %s", bitmapCreateBitmap.toString());
            bitmapCreateBitmap.recycle();
        }
        if (bitmapCreateScaledBitmap != null && !bitmapCreateScaledBitmap.isRecycled()) {
            map.put(str, new WeakReference(bitmapCreateScaledBitmap));
        }
        return bitmapCreateScaledBitmap;
    }

    public static void b(com.tencent.mm.plugin.webview.stub.v0 v0Var, int i16, Object... objArr) {
        ArrayList arrayList = new ArrayList();
        if (objArr == null || objArr.length == 0) {
            return;
        }
        try {
            for (Object obj : objArr) {
                arrayList.add(String.valueOf(obj));
            }
            v0Var.zh(i16, arrayList);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebView.RemoteUtil", "kvReport, ex = " + e16.getMessage(), null);
        }
    }

    public static int c(String str, int i16) {
        return (int) d(str, Long.valueOf(i16).longValue());
    }

    public static long d(String str, long j16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return j16;
        }
        if (str.startsWith("#") && str.length() == 4) {
            StringBuilder sb6 = new StringBuilder(str);
            sb6.insert(2, str.charAt(1));
            sb6.insert(4, str.charAt(2));
            sb6.insert(6, str.charAt(3));
            str = sb6.toString();
        }
        try {
            return Color.parseColor(str) & KeyboardMap.kValueMask;
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.RemoteUtil", "Failed to parse color: %s", str);
            return j16;
        }
    }

    public static boolean e(Bundle bundle, String str, String str2, com.tencent.mm.plugin.webview.stub.z0 z0Var, Runnable runnable) {
        if (z0Var == null) {
            if (runnable != null) {
                runnable.run();
            }
            return true;
        }
        Bundle bundle2 = new Bundle(3);
        bundle2.putBundle("open_ui_with_webview_ui_extras", bundle);
        bundle2.putString("open_ui_with_webview_ui_plugin_name", str);
        bundle2.putString("open_ui_with_webview_ui_plugin_entry", str2);
        try {
            z0Var.f1(101, bundle2);
            return true;
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebView.RemoteUtil", e16, "startUIWithWebViewUI, exp, pluginName %s, pluginEntry %s", str, str2);
            return false;
        } catch (Exception e17) {
            if (runnable != null) {
                runnable.run();
            }
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebView.RemoteUtil", e17, "startUIWithWebViewUI, exp, pluginName %s, pluginEntry %s", str, str2);
            return false;
        }
    }
}

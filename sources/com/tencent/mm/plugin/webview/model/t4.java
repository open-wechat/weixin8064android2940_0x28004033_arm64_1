package com.tencent.mm.plugin.webview.model;

import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class t4 implements xu0.h {

    /* renamed from: a */
    public final /* synthetic */ String f173055a;

    /* renamed from: b */
    public final /* synthetic */ String f173056b;

    /* renamed from: c */
    public final /* synthetic */ u4 f173057c;

    public t4(String str, String str2, u4 u4Var) {
        this.f173055a = str;
        this.f173056b = str2;
        this.f173057c = u4Var;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        Bitmap bitmapCopy;
        int i16 = bVar.f439712a;
        u4 u4Var = this.f173057c;
        if (i16 != 0 || bVar.f439715d == null) {
            v4.b(u4Var, false);
            return;
        }
        int iG = (int) (is4.a.g(com.tencent.mm.sdk.platformtools.a3.f181960a) * 48.0f);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bVar.f439715d, iG, iG, false);
        if (bitmapCreateScaledBitmap != null) {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Boolean.TRUE);
            arrayList.add(config);
            Collections.reverse(arrayList);
            ie0.a.d(bitmapCreateScaledBitmap, arrayList.toArray(), "com/tencent/mm/plugin/webview/model/WebViewShortcutManager$1", "onImageLoadFinish", "(Ljava/lang/String;Landroid/view/View;Lcom/tencent/mm/modelimage/loader/model/Response;)V", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            bitmapCopy = bitmapCreateScaledBitmap.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
            ie0.a.e(bitmapCreateScaledBitmap, bitmapCopy, "com/tencent/mm/plugin/webview/model/WebViewShortcutManager$1", "onImageLoadFinish", "(Ljava/lang/String;Landroid/view/View;Lcom/tencent/mm/modelimage/loader/model/Response;)V", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewShortcutManager", "bitmap recycle %s", bitmapCreateScaledBitmap);
            bitmapCreateScaledBitmap.recycle();
        } else {
            bitmapCopy = null;
        }
        Intent intentA = v4.a(bitmapCopy, this.f173055a, this.f173056b, true);
        if (intentA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewShortcutManager", "intent is null", null);
            v4.b(u4Var, false);
        } else {
            com.tencent.mm.sdk.platformtools.x3.i(new s4(this, intentA), 500L);
            v4.b(u4Var, true);
        }
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}

package com.tencent.mm.plugin.topstory.ui.home;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;
import java.util.ArrayList;
import java.util.Collections;
import nt0.kc;

/* loaded from: classes9.dex */
public class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c1 f165077d;

    /* renamed from: e */
    public final /* synthetic */ o94.y f165078e;

    /* renamed from: f */
    public final /* synthetic */ int f165079f;

    /* renamed from: g */
    public final /* synthetic */ String f165080g;

    /* renamed from: h */
    public final /* synthetic */ boolean f165081h;

    /* renamed from: i */
    public final /* synthetic */ j f165082i;

    public o0(j jVar, c1 c1Var, o94.y yVar, int i16, String str, boolean z16) {
        this.f165082i = jVar;
        this.f165077d = c1Var;
        this.f165078e = yVar;
        this.f165079f = i16;
        this.f165080g = str;
        this.f165081h = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f165082i;
        WebSearchWebView webSearchWebView = jVar.f165009i;
        c1 c1Var = this.f165077d;
        int width = c1Var.f164961b.getWidth();
        int height = c1Var.f164961b.getHeight();
        jVar.getClass();
        Bitmap bitmap = null;
        try {
            long jC = kc.c();
            Bitmap.Config config = Bitmap.Config.RGB_565;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf(width));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl", "captureWebView", "(Lcom/tencent/mm/plugin/websearch/webview/WebSearchWebView;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/topstory/ui/home/TopStoryHomeUIComponentImpl", "captureWebView", "(Lcom/tencent/mm/plugin/websearch/webview/WebSearchWebView;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            webSearchWebView.E0(new Canvas(bitmapCreateBitmap));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "captureWebView success, cost:" + (kc.c() - jC), null);
            i94.a.a(true);
            bitmap = bitmapCreateBitmap;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", th6, "captureWebView error", new Object[0]);
            i94.a.a(false);
        }
        jVar.f165004d.runOnUiThread(new n0(this, bitmap));
    }
}

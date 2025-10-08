package com.tencent.luggage.webview.default_impl;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Picture;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.ValueCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import zc.o0;

/* loaded from: classes6.dex */
public class f implements we.b {

    /* renamed from: d, reason: collision with root package name */
    public final Context f29245d;

    /* renamed from: e, reason: collision with root package name */
    public final DefaultWebView f29246e;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f29247f = new Handler(Looper.getMainLooper());

    public f(Context context) {
        this.f29245d = context;
        this.f29246e = new DefaultWebView(context);
    }

    @Override // we.b
    public void N(we.a aVar) {
        a aVar2 = new a(this, aVar);
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            aVar2.run();
        } else {
            this.f29247f.post(aVar2);
        }
    }

    @Override // vc.p
    public void addJavascriptInterface(Object obj, String str) {
        c cVar = new c(this, obj, str);
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            cVar.run();
        } else {
            this.f29247f.post(cVar);
        }
    }

    @Override // we.b
    public boolean canGoBack() {
        return this.f29246e.canGoBack();
    }

    @Override // we.b
    public void destroy() {
        this.f29246e.destroy();
    }

    @Override // vc.p
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        d dVar = new d(this, str, valueCallback);
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            dVar.run();
        } else {
            this.f29247f.post(dVar);
        }
    }

    @Override // we.b
    public Bitmap g() {
        Picture pictureCapturePicture = this.f29246e.capturePicture();
        if (pictureCapturePicture == null) {
            return null;
        }
        int width = pictureCapturePicture.getWidth();
        int height = pictureCapturePicture.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/luggage/webview/default_impl/DefaultWebCore", "captureBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/luggage/webview/default_impl/DefaultWebCore", "captureBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }

    @Override // vc.p
    public Context getContext() {
        return this.f29245d;
    }

    @Override // vc.p
    public String getUserAgent() {
        return "";
    }

    @Override // we.b
    public View getView() {
        return this.f29246e;
    }

    @Override // we.b
    public void goBack() {
        this.f29246e.goBack();
    }

    @Override // we.b
    public void loadData(String str, String str2, String str3) {
        this.f29246e.loadData(str, str2, str3);
    }

    @Override // we.b
    public void loadUrl(String str) {
        b bVar = new b(this, str);
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            bVar.run();
        } else {
            this.f29247f.post(bVar);
        }
    }

    @Override // we.b
    public void setContext(Context context) {
        Context context2 = this.f29245d;
        if (context2 instanceof MutableContextWrapper) {
            ((MutableContextWrapper) context2).setBaseContext(context);
        }
    }

    @Override // we.b
    public void setWebCore(o0 o0Var) {
    }

    @Override // we.b
    public void stopLoading() {
        this.f29246e.stopLoading();
    }

    @Override // we.b
    public void loadUrl(String str, Map map) {
        this.f29246e.loadUrl(str, map);
    }
}

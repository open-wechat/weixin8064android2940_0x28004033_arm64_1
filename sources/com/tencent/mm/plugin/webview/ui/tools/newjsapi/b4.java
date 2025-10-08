package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes3.dex */
public final class b4 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f175889a;

    public b4(long j16) {
        this.f175889a = j16;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((bVar != null ? bVar.f439714c : null) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "ImageLoader net download finish: url = %s, duration = " + (jCurrentTimeMillis - this.f175889a), str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "ImageLoader getCacheImage finish: url = " + str, null);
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

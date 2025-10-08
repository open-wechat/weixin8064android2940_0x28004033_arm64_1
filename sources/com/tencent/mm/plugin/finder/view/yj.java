package com.tencent.mm.plugin.finder.view;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class yj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f125382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dk f125383e;

    public yj(Bitmap bitmap, dk dkVar) {
        this.f125382d = bitmap;
        this.f125383e = dkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o65.d dVar = new o65.d();
        Bitmap resource = this.f125382d;
        kotlin.jvm.internal.o.f(resource, "$resource");
        dVar.b(resource);
        dk dkVar = this.f125383e;
        int width = dkVar.f124057s.getWidth();
        int height = dkVar.f124057s.getHeight();
        dVar.f316905b = width;
        dVar.f316906c = height;
        dVar.f316908e.f316957b.d();
        dVar.a(new xj(dkVar));
    }
}

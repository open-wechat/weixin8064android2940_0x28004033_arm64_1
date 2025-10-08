package com.tencent.mm.plugin.appbrand.service;

import com.tencent.magicbrush.ui.MagicBrushView;

/* loaded from: classes8.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MagicBrushView f83605d;

    /* renamed from: e */
    public final /* synthetic */ t f83606e;

    public s(t tVar, MagicBrushView magicBrushView) {
        this.f83606e = tVar;
        this.f83605d = magicBrushView;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f83606e;
        og.g gVar = tVar.f83614e;
        gVar.getClass();
        MagicBrushView view = this.f83605d;
        kotlin.jvm.internal.o.g(view, "view");
        gVar.f319443a.remove(view);
        tVar.f83613d.removeView(view);
    }
}

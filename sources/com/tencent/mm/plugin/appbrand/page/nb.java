package com.tencent.mm.plugin.appbrand.page;

import android.view.View;

/* loaded from: classes8.dex */
public class nb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View.OnLayoutChangeListener f81820d;

    /* renamed from: e */
    public final /* synthetic */ ob f81821e;

    public nb(ob obVar, View.OnLayoutChangeListener onLayoutChangeListener) {
        this.f81821e = obVar;
        this.f81820d = onLayoutChangeListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f81821e.f81854d.f82106a.I.removeOnLayoutChangeListener(this.f81820d);
    }
}

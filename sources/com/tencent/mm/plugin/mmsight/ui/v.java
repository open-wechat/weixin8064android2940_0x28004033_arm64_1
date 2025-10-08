package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f140635d;

    public v(w wVar) {
        this.f140635d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        x xVar = this.f140635d.f140641a.f140387x;
        if (xVar != null) {
            xVar.a(true);
        }
    }
}

package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f76204d;

    public m(h hVar) {
        this.f76204d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f76204d;
        r3 r3Var = hVar.f76176h;
        if (r3Var != null) {
            r3Var.dismiss();
            hVar.f76176h = null;
        }
    }
}

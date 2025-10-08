package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f76410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f76411e;

    public b1(r3 r3Var, c1 c1Var) {
        this.f76410d = r3Var;
        this.f76411e = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f76410d.dismiss();
        this.f76411e.finishProcess(null);
    }
}

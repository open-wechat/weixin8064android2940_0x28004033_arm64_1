package com.tencent.mm.plugin.multitalk.ui;

import android.view.View;
import com.tencent.mm.plugin.multitalk.model.j1;

/* loaded from: classes13.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f141469d;

    /* renamed from: e */
    public final /* synthetic */ View f141470e;

    public d(h hVar, View view) {
        this.f141469d = hVar;
        this.f141470e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f141469d;
        a aVar = hVar.f141476w;
        if (aVar != null) {
            ((j1) aVar).f141217a.a();
        }
        View view = this.f141470e;
        if (view != null) {
            hVar.u(view);
        }
    }
}

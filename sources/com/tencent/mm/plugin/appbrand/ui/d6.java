package com.tencent.mm.plugin.appbrand.ui;

import android.view.ViewGroup;

/* loaded from: classes8.dex */
public class d6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ di5.a f84430d;

    /* renamed from: e */
    public final /* synthetic */ e6 f84431e;

    public d6(e6 e6Var, di5.a aVar) {
        this.f84431e = e6Var;
        this.f84430d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e6 e6Var = this.f84431e;
        e6Var.setVisibility(8);
        if (e6Var.getParent() != null) {
            ((ViewGroup) e6Var.getParent()).removeView(e6Var);
        }
        id idVar = (id) e6Var.f84452y;
        com.tencent.mm.plugin.appbrand.widget.y yVar = idVar.f84567m;
        if (yVar != null) {
            yVar.stop();
        }
        idVar.removeAllViews();
        idVar.f84561d = null;
        di5.a aVar = this.f84430d;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}

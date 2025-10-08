package com.tencent.mm.matrix;

import com.tencent.mm.app.l2;

/* loaded from: classes11.dex */
public class x implements l2 {

    /* renamed from: d */
    public final /* synthetic */ y f64842d;

    public x(y yVar) {
        this.f64842d = yVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        o oVar = this.f64842d.f64846g;
        oVar.f64830m.postDelayed(oVar.f64829i, 3600000L);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        o oVar = this.f64842d.f64846g;
        oVar.f64830m.removeCallbacks(oVar.f64829i);
    }
}

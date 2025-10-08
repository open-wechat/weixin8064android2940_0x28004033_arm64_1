package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f81466d;

    /* renamed from: e */
    public final /* synthetic */ e f81467e;

    public d(e eVar, int i16) {
        this.f81467e = eVar;
        this.f81466d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f81467e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVarF = eVar.f81495d.F();
        int i16 = this.f81466d;
        if (lVarF != null && ((com.tencent.luggage.sdk.jsapi.component.b) eVar.f81495d.F()).F != null) {
            ((com.tencent.luggage.sdk.jsapi.component.b) eVar.f81495d.F()).F.setBackgroundColor(i16);
        }
        uc ucVar = eVar.f81495d.f81325q;
        if (ucVar != null) {
            ucVar.setBackgroundColor(i16);
        }
    }
}

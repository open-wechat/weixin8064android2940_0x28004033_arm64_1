package com.tencent.mm.plugin.card.ui;

import com.tencent.mm.plugin.card.model.CardInfo;

/* loaded from: classes13.dex */
public class l implements cm1.i {

    /* renamed from: a, reason: collision with root package name */
    public k f89683a;

    public l(k kVar) {
        this.f89683a = kVar;
    }

    @Override // cm1.i
    public cm1.j getItem(int i16) {
        k kVar = this.f89683a;
        if (kVar != null) {
            return (CardInfo) kVar.getItem(i16);
        }
        return null;
    }

    @Override // cm1.i
    public void onCreate() {
        if (this.f89683a != null) {
            gm1.t0.Ka().add(this.f89683a);
        }
    }

    @Override // cm1.i
    public void onDestroy() {
        if (this.f89683a != null) {
            gm1.t0.Ka().remove(this.f89683a);
            this.f89683a.t();
            this.f89683a = null;
        }
    }

    @Override // cm1.i
    public void onNotify() {
        k kVar = this.f89683a;
        if (kVar != null) {
            kVar.f();
        }
    }
}

package com.tencent.mm.plugin.finder.view;

/* loaded from: classes9.dex */
public final class ck implements ho4.f {

    /* renamed from: d */
    public final /* synthetic */ dk f123944d;

    public ck(dk dkVar) {
        this.f123944d = dkVar;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        y64.b player = this.f123944d.f124058t.getPlayer();
        if (player != null) {
            ((y64.v) player).C(true);
        }
    }

    @Override // ho4.f
    public void onResume() {
        y64.b player = this.f123944d.f124058t.getPlayer();
        if (player != null) {
            ((y64.v) player).C(false);
        }
    }

    @Override // ho4.f
    public void onStop() {
        y64.b player = this.f123944d.f124058t.getPlayer();
        if (player != null) {
            ((y64.v) player).C(true);
        }
    }
}

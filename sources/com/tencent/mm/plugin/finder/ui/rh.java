package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class rh extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122051g;

    public rh(FinderShareFeedRelUI finderShareFeedRelUI) {
        this.f122051g = finderShareFeedRelUI;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        boolean z16 = ev5 instanceof g42.f;
        FinderShareFeedRelUI finderShareFeedRelUI = this.f122051g;
        if (z16) {
            if (finderShareFeedRelUI.f121136y1.length() > 0) {
                ah0.v.V(new oh(ev5, finderShareFeedRelUI));
            }
        } else if (ev5 instanceof h42.s) {
            ah0.v.V(new ph(ev5, finderShareFeedRelUI));
        } else if (ev5 instanceof g42.a) {
            ah0.v.V(new qh(ev5, finderShareFeedRelUI));
        }
    }
}

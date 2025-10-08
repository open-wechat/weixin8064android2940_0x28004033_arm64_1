package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes3.dex */
public final class mj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderSharePostUI f104542d;

    /* renamed from: e */
    public final /* synthetic */ int f104543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj(FinderSharePostUI finderSharePostUI, int i16) {
        super(0);
        this.f104542d = finderSharePostUI;
        this.f104543e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderSharePostUI finderSharePostUI = this.f104542d;
        tw4.u7.makeText(finderSharePostUI, this.f104543e, 0).show();
        int i16 = FinderSharePostUI.f103799y;
        finderSharePostUI.T6();
        return oh5.f0.f319900a;
    }
}

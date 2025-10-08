package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class bj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderSharePostUI f103975d;

    /* renamed from: e */
    public final /* synthetic */ String f103976e;

    /* renamed from: f */
    public final /* synthetic */ String f103977f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(FinderSharePostUI finderSharePostUI, String str, String str2) {
        super(0);
        this.f103975d = finderSharePostUI;
        this.f103976e = str;
        this.f103977f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        FinderSharePostUI finderSharePostUI = this.f103975d;
        tw4.e1.F(finderSharePostUI.getContext(), finderSharePostUI.getResources().getString(R.string.f4w), "", false, new aj(finderSharePostUI, this.f103976e, this.f103977f));
        return oh5.f0.f319900a;
    }
}

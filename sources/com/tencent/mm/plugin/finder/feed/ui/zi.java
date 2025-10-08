package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class zi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderSharePostUI f104967d;

    /* renamed from: e */
    public final /* synthetic */ String f104968e;

    /* renamed from: f */
    public final /* synthetic */ String f104969f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi(FinderSharePostUI finderSharePostUI, String str, String str2) {
        super(0);
        this.f104967d = finderSharePostUI;
        this.f104968e = str;
        this.f104969f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        FinderSharePostUI finderSharePostUI = this.f104967d;
        tw4.e1.F(finderSharePostUI.getContext(), finderSharePostUI.getResources().getString(R.string.f4u), "", false, new yi(finderSharePostUI, this.f104968e, this.f104969f));
        return oh5.f0.f319900a;
    }
}

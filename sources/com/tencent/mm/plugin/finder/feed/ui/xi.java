package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class xi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderSharePostUI f104897d;

    /* renamed from: e */
    public final /* synthetic */ String f104898e;

    /* renamed from: f */
    public final /* synthetic */ String f104899f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi(FinderSharePostUI finderSharePostUI, String str, String str2) {
        super(0);
        this.f104897d = finderSharePostUI;
        this.f104898e = str;
        this.f104899f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        FinderSharePostUI finderSharePostUI = this.f104897d;
        tw4.e1.F(finderSharePostUI.getContext(), finderSharePostUI.getResources().getString(R.string.f4v), "", false, new wi(finderSharePostUI, this.f104898e, this.f104899f));
        return oh5.f0.f319900a;
    }
}

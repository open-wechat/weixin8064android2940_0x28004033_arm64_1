package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class ag extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiManageUI f103939d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(FinderPoiManageUI finderPoiManageUI) {
        super(0);
        this.f103939d = finderPoiManageUI;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity context = this.f103939d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return np2.c.e(context);
    }
}

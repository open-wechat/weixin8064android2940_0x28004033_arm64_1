package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class bg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiManageUI f103972d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(FinderPoiManageUI finderPoiManageUI) {
        super(0);
        this.f103972d = finderPoiManageUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderPoiManageUI finderPoiManageUI = this.f103972d;
        return new com.tencent.mm.plugin.finder.feed.pm(finderPoiManageUI, (com.tencent.mm.plugin.finder.feed.fm) ((oh5.n) finderPoiManageUI.f103711q).getValue());
    }
}

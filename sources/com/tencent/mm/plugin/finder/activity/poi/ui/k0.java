package com.tencent.mm.plugin.finder.activity.poi.ui;

/* loaded from: classes7.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96168d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        super(0);
        this.f96168d = finderPoiNormalLbsListUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f96168d.getIntent().getBooleanExtra("key_enable_store_promotion", false));
    }
}

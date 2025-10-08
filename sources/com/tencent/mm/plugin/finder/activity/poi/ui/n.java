package com.tencent.mm.plugin.finder.activity.poi.ui;

/* loaded from: classes7.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiLbsListUI f96177d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FinderPoiLbsListUI finderPoiLbsListUI) {
        super(0);
        this.f96177d = finderPoiLbsListUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f96177d.getIntent().getBooleanExtra("key_enable_store_promotion", false));
    }
}

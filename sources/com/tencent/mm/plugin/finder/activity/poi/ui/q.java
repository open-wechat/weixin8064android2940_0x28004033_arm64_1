package com.tencent.mm.plugin.finder.activity.poi.ui;

/* loaded from: classes10.dex */
public final class q extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiLbsListUI f96182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l22.e f96183e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(FinderPoiLbsListUI finderPoiLbsListUI, l22.e eVar) {
        super(3);
        this.f96182d = finderPoiLbsListUI;
        this.f96183e = eVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String poiId = (String) obj;
        String productId = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(poiId, "poiId");
        kotlin.jvm.internal.o.g(productId, "productId");
        this.f96182d.V6(this.f96183e, productId, zBooleanValue);
        return oh5.f0.f319900a;
    }
}

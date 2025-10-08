package com.tencent.mm.plugin.finder.activity.poi.ui;

/* loaded from: classes10.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96175d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l22.e f96176e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI, l22.e eVar) {
        super(3);
        this.f96175d = finderPoiNormalLbsListUI;
        this.f96176e = eVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String poiId = (String) obj;
        String productId = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(poiId, "poiId");
        kotlin.jvm.internal.o.g(productId, "productId");
        int i16 = FinderPoiNormalLbsListUI.P;
        this.f96175d.e7(this.f96176e, productId, zBooleanValue);
        return oh5.f0.f319900a;
    }
}

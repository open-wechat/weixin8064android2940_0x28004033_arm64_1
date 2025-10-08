package com.tencent.mm.plugin.finder.activity.poi.ui;

/* loaded from: classes10.dex */
public final class d0 implements k22.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderPoiLbsListUI f96141a;

    public d0(FinderPoiLbsListUI finderPoiLbsListUI) {
        this.f96141a = finderPoiLbsListUI;
    }

    @Override // k22.s
    public void a(String str, boolean z16) {
        if (str != null) {
            FinderPoiLbsListUI finderPoiLbsListUI = this.f96141a;
            if (kotlin.jvm.internal.o.b(finderPoiLbsListUI.D, str)) {
                return;
            }
            finderPoiLbsListUI.D = str;
            FinderPoiLbsListUI.X6(finderPoiLbsListUI, str, z16, false, 4, null);
        }
    }
}

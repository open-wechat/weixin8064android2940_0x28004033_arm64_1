package com.tencent.mm.plugin.finder.activity.poi.ui;

import com.tencent.mm.sdk.platformtools.m2;
import s65.o3;

/* loaded from: classes10.dex */
public final class w0 extends o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96195a;

    public w0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        this.f96195a = finderPoiNormalLbsListUI;
    }

    @Override // s65.o3
    public void b(int i16) {
        FinderPoiNormalLbsListUI finderPoiNormalLbsListUI = this.f96195a;
        h0 streamType = finderPoiNormalLbsListUI.getS();
        boolean z16 = finderPoiNormalLbsListUI.f96122q;
        f0 f0Var = finderPoiNormalLbsListUI.f96121J;
        f0Var.getClass();
        kotlin.jvm.internal.o.g(streamType, "streamType");
        boolean zA = z16 ? f0Var.f96149d.a(streamType) : f0Var.f96148c.a(streamType);
        m2.j("Finder.FinderPoiLbsListNewUI", "checkLoadMore isSearchIng:" + finderPoiNormalLbsListUI.f96122q + " hasMore:" + zA + " isRequest=" + finderPoiNormalLbsListUI.A, null);
        if (zA && !finderPoiNormalLbsListUI.A) {
            FinderPoiNormalLbsListUI.f7(finderPoiNormalLbsListUI, finderPoiNormalLbsListUI.f96129x, finderPoiNormalLbsListUI.f96122q, true, false, finderPoiNormalLbsListUI.Y6(), 0, 40, null);
            finderPoiNormalLbsListUI.E = true;
        }
        FinderPoiNormalLbsListUI.U6(finderPoiNormalLbsListUI, zA);
    }
}

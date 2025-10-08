package com.tencent.mm.plugin.finder.activity.poi.ui;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public final /* synthetic */ class v0 extends kotlin.jvm.internal.m implements di5.l {
    public v0(Object obj) {
        super(1, obj, FinderPoiNormalLbsListUI.class, "initAdapter", "initAdapter(Ljava/util/ArrayList;)Lcom/tencent/mm/view/recyclerview/WxRecyclerAdapter;", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList p06 = (ArrayList) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        final FinderPoiNormalLbsListUI finderPoiNormalLbsListUI = (FinderPoiNormalLbsListUI) this.receiver;
        int i16 = FinderPoiNormalLbsListUI.P;
        finderPoiNormalLbsListUI.getClass();
        p0 p0Var = new p0(p06, finderPoiNormalLbsListUI, new c75.s() { // from class: com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiNormalLbsListUI$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                switch (type) {
                    case 2:
                        return new k22.b0(finderPoiNormalLbsListUI.L);
                    case 3:
                    default:
                        return new k22.l();
                    case 4:
                        return new k22.m();
                    case 5:
                        return new k22.n();
                    case 6:
                        return new k22.j();
                    case 7:
                        return new k22.r();
                    case 8:
                        return new k22.o();
                }
            }
        });
        p0Var.f20417p = new n0(finderPoiNormalLbsListUI);
        p0Var.f20416o = new o0(finderPoiNormalLbsListUI, p06);
        return p0Var;
    }
}

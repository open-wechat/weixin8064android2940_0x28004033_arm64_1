package com.tencent.mm.plugin.card.ui.v3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;
import wq4.r90;

/* loaded from: classes4.dex */
public final class g1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89942a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f89943b;

    public g1(VipCardListUI vipCardListUI, String str) {
        this.f89942a = vipCardListUI;
        this.f89943b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.CardHomePageNewUI", "errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        VipCardListUI vipCardListUI = this.f89942a;
        if (i16 == 0 && fVar.f66521b == 0) {
            r90 r90Var = (r90) fVar.f66523d;
            m2.j("MicroMsg.CardHomePageNewUI", "retCode: %s", Integer.valueOf(r90Var.f408884d));
            if (r90Var.f408884d == 0) {
                Iterator it = vipCardListUI.f89899w.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    t0 t0Var = (t0) it.next();
                    if (kotlin.jvm.internal.o.b(t0Var.a().f395851d, this.f89943b)) {
                        vipCardListUI.f89899w.remove(t0Var);
                        WxRecyclerAdapter wxRecyclerAdapter = vipCardListUI.f89898v;
                        if (wxRecyclerAdapter == null) {
                            kotlin.jvm.internal.o.o("mVipCardListAdapter");
                            throw null;
                        }
                        wxRecyclerAdapter.notifyDataSetChanged();
                    }
                }
            } else {
                um1.a0.r(vipCardListUI, r90Var.f408885e);
            }
        } else {
            um1.a0.q(vipCardListUI, "");
        }
        Boolean bool = Boolean.FALSE;
        int i17 = VipCardListUI.T;
        vipCardListUI.R6(bool);
        return oh5.f0.f319900a;
    }
}

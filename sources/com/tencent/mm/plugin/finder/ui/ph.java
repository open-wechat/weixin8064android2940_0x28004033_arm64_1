package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class ph extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h42.a f121926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121927e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph(h42.a aVar, FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f121926d = aVar;
        this.f121927e = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderObject feedObject;
        zd2 object_extend;
        String string;
        h42.s sVar = (h42.s) this.f121926d;
        int i16 = sVar.f258969h;
        int i17 = sVar.f258973l;
        FinderShareFeedRelUI finderShareFeedRelUI = this.f121927e;
        if (i16 >= 0) {
            finderShareFeedRelUI.V1 = FinderShareFeedRelUI.n7(finderShareFeedRelUI, i16);
            finderShareFeedRelUI.u7().f101585z = finderShareFeedRelUI.V1;
        }
        if (i17 >= 0) {
            boolean z16 = true;
            if (i17 != finderShareFeedRelUI.X1) {
                finderShareFeedRelUI.X1 = i17;
                if (i17 <= 1 && finderShareFeedRelUI.R1) {
                    com.tencent.mm.plugin.finder.feed.v8 v8Var = finderShareFeedRelUI.B;
                    if (v8Var == null) {
                        kotlin.jvm.internal.o.o("viewCallback");
                        throw null;
                    }
                    if (v8Var.l().getEnableRefresh() && finderShareFeedRelUI.u7().f101565J) {
                        zk zkVar = finderShareFeedRelUI.A;
                        if (zkVar == null) {
                            kotlin.jvm.internal.o.o("presenter");
                            throw null;
                        }
                        zkVar.s0();
                    }
                }
            }
            if (finderShareFeedRelUI.M1 || (finderShareFeedRelUI.getContext() instanceof FinderShareFeedAffinityUI)) {
                FinderItem finderItemH = cl2.k.f24702a.h(sVar.f258972k);
                Long lValueOf = finderItemH != null ? Long.valueOf(finderItemH.getId()) : null;
                FinderItem finderItem = finderShareFeedRelUI.W1;
                if (!kotlin.jvm.internal.o.b(lValueOf, finderItem != null ? Long.valueOf(finderItem.getId()) : null)) {
                    finderShareFeedRelUI.W1 = finderItemH;
                    if (finderItemH != null && (feedObject = finderItemH.getFeedObject()) != null && (object_extend = feedObject.getObject_extend()) != null && (string = object_extend.getString(25)) != null && finderShareFeedRelUI.M1) {
                        String str = finderShareFeedRelUI.f121135y0;
                        if (str != null && str.length() != 0) {
                            z16 = false;
                        }
                        if (z16) {
                            ((com.tencent.mm.plugin.finder.assist.q9) ((oh5.n) finderShareFeedRelUI.N1).getValue()).a(string);
                        } else {
                            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
                            ((com.tencent.mm.feature.lite.i) g0Var).lb(finderShareFeedRelUI.f121135y0, "onFinderFeedFocusChange", "{\"currentTid\": \"" + string + "\"}");
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

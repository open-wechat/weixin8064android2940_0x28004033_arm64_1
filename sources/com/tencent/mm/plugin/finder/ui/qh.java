package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class qh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h42.a f122023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122024e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh(h42.a aVar, FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f122023d = aVar;
        this.f122024e = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderItem finderItemH;
        FinderObject feedObject;
        zd2 object_extend;
        String string;
        g42.a aVar = (g42.a) this.f122023d;
        if (aVar.f236004d == 12 && (finderItemH = cl2.k.f24702a.h(aVar.f236005e)) != null && (feedObject = finderItemH.getFeedObject()) != null && (object_extend = feedObject.getObject_extend()) != null && (string = object_extend.getString(25)) != null) {
            FinderShareFeedRelUI finderShareFeedRelUI = this.f122024e;
            String str = finderShareFeedRelUI.f121135y0;
            if (str == null || str.length() == 0) {
                ((com.tencent.mm.plugin.finder.assist.q9) ((oh5.n) finderShareFeedRelUI.N1).getValue()).b(string);
            } else {
                i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
                ((com.tencent.mm.feature.lite.i) g0Var).lb(finderShareFeedRelUI.f121135y0, "onFinderFeedNegativeFeedback", "{\"currentTid\": \"" + string + "\"}");
            }
        }
        return oh5.f0.f319900a;
    }
}

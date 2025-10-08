package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import wq4.o22;
import wq4.p22;

/* loaded from: classes9.dex */
public final class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAfterPluginRecommendLiveView f110304d;

    public u0(FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView) {
        this.f110304d = finderLiveAfterPluginRecommendLiveView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p22 p22Var;
        FinderObject finderObject;
        y00.i0 i0Var;
        FinderObject finderObject2;
        y00.i0 i0Var2;
        FinderObject finderObject3;
        y00.i0 i0Var3;
        FinderObject finderObject4;
        y00.i0 i0Var4;
        FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView = this.f110304d;
        if (finderLiveAfterPluginRecommendLiveView.isShown() && (p22Var = finderLiveAfterPluginRecommendLiveView.f109392q) != null) {
            LinkedList card_list = p22Var.f407000h;
            kotlin.jvm.internal.o.f(card_list, "card_list");
            o22 o22Var = (o22) ph5.n0.Y(card_list, 0);
            if (o22Var != null && (finderObject4 = (FinderObject) o22Var.getCustom(2)) != null && (i0Var4 = finderLiveAfterPluginRecommendLiveView.f109395t) != null) {
                y00.i0.b(i0Var4, finderObject4, finderLiveAfterPluginRecommendLiveView.f109383e, null, null, null, false, 60, null);
            }
            kotlin.jvm.internal.o.f(card_list, "card_list");
            o22 o22Var2 = (o22) ph5.n0.Y(card_list, 1);
            if (o22Var2 != null && (finderObject3 = (FinderObject) o22Var2.getCustom(2)) != null && (i0Var3 = finderLiveAfterPluginRecommendLiveView.f109395t) != null) {
                y00.i0.b(i0Var3, finderObject3, finderLiveAfterPluginRecommendLiveView.f109384f, null, null, null, false, 60, null);
            }
            kotlin.jvm.internal.o.f(card_list, "card_list");
            o22 o22Var3 = (o22) ph5.n0.Y(card_list, 2);
            if (o22Var3 != null && (finderObject2 = (FinderObject) o22Var3.getCustom(2)) != null && (i0Var2 = finderLiveAfterPluginRecommendLiveView.f109395t) != null) {
                y00.i0.b(i0Var2, finderObject2, finderLiveAfterPluginRecommendLiveView.f109385g, null, null, null, false, 60, null);
            }
            kotlin.jvm.internal.o.f(card_list, "card_list");
            o22 o22Var4 = (o22) ph5.n0.Y(card_list, 3);
            if (o22Var4 == null || (finderObject = (FinderObject) o22Var4.getCustom(2)) == null || (i0Var = finderLiveAfterPluginRecommendLiveView.f109395t) == null) {
                return;
            }
            y00.i0.b(i0Var, finderObject, finderLiveAfterPluginRecommendLiveView.f109386h, null, null, null, false, 60, null);
        }
    }
}

package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class j7 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f112175d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p7 f112176e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(WxRecyclerView wxRecyclerView, p7 p7Var) {
        super(3);
        this.f112175d = wxRecyclerView;
        this.f112176e = p7Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ((Number) obj3).intValue();
        WxRecyclerView wxRecyclerView = this.f112175d;
        int i16 = wxRecyclerView.getContext().getResources().getDisplayMetrics().heightPixels;
        int translationY = (int) ((i16 - iIntValue) + wxRecyclerView.getTranslationY());
        p7 p7Var = this.f112176e;
        p7Var.Q = translationY;
        if (zBooleanValue) {
            p7Var.Q(p7Var.R);
        }
        com.tencent.mm.sdk.platformtools.m2.j(p7Var.f112789J, "moveRv empty: " + i16 + " - " + iIntValue + " = " + p7Var.Q, null);
        return oh5.f0.f319900a;
    }
}

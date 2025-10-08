package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewGroup;
import wq4.vi2;

/* loaded from: classes9.dex */
public final class t8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gf5.m4 f192640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v8 f192641e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vi2 f192642f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ChattingItemAppMsgFinderProduct$AppMsgFinderProductHolder f192643g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f192644h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(gf5.m4 m4Var, v8 v8Var, vi2 vi2Var, ChattingItemAppMsgFinderProduct$AppMsgFinderProductHolder chattingItemAppMsgFinderProduct$AppMsgFinderProductHolder, float f16) {
        super(0);
        this.f192640d = m4Var;
        this.f192641e = v8Var;
        this.f192642f = vi2Var;
        this.f192643g = chattingItemAppMsgFinderProduct$AppMsgFinderProductHolder;
        this.f192644h = f16;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup priceLayout;
        View childAt;
        gf5.j4 j4VarD = this.f192640d.d();
        ChattingItemAppMsgFinderProduct$AppMsgFinderProductHolder chattingItemAppMsgFinderProduct$AppMsgFinderProductHolder = this.f192643g;
        if (j4VarD != null) {
            this.f192641e.h(this.f192642f, chattingItemAppMsgFinderProduct$AppMsgFinderProductHolder, this.f192644h);
        }
        ViewGroup priceLayout2 = chattingItemAppMsgFinderProduct$AppMsgFinderProductHolder.getPriceLayout();
        if ((priceLayout2 != null ? priceLayout2.getChildCount() : 0) > 0 && (priceLayout = chattingItemAppMsgFinderProduct$AppMsgFinderProductHolder.getPriceLayout()) != null && (childAt = priceLayout.getChildAt(0)) != null) {
            ((nx.l) ((ox.o1) bv4.n0.c(ox.o1.class))).cb(childAt, this.f192642f, is4.a.a(childAt.getContext(), 175.0f), false, true);
        }
        return oh5.f0.f319900a;
    }
}

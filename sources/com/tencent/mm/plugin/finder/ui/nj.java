package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes.dex */
public final class nj implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ kotlin.jvm.internal.h0 f121862a;

    /* renamed from: b */
    public final /* synthetic */ RefreshLoadMoreLayout f121863b;

    /* renamed from: c */
    public final /* synthetic */ View f121864c;

    /* renamed from: d */
    public final /* synthetic */ FinderWxProfileJumpDetailUI f121865d;

    public nj(kotlin.jvm.internal.h0 h0Var, RefreshLoadMoreLayout refreshLoadMoreLayout, View view, FinderWxProfileJumpDetailUI finderWxProfileJumpDetailUI) {
        this.f121862a = h0Var;
        this.f121863b = refreshLoadMoreLayout;
        this.f121864c = view;
        this.f121865d = finderWxProfileJumpDetailUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ah0.v.V(new mj((com.tencent.mm.modelbase.f) obj, this.f121862a, this.f121863b, this.f121864c, this.f121865d));
        return oh5.f0.f319900a;
    }
}

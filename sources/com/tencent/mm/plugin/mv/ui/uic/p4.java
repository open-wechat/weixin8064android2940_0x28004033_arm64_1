package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;

/* loaded from: classes4.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v4 f142541d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(v4 v4Var) {
        super(0);
        this.f142541d = v4Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new WxLinearLayoutManager(this.f142541d.getContext(), 0, false);
    }
}

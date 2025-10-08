package com.tencent.mm.pluginsdk.ui.otherway;

import com.tencent.mm.pluginsdk.model.k2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes6.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f180555d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var) {
        super(1);
        this.f180555d = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).intValue();
        s0 s0Var = this.f180555d;
        WxRecyclerAdapter wxRecyclerAdapter = s0Var.f180562o;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.A0(s0Var.f());
        }
        k2 k2Var = s0Var.f180563p;
        if (k2Var != null) {
            k2Var.a(s0Var.f180570f.size());
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = s0Var.f180562o;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.notifyDataSetChanged();
        }
        return oh5.f0.f319900a;
    }
}

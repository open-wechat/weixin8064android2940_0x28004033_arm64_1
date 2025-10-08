package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class o7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p7 f112689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f112690e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(p7 p7Var, View view) {
        super(0);
        this.f112689d = p7Var;
        this.f112690e = view;
    }

    @Override // di5.a
    public Object invoke() {
        p7 p7Var = this.f112689d;
        WxRecyclerView wxRecyclerView = p7Var.N;
        if (wxRecyclerView != null) {
            wxRecyclerView.post(new n7(p7Var, this.f112690e));
        }
        return oh5.f0.f319900a;
    }
}

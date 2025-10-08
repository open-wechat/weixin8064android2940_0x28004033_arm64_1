package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import wq4.lh4;

/* loaded from: classes9.dex */
public final class t4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v4 f142641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lh4 f142642e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(v4 v4Var, lh4 lh4Var) {
        super(0);
        this.f142641d = v4Var;
        this.f142642e = lh4Var;
    }

    @Override // di5.a
    public Object invoke() {
        v4 v4Var = this.f142641d;
        AppCompatActivity activity = v4Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((x6) d05.z.f207384a.a(activity).a(x6.class)).B3(this.f142642e, v4Var.f142684s, 2);
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f99289d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f99290e;

    /* renamed from: f */
    public final /* synthetic */ f4 f99291f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(c75.s0 s0Var, FinderJumpInfo finderJumpInfo, f4 f4Var) {
        super(1);
        this.f99289d = s0Var;
        this.f99290e = finderJumpInfo;
        this.f99291f = f4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = this.f99289d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y42.l0 l0Var = new y42.l0(this.f99290e);
        l0Var.f429616f = this.f99291f.f97746g;
        y42.t2.g(t2Var, context, l0Var, 0, this.f99289d, 4, null);
        return oh5.f0.f319900a;
    }
}

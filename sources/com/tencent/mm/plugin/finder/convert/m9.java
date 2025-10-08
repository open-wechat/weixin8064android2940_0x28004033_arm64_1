package com.tencent.mm.plugin.finder.convert;

import android.view.MotionEvent;

/* loaded from: classes2.dex */
public final class m9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f98323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98324e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9(od odVar, c75.s0 s0Var) {
        super(1);
        this.f98323d = odVar;
        this.f98324e = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent it = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(it, "it");
        od.p(this.f98323d, this.f98324e, it);
        return oh5.f0.f319900a;
    }
}

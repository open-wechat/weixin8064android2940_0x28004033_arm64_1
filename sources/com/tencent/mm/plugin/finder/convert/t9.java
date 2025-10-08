package com.tencent.mm.plugin.finder.convert;

import android.view.MotionEvent;

/* loaded from: classes2.dex */
public final class t9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f98889d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98890e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(od odVar, c75.s0 s0Var) {
        super(1);
        this.f98889d = odVar;
        this.f98890e = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent it = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(it, "it");
        od.p(this.f98889d, this.f98890e, it);
        return oh5.f0.f319900a;
    }
}

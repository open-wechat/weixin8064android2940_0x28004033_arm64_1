package com.tencent.mm.plugin.finder.live.plugin;

import wq4.a15;

/* loaded from: classes.dex */
public final class vn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ no f108760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a15 f108761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f108762f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn(no noVar, a15 a15Var, long j16) {
        super(0);
        this.f108760d = noVar;
        this.f108761e = a15Var;
        this.f108762f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        tw4.u7.makeText(this.f108760d.f3734d.getContext(), "\u8be5\u6279\u6b21d = " + this.f108761e.getString(3) + " \u8fc7\u671f\u65f6\u95f4 = " + this.f108762f, 0).show();
        return oh5.f0.f319900a;
    }
}

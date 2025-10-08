package com.tencent.mm.plugin.mv.ui.shake;

import oh5.f0;

/* loaded from: classes9.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f142154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f142155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f142156f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(long j16, long j17, a0 a0Var) {
        super(0);
        this.f142154d = j16;
        this.f142155e = j17;
        this.f142156f = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        long j16 = this.f142154d;
        if (j16 > 0) {
            long j17 = this.f142155e;
            if (j17 > 0 && j17 - j16 > 0) {
                a0.a(this.f142156f, (int) j16);
            }
        }
        return f0.f319900a;
    }
}

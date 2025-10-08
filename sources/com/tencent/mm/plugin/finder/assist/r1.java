package com.tencent.mm.plugin.finder.assist;

import wq4.l04;

/* loaded from: classes2.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f97029d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(long j16) {
        super(1);
        this.f97029d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((l04) obj).f403637d == this.f97029d);
    }
}

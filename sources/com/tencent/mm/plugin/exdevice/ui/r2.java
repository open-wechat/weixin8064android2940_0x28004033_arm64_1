package com.tencent.mm.plugin.exdevice.ui;

import wq4.dv2;

/* loaded from: classes7.dex */
public final class r2 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final long f94093d;

    /* renamed from: e, reason: collision with root package name */
    public final dv2 f94094e;

    public r2(ExdeviceFollowsUI exdeviceFollowsUI, long j16, dv2 follow) {
        kotlin.jvm.internal.o.g(follow, "follow");
        this.f94093d = j16;
        this.f94094e = follow;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f94093d;
    }

    @Override // c75.c
    public int h() {
        return 4;
    }
}

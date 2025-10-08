package com.tencent.mm.booter;

import android.content.Intent;

/* loaded from: classes10.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i1 f60487d = new i1();

    public i1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b1 pending = (b1) obj;
        kotlin.jvm.internal.o.g(pending, "pending");
        StringBuilder sb6 = new StringBuilder("exe pending ");
        sb6.append(pending.f60397a);
        sb6.append(" withKernel: syncNum=");
        Intent intent = pending.f60398b;
        sb6.append(intent.getLongExtra("notfiy_sync_num", 0L));
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.NotifyReceiver", sb6.toString(), null);
        w1.f60676a.c(intent);
        return Boolean.TRUE;
    }
}

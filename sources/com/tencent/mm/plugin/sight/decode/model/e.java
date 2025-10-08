package com.tencent.mm.plugin.sight.decode.model;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f152671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f152672e;

    public e(s sVar, double d16) {
        this.f152672e = sVar;
        this.f152671d = d16;
    }

    @Override // java.lang.Runnable
    public void run() {
        double d16 = this.f152671d;
        Double dValueOf = Double.valueOf(d16);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.SightPlayController", "SeekToFrame   %f  %s", dValueOf, c4.b(true));
        this.f152672e.B = d16;
    }
}

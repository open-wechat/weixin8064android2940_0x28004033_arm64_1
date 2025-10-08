package com.tencent.mm.modelstat;

import com.tencent.mm.network.v2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f67431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f67432e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f67433f;

    public u0(v0 v0Var, int i16, int i17, int i18) {
        this.f67431d = i16;
        this.f67432e = i17;
        this.f67433f = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.f67431d;
        long j17 = this.f67432e;
        boolean zA = v2.a(a3.f181960a);
        int i16 = this.f67433f;
        if (zA) {
            m2.j("MicroMsg.NetStatStorageLogic", "dknetflow wifi recv:%d send:%d type:%d", Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i16));
            e0.b(j16, j17, i16);
        } else {
            m2.j("MicroMsg.NetStatStorageLogic", "dknetflow mobile recv:%d send:%d type:%d", Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i16));
            e0.a(j16, j17, i16);
        }
    }
}

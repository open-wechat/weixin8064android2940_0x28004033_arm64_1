package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class y implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f93562d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f93563e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f93564f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f93565g;

    public y(d0 d0Var, long j16, String str, int i16) {
        this.f93565g = d0Var;
        this.f93562d = j16;
        this.f93563e = str;
        this.f93564f = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        yv1.w wVarA = yv1.h1.a();
        long j16 = this.f93562d;
        int iC = wVarA.c(j16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "now it is time to check the sync connect state, brand name = %s, deviceid = %d, bluetooth version = %d, connect state = %d", this.f93563e, Long.valueOf(j16), Integer.valueOf(this.f93564f), Integer.valueOf(iC));
        d0 d0Var = this.f93565g;
        d0Var.b(j16);
        d0Var.f93323d.remove(Long.valueOf(j16));
        return false;
    }
}

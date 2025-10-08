package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class z implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f93570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f93571e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f93572f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f93573g;

    public z(d0 d0Var, long j16, String str, int i16) {
        this.f93573g = d0Var;
        this.f93570d = j16;
        this.f93571e = str;
        this.f93572f = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        yv1.w wVarA = yv1.h1.a();
        long j16 = this.f93570d;
        int iC = wVarA.c(j16);
        Long lValueOf = Long.valueOf(j16);
        Integer numValueOf = Integer.valueOf(this.f93572f);
        Integer numValueOf2 = Integer.valueOf(iC);
        String str = this.f93571e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "now it is time to notify ui show the connect time out tips, brand name = %s, deviceid = %d, bluetooth version = %d, connect state = %d", str, lValueOf, numValueOf, numValueOf2);
        if (iC != 2) {
            l3.ga().m(str, 2);
        }
        this.f93573g.f93322c.remove(Long.valueOf(j16));
        return false;
    }
}

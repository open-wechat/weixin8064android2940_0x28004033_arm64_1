package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class l implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public long f93418d = 10;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f93419e;

    public l(o oVar) {
        this.f93419e = oVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        o oVar = this.f93419e;
        if (oVar.f93461a == null) {
            long j16 = this.f93418d;
            this.f93418d = j16 - 1;
            if (j16 > 0) {
                return true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExDeviceTaskService", "now retry count = %d", Long.valueOf(this.f93418d));
        if (this.f93418d <= 0) {
            return false;
        }
        oVar.c();
        return false;
    }
}

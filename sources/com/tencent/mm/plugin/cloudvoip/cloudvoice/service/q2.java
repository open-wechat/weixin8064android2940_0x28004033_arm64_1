package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class q2 {

    /* renamed from: a, reason: collision with root package name */
    public String f90636a = null;

    /* renamed from: b, reason: collision with root package name */
    public long f90637b = -1;

    /* renamed from: c, reason: collision with root package name */
    public long f90638c = -1;

    public boolean a() {
        if (!x8.K0(this.f90636a)) {
            if ((SystemClock.elapsedRealtime() - (this.f90638c + 3600)) / 1000 < this.f90637b) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "OpenVoiceSessionKey{sessionKey='" + this.f90636a + "', expireTicks=" + this.f90637b + ", initTicks=" + this.f90638c + '}';
    }
}

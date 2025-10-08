package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class j4 {

    /* renamed from: a, reason: collision with root package name */
    public String f140864a = null;

    /* renamed from: b, reason: collision with root package name */
    public long f140865b = -1;

    /* renamed from: c, reason: collision with root package name */
    public long f140866c = -1;

    public boolean a() {
        if (!x8.K0(this.f140864a)) {
            if ((SystemClock.elapsedRealtime() - (this.f140866c + 3600)) / 1000 < this.f140865b) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "ILinkSessionKey{sessionKey='" + this.f140864a + "', expireTicks=" + this.f140865b + ", initTicks=" + this.f140866c + '}';
    }
}

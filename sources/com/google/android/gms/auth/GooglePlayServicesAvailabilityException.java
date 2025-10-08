package com.google.android.gms.auth;

import android.content.Intent;

/* loaded from: classes11.dex */
public class GooglePlayServicesAvailabilityException extends UserRecoverableAuthException {
    private final int zzx;

    public GooglePlayServicesAvailabilityException(int i16, String str, Intent intent) {
        super(str, intent);
        this.zzx = i16;
    }

    public int getConnectionStatusCode() {
        return this.zzx;
    }
}

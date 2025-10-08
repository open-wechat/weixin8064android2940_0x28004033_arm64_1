package com.google.android.gms.common;

import android.content.Intent;

/* loaded from: classes11.dex */
public class GooglePlayServicesRepairableException extends UserRecoverableException {
    private final int zzbq;

    public GooglePlayServicesRepairableException(int i16, String str, Intent intent) {
        super(str, intent);
        this.zzbq = i16;
    }

    public int getConnectionStatusCode() {
        return this.zzbq;
    }
}

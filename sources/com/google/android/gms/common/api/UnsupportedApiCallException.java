package com.google.android.gms.common.api;

import com.google.android.gms.common.Feature;

/* loaded from: classes11.dex */
public final class UnsupportedApiCallException extends UnsupportedOperationException {
    private final Feature zzdr;

    public UnsupportedApiCallException(Feature feature) {
        this.zzdr = feature;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String strValueOf = String.valueOf(this.zzdr);
        StringBuilder sb6 = new StringBuilder(strValueOf.length() + 8);
        sb6.append("Missing ");
        sb6.append(strValueOf);
        return sb6.toString();
    }
}

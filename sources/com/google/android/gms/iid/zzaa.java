package com.google.android.gms.iid;

/* loaded from: classes11.dex */
public final class zzaa extends Exception {
    private final int errorCode;

    public zzaa(int i16, String str) {
        super(str);
        this.errorCode = i16;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }
}

package com.google.android.gms.wearable;

import java.io.IOException;

/* loaded from: classes11.dex */
public class ChannelIOException extends IOException {
    private final int zzg;
    private final int zzh;

    public ChannelIOException(String str, int i16, int i17) {
        super(str);
        this.zzg = i16;
        this.zzh = i17;
    }

    public int getAppSpecificErrorCode() {
        return this.zzh;
    }

    public int getCloseReason() {
        return this.zzg;
    }
}

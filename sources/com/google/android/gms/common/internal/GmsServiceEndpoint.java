package com.google.android.gms.common.internal;

/* loaded from: classes11.dex */
public class GmsServiceEndpoint {
    private final String mPackageName;
    private final int zztq;
    private final String zzue;
    private final boolean zzuf;

    public GmsServiceEndpoint(String str, String str2, boolean z16, int i16) {
        this.mPackageName = str;
        this.zzue = str2;
        this.zzuf = z16;
        this.zztq = i16;
    }

    public final int getBindFlags() {
        return this.zztq;
    }

    public final String getPackageName() {
        return this.mPackageName;
    }

    public final String zzcw() {
        return this.zzue;
    }
}

package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* loaded from: classes14.dex */
public final class zzxc {
    private final String zzbnr;
    private final Uri zzbns;
    private final String zzbnt;
    private final String zzbnu;
    private final boolean zzbnv;
    private final boolean zzbnw;

    public zzxc(Uri uri) {
        this(null, uri, "", "", false, false);
    }

    public final zzws<Double> zzb(String str, double d16) {
        return zzws.zza(this, str, d16);
    }

    public final zzws<Integer> zzd(String str, int i16) {
        return zzws.zza(this, str, i16);
    }

    public final zzws<Long> zze(String str, long j16) {
        return zzws.zza(this, str, j16);
    }

    public final zzws<Boolean> zzf(String str, boolean z16) {
        return zzws.zza(this, str, z16);
    }

    public final zzws<String> zzv(String str, String str2) {
        return zzws.zza(this, str, str2);
    }

    private zzxc(String str, Uri uri, String str2, String str3, boolean z16, boolean z17) {
        this.zzbnr = null;
        this.zzbns = uri;
        this.zzbnt = str2;
        this.zzbnu = str3;
        this.zzbnv = false;
        this.zzbnw = false;
    }
}

package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes14.dex */
public final class zzex<V> {
    private final zzws<V> zzaid;
    private final String zzny;

    private zzex(String str, zzws<V> zzwsVar) {
        Preconditions.checkNotNull(zzwsVar);
        this.zzaid = zzwsVar;
        this.zzny = str;
    }

    public static zzex<Double> zza(String str, double d16, double d17) {
        return new zzex<>(str, zzew.zzagc.zzb(str, -3.0d));
    }

    public static zzex<Long> zzb(String str, long j16, long j17) {
        return new zzex<>(str, zzew.zzagc.zze(str, j16));
    }

    public static zzex<Integer> zzc(String str, int i16, int i17) {
        return new zzex<>(str, zzew.zzagc.zzd(str, i16));
    }

    public static zzex<String> zzd(String str, String str2, String str3) {
        return new zzex<>(str, zzew.zzagc.zzv(str, str2));
    }

    public final V get() {
        return this.zzaid.get();
    }

    public final String getKey() {
        return this.zzny;
    }

    public static zzex<Boolean> zzb(String str, boolean z16, boolean z17) {
        return new zzex<>(str, zzew.zzagc.zzf(str, z16));
    }

    public final V get(V v16) {
        return v16 != null ? v16 : this.zzaid.get();
    }
}

package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes14.dex */
final class zzeq {
    final String name;
    final long zzafr;
    final long zzafs;
    final long zzaft;
    final long zzafu;
    final Long zzafv;
    final Long zzafw;
    final Boolean zzafx;
    final String zzti;

    public zzeq(String str, String str2, long j16, long j17, long j18, long j19, Long l16, Long l17, Boolean bool) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkArgument(j16 >= 0);
        Preconditions.checkArgument(j17 >= 0);
        Preconditions.checkArgument(j19 >= 0);
        this.zzti = str;
        this.name = str2;
        this.zzafr = j16;
        this.zzafs = j17;
        this.zzaft = j18;
        this.zzafu = j19;
        this.zzafv = l16;
        this.zzafw = l17;
        this.zzafx = bool;
    }

    public final zzeq zza(Long l16, Long l17, Boolean bool) {
        return new zzeq(this.zzti, this.name, this.zzafr, this.zzafs, this.zzaft, this.zzafu, l16, l17, (bool == null || bool.booleanValue()) ? bool : null);
    }

    public final zzeq zzac(long j16) {
        return new zzeq(this.zzti, this.name, this.zzafr, this.zzafs, j16, this.zzafu, this.zzafv, this.zzafw, this.zzafx);
    }

    public final zzeq zzad(long j16) {
        return new zzeq(this.zzti, this.name, this.zzafr, this.zzafs, this.zzaft, j16, this.zzafv, this.zzafw, this.zzafx);
    }

    public final zzeq zzie() {
        return new zzeq(this.zzti, this.name, this.zzafr + 1, 1 + this.zzafs, this.zzaft, this.zzafu, this.zzafv, this.zzafw, this.zzafx);
    }
}

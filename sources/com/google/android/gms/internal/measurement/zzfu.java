package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes11.dex */
public final class zzfu {
    private long value;
    private boolean zzakp;
    private final /* synthetic */ zzfr zzakq;
    private final long zzakr;
    private final String zzny;

    public zzfu(zzfr zzfrVar, String str, long j16) {
        this.zzakq = zzfrVar;
        Preconditions.checkNotEmpty(str);
        this.zzny = str;
        this.zzakr = j16;
    }

    public final long get() {
        if (!this.zzakp) {
            this.zzakp = true;
            this.value = this.zzakq.zziy().getLong(this.zzny, this.zzakr);
        }
        return this.value;
    }

    public final void set(long j16) {
        SharedPreferences.Editor editorEdit = this.zzakq.zziy().edit();
        editorEdit.putLong(this.zzny, j16);
        editorEdit.apply();
        this.value = j16;
    }
}

package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes11.dex */
public final class zzft {
    private boolean value;
    private final boolean zzako;
    private boolean zzakp;
    private final /* synthetic */ zzfr zzakq;
    private final String zzny;

    public zzft(zzfr zzfrVar, String str, boolean z16) {
        this.zzakq = zzfrVar;
        Preconditions.checkNotEmpty(str);
        this.zzny = str;
        this.zzako = true;
    }

    public final boolean get() {
        if (!this.zzakp) {
            this.zzakp = true;
            this.value = this.zzakq.zziy().getBoolean(this.zzny, this.zzako);
        }
        return this.value;
    }

    public final void set(boolean z16) {
        SharedPreferences.Editor editorEdit = this.zzakq.zziy().edit();
        editorEdit.putBoolean(this.zzny, z16);
        editorEdit.apply();
        this.value = z16;
    }
}

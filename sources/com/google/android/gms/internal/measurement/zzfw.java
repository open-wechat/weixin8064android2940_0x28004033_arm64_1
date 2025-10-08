package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes11.dex */
public final class zzfw {
    private String value;
    private boolean zzakp;
    private final /* synthetic */ zzfr zzakq;
    private final String zzakv;
    private final String zzny;

    public zzfw(zzfr zzfrVar, String str, String str2) {
        this.zzakq = zzfrVar;
        Preconditions.checkNotEmpty(str);
        this.zzny = str;
        this.zzakv = null;
    }

    public final void zzbs(String str) {
        if (zzka.zzs(str, this.value)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.zzakq.zziy().edit();
        editorEdit.putString(this.zzny, str);
        editorEdit.apply();
        this.value = str;
    }

    public final String zzjg() {
        if (!this.zzakp) {
            this.zzakp = true;
            this.value = this.zzakq.zziy().getString(this.zzny, null);
        }
        return this.value;
    }
}

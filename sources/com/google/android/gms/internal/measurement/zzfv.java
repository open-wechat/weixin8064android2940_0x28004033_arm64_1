package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.tencent.wcdb.core.Database;

/* loaded from: classes14.dex */
public final class zzfv {
    private final long zzabj;
    private final /* synthetic */ zzfr zzakq;
    private final String zzaks;
    private final String zzakt;
    private final String zzaku;

    /* JADX INFO: Access modifiers changed from: private */
    zzfv(zzfr zzfrVar, String str, long j16) {
        this.zzakq = zzfrVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkArgument(j16 > 0);
        this.zzaks = String.valueOf(str).concat(":start");
        this.zzakt = String.valueOf(str).concat(":count");
        this.zzaku = String.valueOf(str).concat(":value");
        this.zzabj = j16;
    }

    private final void zzfh() {
        this.zzakq.zzab();
        long jCurrentTimeMillis = this.zzakq.zzbt().currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.zzakq.zziy().edit();
        editorEdit.remove(this.zzakt);
        editorEdit.remove(this.zzaku);
        editorEdit.putLong(this.zzaks, jCurrentTimeMillis);
        editorEdit.apply();
    }

    private final long zzfj() {
        return this.zzakq.zziy().getLong(this.zzaks, 0L);
    }

    public final void zzc(String str, long j16) {
        this.zzakq.zzab();
        if (zzfj() == 0) {
            zzfh();
        }
        if (str == null) {
            str = "";
        }
        long j17 = this.zzakq.zziy().getLong(this.zzakt, 0L);
        if (j17 <= 0) {
            SharedPreferences.Editor editorEdit = this.zzakq.zziy().edit();
            editorEdit.putString(this.zzaku, str);
            editorEdit.putLong(this.zzakt, 1L);
            editorEdit.apply();
            return;
        }
        long j18 = j17 + 1;
        boolean z16 = (this.zzakq.zzgb().zzlc().nextLong() & Database.DictDefaultMatchValue) < Database.DictDefaultMatchValue / j18;
        SharedPreferences.Editor editorEdit2 = this.zzakq.zziy().edit();
        if (z16) {
            editorEdit2.putString(this.zzaku, str);
        }
        editorEdit2.putLong(this.zzakt, j18);
        editorEdit2.apply();
    }

    public final Pair<String, Long> zzfi() {
        long jAbs;
        this.zzakq.zzab();
        this.zzakq.zzab();
        long jZzfj = zzfj();
        if (jZzfj == 0) {
            zzfh();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jZzfj - this.zzakq.zzbt().currentTimeMillis());
        }
        long j16 = this.zzabj;
        if (jAbs < j16) {
            return null;
        }
        if (jAbs > (j16 << 1)) {
            zzfh();
            return null;
        }
        String string = this.zzakq.zziy().getString(this.zzaku, null);
        long j17 = this.zzakq.zziy().getLong(this.zzakt, 0L);
        zzfh();
        return (string == null || j17 <= 0) ? zzfr.zzajs : new Pair<>(string, Long.valueOf(j17));
    }

    public /* synthetic */ zzfv(zzfr zzfrVar, String str, long j16, zzfs zzfsVar) {
        this(zzfrVar, str, j16);
    }
}

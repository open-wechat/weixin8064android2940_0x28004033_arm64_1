package com.google.android.gms.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import t0.b;
import u3.e;
import u3.j;

/* loaded from: classes11.dex */
public final class zzak {
    private SharedPreferences zzcz;
    private final zzn zzda;
    private final Map<String, zzo> zzdb;
    private Context zzk;

    public zzak(Context context) {
        this(context, new zzn());
    }

    private static String zzd(String str, String str2, String str3) {
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 4 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb6.append(str);
        sb6.append("|T|");
        sb6.append(str2);
        sb6.append("|");
        sb6.append(str3);
        return sb6.toString();
    }

    public static String zzh(String str, String str2) {
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(str2).length());
        sb6.append(str);
        sb6.append("|S|");
        sb6.append(str2);
        return sb6.toString();
    }

    public final synchronized String get(String str) {
        return this.zzcz.getString(str, null);
    }

    public final boolean isEmpty() {
        return this.zzcz.getAll().isEmpty();
    }

    public final synchronized String zze(String str, String str2, String str3) {
        return this.zzcz.getString(zzd(str, str2, str3), null);
    }

    public final synchronized void zzf(String str, String str2, String str3) {
        String strZzd = zzd(str, str2, str3);
        SharedPreferences.Editor editorEdit = this.zzcz.edit();
        editorEdit.remove(strZzd);
        editorEdit.commit();
    }

    public final synchronized void zzi(String str) {
        SharedPreferences.Editor editorEdit = this.zzcz.edit();
        for (String str2 : this.zzcz.getAll().keySet()) {
            if (str2.startsWith(str)) {
                editorEdit.remove(str2);
            }
        }
        editorEdit.commit();
    }

    public final synchronized zzo zzj(String str) {
        zzo zzoVarZzf;
        zzo zzoVar = this.zzdb.get(str);
        if (zzoVar != null) {
            return zzoVar;
        }
        try {
            zzoVarZzf = this.zzda.zze(this.zzk, str);
        } catch (zzp unused) {
            InstanceIDListenerService.zzd(this.zzk, this);
            zzoVarZzf = this.zzda.zzf(this.zzk, str);
        }
        this.zzdb.put(str, zzoVarZzf);
        return zzoVarZzf;
    }

    public final void zzk(String str) {
        synchronized (this) {
            this.zzdb.remove(str);
        }
        zzn.zzg(this.zzk, str);
        zzi(String.valueOf(str).concat("|"));
    }

    public final synchronized void zzx() {
        this.zzdb.clear();
        zzn.zzi(this.zzk);
        this.zzcz.edit().clear().commit();
    }

    private zzak(Context context, zzn zznVar) {
        this.zzdb = new b();
        this.zzk = context;
        this.zzcz = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.zzda = zznVar;
        Context context2 = this.zzk;
        Object obj = j.f369215a;
        File file = new File(e.c(context2), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || isEmpty()) {
                return;
            }
            InstanceIDListenerService.zzd(this.zzk, this);
        } catch (IOException e16) {
            if (Log.isLoggable("InstanceID/Store", 3)) {
                String strValueOf = String.valueOf(e16.getMessage());
                if (strValueOf.length() != 0) {
                    "Error creating file in no backup dir: ".concat(strValueOf);
                }
            }
        }
    }

    public final synchronized void zzd(String str, String str2, String str3, String str4, String str5) {
        String strZzd = zzd(str, str2, str3);
        SharedPreferences.Editor editorEdit = this.zzcz.edit();
        editorEdit.putString(strZzd, str4);
        editorEdit.putString("appVersion", str5);
        editorEdit.putString("lastToken", Long.toString(System.currentTimeMillis() / 1000));
        editorEdit.commit();
    }
}

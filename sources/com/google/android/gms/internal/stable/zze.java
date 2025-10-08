package com.google.android.gms.internal.stable;

import android.content.ContentResolver;
import android.database.Cursor;
import android.database.SQLException;
import android.net.Uri;
import android.provider.BaseColumns;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class zze {

    public static class zza implements BaseColumns {
        private static HashMap<Uri, zzh> zzagq = new HashMap<>();

        private static zzh zza(ContentResolver contentResolver, Uri uri) {
            zzh zzhVar = zzagq.get(uri);
            if (zzhVar == null) {
                zzh zzhVar2 = new zzh();
                zzagq.put(uri, zzhVar2);
                contentResolver.registerContentObserver(uri, true, new zzf(null, zzhVar2));
                return zzhVar2;
            }
            if (!zzhVar.zzagu.getAndSet(false)) {
                return zzhVar;
            }
            synchronized (zzhVar) {
                zzhVar.zzags.clear();
                zzhVar.zzagt = new Object();
            }
            return zzhVar;
        }

        public static String zza(ContentResolver contentResolver, Uri uri, String str) throws Throwable {
            zzh zzhVarZza;
            String str2;
            synchronized (zza.class) {
                zzhVarZza = zza(contentResolver, uri);
            }
            synchronized (zzhVarZza) {
                Object obj = zzhVarZza.zzagt;
                if (zzhVarZza.zzags.containsKey(str)) {
                    return zzhVarZza.zzags.get(str);
                }
                Cursor cursor = null;
                try {
                    try {
                        Cursor cursorQuery = contentResolver.query(uri, new String[]{"value"}, "name=?", new String[]{str}, null);
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    String string = cursorQuery.getString(0);
                                    zza(zzhVarZza, obj, str, string);
                                    cursorQuery.close();
                                    return string;
                                }
                            } catch (SQLException unused) {
                                cursor = cursorQuery;
                                str2 = null;
                                Objects.toString(uri);
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return str2;
                            } catch (Throwable th6) {
                                th = th6;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        }
                        zza(zzhVarZza, obj, str, null);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (SQLException unused2) {
                    str2 = null;
                }
            }
        }

        private static void zza(zzh zzhVar, Object obj, String str, String str2) {
            synchronized (zzhVar) {
                if (obj == zzhVar.zzagt) {
                    zzhVar.zzags.put(str, str2);
                }
            }
        }
    }
}

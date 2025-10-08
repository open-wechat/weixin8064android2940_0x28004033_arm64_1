package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public final class zzwp {
    private static final ConcurrentHashMap<Uri, zzwp> zzbmt = new ConcurrentHashMap<>();
    private static final String[] zzbna = {"key", "value"};
    private final Uri uri;
    private final ContentResolver zzbmu;
    private volatile Map<String, String> zzbmx;
    private final Object zzbmw = new Object();
    private final Object zzbmy = new Object();
    private final List<zzwr> zzbmz = new ArrayList();
    private final ContentObserver zzbmv = new zzwq(this, null);

    private zzwp(ContentResolver contentResolver, Uri uri) {
        this.zzbmu = contentResolver;
        this.uri = uri;
    }

    public static zzwp zza(ContentResolver contentResolver, Uri uri) {
        ConcurrentHashMap<Uri, zzwp> concurrentHashMap = zzbmt;
        zzwp zzwpVar = concurrentHashMap.get(uri);
        if (zzwpVar != null) {
            return zzwpVar;
        }
        zzwp zzwpVar2 = new zzwp(contentResolver, uri);
        zzwp zzwpVarPutIfAbsent = concurrentHashMap.putIfAbsent(uri, zzwpVar2);
        if (zzwpVarPutIfAbsent != null) {
            return zzwpVarPutIfAbsent;
        }
        zzwpVar2.zzbmu.registerContentObserver(zzwpVar2.uri, false, zzwpVar2.zzbmv);
        return zzwpVar2;
    }

    private final Map<String, String> zzrv() {
        try {
            HashMap map = new HashMap();
            Cursor cursorQuery = this.zzbmu.query(this.uri, zzbna, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        map.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    } catch (Throwable th6) {
                        cursorQuery.close();
                        throw th6;
                    }
                }
                cursorQuery.close();
            }
            return map;
        } catch (SQLiteException | SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzrw() {
        synchronized (this.zzbmy) {
            Iterator<zzwr> it = this.zzbmz.iterator();
            while (it.hasNext()) {
                it.next().zzrx();
            }
        }
    }

    public final Map<String, String> zzrt() {
        Map<String, String> mapZzrv = zzws.zzd("gms:phenotype:phenotype_flag:debug_disable_caching", false) ? zzrv() : this.zzbmx;
        if (mapZzrv == null) {
            synchronized (this.zzbmw) {
                mapZzrv = this.zzbmx;
                if (mapZzrv == null) {
                    mapZzrv = zzrv();
                    this.zzbmx = mapZzrv;
                }
            }
        }
        return mapZzrv != null ? mapZzrv : Collections.emptyMap();
    }

    public final void zzru() {
        synchronized (this.zzbmw) {
            this.zzbmx = null;
        }
    }
}

package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class zzwn {
    private static HashMap<String, String> zzbml;
    private static Object zzbmq;
    private static boolean zzbmr;
    private static final Uri CONTENT_URI = Uri.parse("content://com.google.android.gsf.gservices");
    private static final Uri zzbmh = Uri.parse("content://com.google.android.gsf.gservices/prefix");
    public static final Pattern zzbmi = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
    public static final Pattern zzbmj = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    private static final AtomicBoolean zzbmk = new AtomicBoolean();
    private static final HashMap<String, Boolean> zzbmm = new HashMap<>();
    private static final HashMap<String, Integer> zzbmn = new HashMap<>();
    private static final HashMap<String, Long> zzbmo = new HashMap<>();
    private static final HashMap<String, Float> zzbmp = new HashMap<>();
    private static String[] zzbms = new String[0];

    private static <T> T zza(HashMap<String, T> map, String str, T t16) {
        synchronized (zzwn.class) {
            if (!map.containsKey(str)) {
                return null;
            }
            T t17 = map.get(str);
            if (t17 != null) {
                t16 = t17;
            }
            return t16;
        }
    }

    private static Object zzb(ContentResolver contentResolver) {
        Object obj;
        synchronized (zzwn.class) {
            zza(contentResolver);
            obj = zzbmq;
        }
        return obj;
    }

    public static String zza(ContentResolver contentResolver, String str, String str2) {
        synchronized (zzwn.class) {
            zza(contentResolver);
            Object obj = zzbmq;
            if (zzbml.containsKey(str)) {
                String str3 = zzbml.get(str);
                return str3 != null ? str3 : null;
            }
            for (String str4 : zzbms) {
                if (str.startsWith(str4)) {
                    if (!zzbmr || zzbml.isEmpty()) {
                        zzbml.putAll(zza(contentResolver, zzbms));
                        zzbmr = true;
                        if (zzbml.containsKey(str)) {
                            String str5 = zzbml.get(str);
                            return str5 != null ? str5 : null;
                        }
                    }
                    return null;
                }
            }
            Cursor cursorQuery = contentResolver.query(CONTENT_URI, null, null, new String[]{str}, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(1);
                        if (string != null && string.equals(null)) {
                            string = null;
                        }
                        zza(obj, str, string);
                        String str6 = string != null ? string : null;
                        cursorQuery.close();
                        return str6;
                    }
                } finally {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            }
            zza(obj, str, (String) null);
            return null;
        }
    }

    private static Map<String, String> zza(ContentResolver contentResolver, String... strArr) {
        Cursor cursorQuery = contentResolver.query(zzbmh, null, null, strArr, null);
        TreeMap treeMap = new TreeMap();
        if (cursorQuery == null) {
            return treeMap;
        }
        while (cursorQuery.moveToNext()) {
            try {
                treeMap.put(cursorQuery.getString(0), cursorQuery.getString(1));
            } finally {
                cursorQuery.close();
            }
        }
        return treeMap;
    }

    private static void zza(ContentResolver contentResolver) {
        if (zzbml == null) {
            zzbmk.set(false);
            zzbml = new HashMap<>();
            zzbmq = new Object();
            zzbmr = false;
            contentResolver.registerContentObserver(CONTENT_URI, true, new zzwo(null));
            return;
        }
        if (zzbmk.getAndSet(false)) {
            zzbml.clear();
            zzbmm.clear();
            zzbmn.clear();
            zzbmo.clear();
            zzbmp.clear();
            zzbmq = new Object();
            zzbmr = false;
        }
    }

    private static void zza(Object obj, String str, String str2) {
        synchronized (zzwn.class) {
            if (obj == zzbmq) {
                zzbml.put(str, str2);
            }
        }
    }

    public static boolean zza(ContentResolver contentResolver, String str, boolean z16) {
        Object objZzb = zzb(contentResolver);
        HashMap<String, Boolean> map = zzbmm;
        Boolean bool = (Boolean) zza(map, str, Boolean.valueOf(z16));
        if (bool != null) {
            return bool.booleanValue();
        }
        String strZza = zza(contentResolver, str, (String) null);
        if (strZza != null && !strZza.equals("")) {
            if (zzbmi.matcher(strZza).matches()) {
                bool = Boolean.TRUE;
                z16 = true;
            } else if (zzbmj.matcher(strZza).matches()) {
                bool = Boolean.FALSE;
                z16 = false;
            }
        }
        synchronized (zzwn.class) {
            if (objZzb == zzbmq) {
                map.put(str, bool);
                zzbml.remove(str);
            }
        }
        return z16;
    }
}

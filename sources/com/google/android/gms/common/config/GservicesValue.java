package com.google.android.gms.common.config;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Process;
import android.os.StrictMode;
import android.os.UserManager;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.internal.stable.zzi;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class GservicesValue<T> {
    private static final Object sLock = new Object();
    private static zza zzmu = null;
    private static int zzmv = 0;
    private static Context zzmw = null;
    private static String zzmx = "com.google.android.providers.gsf.permission.READ_GSERVICES";
    private static HashSet<String> zzmy;
    protected final T mDefaultValue;
    protected final String mKey;
    private T zzmz = null;

    public interface zza {
        Long getLong(String str, Long l16);

        String getString(String str, String str2);

        Boolean zza(String str, Boolean bool);

        Double zza(String str, Double d16);

        Float zza(String str, Float f16);

        Integer zza(String str, Integer num);

        String zzb(String str, String str2);
    }

    public static class zzb implements zza {
        private static final Collection<GservicesValue<?>> zzna = new HashSet();

        private zzb() {
        }

        public /* synthetic */ zzb(com.google.android.gms.common.config.zza zzaVar) {
            this();
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Long getLong(String str, Long l16) {
            return l16;
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final String getString(String str, String str2) {
            return str2;
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Boolean zza(String str, Boolean bool) {
            return bool;
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final String zzb(String str, String str2) {
            return str2;
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Double zza(String str, Double d16) {
            return d16;
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Float zza(String str, Float f16) {
            return f16;
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Integer zza(String str, Integer num) {
            return num;
        }
    }

    @Deprecated
    public static class zzc implements zza {
        private final Map<String, ?> values;

        public zzc(Map<String, ?> map) {
            this.values = map;
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Long getLong(String str, Long l16) {
            return (Long) zza(str, (String) l16);
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final String getString(String str, String str2) {
            return (String) zza(str, str2);
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Boolean zza(String str, Boolean bool) {
            return (Boolean) zza(str, (String) bool);
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final String zzb(String str, String str2) {
            return (String) zza(str, str2);
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Double zza(String str, Double d16) {
            return (Double) zza(str, (String) d16);
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Float zza(String str, Float f16) {
            return (Float) zza(str, (String) f16);
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Integer zza(String str, Integer num) {
            return (Integer) zza(str, (String) num);
        }

        private final <T> T zza(String str, T t16) {
            return this.values.containsKey(str) ? (T) this.values.get(str) : t16;
        }
    }

    public static class zzd implements zza {
        private final ContentResolver mContentResolver;

        public zzd(ContentResolver contentResolver) {
            this.mContentResolver = contentResolver;
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Long getLong(String str, Long l16) {
            return Long.valueOf(zzi.getLong(this.mContentResolver, str, l16.longValue()));
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final String getString(String str, String str2) {
            return zzi.zza(this.mContentResolver, str, str2);
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Boolean zza(String str, Boolean bool) {
            return Boolean.valueOf(zzi.zza(this.mContentResolver, str, bool.booleanValue()));
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final String zzb(String str, String str2) {
            return com.google.android.gms.internal.stable.zzg.zza(this.mContentResolver, str, str2);
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Double zza(String str, Double d16) {
            String strZza = zzi.zza(this.mContentResolver, str, (String) null);
            if (strZza != null) {
                try {
                    return Double.valueOf(Double.parseDouble(strZza));
                } catch (NumberFormatException unused) {
                }
            }
            return d16;
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Float zza(String str, Float f16) {
            String strZza = zzi.zza(this.mContentResolver, str, (String) null);
            if (strZza != null) {
                try {
                    return Float.valueOf(Float.parseFloat(strZza));
                } catch (NumberFormatException unused) {
                }
            }
            return f16;
        }

        @Override // com.google.android.gms.common.config.GservicesValue.zza
        public final Integer zza(String str, Integer num) {
            return Integer.valueOf(zzi.getInt(this.mContentResolver, str, num.intValue()));
        }
    }

    public GservicesValue(String str, T t16) {
        this.mKey = str;
        this.mDefaultValue = t16;
    }

    @Deprecated
    public static void forceInit(Context context) {
        forceInit(context, new HashSet());
    }

    public static SharedPreferences getDirectBootCache(Context context) {
        return context.getApplicationContext().createDeviceProtectedStorageContext().getSharedPreferences("gservices-direboot-cache", 0);
    }

    public static int getSharedUserId() {
        return zzmv;
    }

    @Deprecated
    public static void init(Context context) {
        init(context, zzd(context) ? new HashSet() : null);
    }

    @Deprecated
    public static void initForTests() {
        zza(null, new zzb(null), new HashSet());
    }

    public static boolean isInitialized() {
        boolean z16;
        synchronized (sLock) {
            z16 = zzmu != null;
        }
        return z16;
    }

    public static GservicesValue<String> partnerSetting(String str, String str2) {
        return new zzg(str, str2);
    }

    public static void resetAllOverrides() {
        synchronized (sLock) {
            if (zzcg()) {
                Iterator it = zzb.zzna.iterator();
                while (it.hasNext()) {
                    ((GservicesValue) it.next()).resetOverride();
                }
                zzb.zzna.clear();
            }
        }
    }

    public static GservicesValue<Double> value(String str, Double d16) {
        return new com.google.android.gms.common.config.zzd(str, d16);
    }

    private static void zza(Context context, zza zzaVar, HashSet<String> hashSet) {
        synchronized (sLock) {
            zzmu = zzaVar;
            zzmy = null;
            zzmw = null;
            if (context != null && zzd(context)) {
                zzmy = hashSet;
                zzmw = context.getApplicationContext().createDeviceProtectedStorageContext();
            }
        }
    }

    private static boolean zzcg() {
        boolean z16;
        synchronized (sLock) {
            zza zzaVar = zzmu;
            z16 = (zzaVar instanceof zzb) || (zzaVar instanceof zzc);
        }
        return z16;
    }

    private static boolean zzd(Context context) {
        if (!PlatformVersion.isAtLeastN()) {
            return false;
        }
        UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
        return (userManager.isUserUnlocked() || userManager.isUserRunning(Process.myUserHandle())) ? false : true;
    }

    public final T get() {
        boolean z16;
        HashSet<String> hashSet;
        Context context;
        T t16 = this.zzmz;
        if (t16 != null) {
            return t16;
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        Object obj = sLock;
        synchronized (obj) {
            Context context2 = zzmw;
            z16 = context2 != null && zzd(context2);
            hashSet = zzmy;
            context = zzmw;
        }
        if (z16) {
            if (Log.isLoggable("GservicesValue", 3)) {
                String strValueOf = String.valueOf(this.mKey);
                if (strValueOf.length() != 0) {
                    "Gservice value accessed during directboot: ".concat(strValueOf);
                }
            }
            if (hashSet == null || hashSet.contains(this.mKey)) {
                return retrieveFromDirectBootCache(context, this.mKey, this.mDefaultValue);
            }
            String strValueOf2 = String.valueOf(this.mKey);
            if (strValueOf2.length() != 0) {
                "Gservices key not whitelisted for directboot access: ".concat(strValueOf2);
            }
            return this.mDefaultValue;
        }
        synchronized (obj) {
            zzmy = null;
            zzmw = null;
        }
        try {
            try {
                T tRetrieve = retrieve(this.mKey);
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                return tRetrieve;
            } catch (SecurityException unused) {
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    T tRetrieve2 = retrieve(this.mKey);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    return tRetrieve2;
                } finally {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                }
            }
        } catch (Throwable th6) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th6;
        }
    }

    @Deprecated
    public final T getBinderSafe() {
        return get();
    }

    public String getKey() {
        return this.mKey;
    }

    public void override(T t16) {
        boolean z16 = zzmu instanceof zzb;
        this.zzmz = t16;
        synchronized (sLock) {
            if (zzcg()) {
                zzb.zzna.add(this);
            }
        }
    }

    public void resetOverride() {
        this.zzmz = null;
    }

    public abstract T retrieve(String str);

    public T retrieveFromDirectBootCache(Context context, String str, T t16) {
        throw new UnsupportedOperationException("The Gservices classes used does not support direct-boot");
    }

    public static void forceInit(Context context, HashSet<String> hashSet) {
        zza(context, new zzd(context.getContentResolver()), hashSet);
    }

    public static void init(Context context, HashSet<String> hashSet) {
        synchronized (sLock) {
            if (zzmu == null) {
                zza(context, new zzd(context.getContentResolver()), hashSet);
            }
            if (zzmv == 0) {
                try {
                    zzmv = context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).uid;
                } catch (PackageManager.NameNotFoundException e16) {
                    e16.toString();
                }
            }
        }
    }

    public static void initForTests(Context context, HashSet<String> hashSet) {
        zza(context, new zzb(null), hashSet);
    }

    public static GservicesValue<Float> value(String str, Float f16) {
        return new zze(str, f16);
    }

    @Deprecated
    public static void initForTests(String str, Object obj) {
        HashMap map = new HashMap(1);
        map.put(str, obj);
        initForTests(map);
    }

    public static GservicesValue<Integer> value(String str, Integer num) {
        return new com.google.android.gms.common.config.zzc(str, num);
    }

    @Deprecated
    public static void initForTests(Map<String, ?> map) {
        synchronized (sLock) {
            zzmu = new zzc(map);
        }
    }

    public static GservicesValue<Long> value(String str, Long l16) {
        return new com.google.android.gms.common.config.zzb(str, l16);
    }

    public static GservicesValue<String> value(String str, String str2) {
        return new zzf(str, str2);
    }

    public static GservicesValue<Boolean> value(String str, boolean z16) {
        return new com.google.android.gms.common.config.zza(str, Boolean.valueOf(z16));
    }
}

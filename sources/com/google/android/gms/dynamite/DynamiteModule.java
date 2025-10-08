package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.IDynamiteLoader;
import com.google.android.gms.dynamite.IDynamiteLoaderV2;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public final class DynamiteModule {
    private static Boolean zzabr;
    private static IDynamiteLoader zzabs;
    private static IDynamiteLoaderV2 zzabt;
    private static String zzabu;
    private final Context zzabx;
    private static final ThreadLocal<zza> zzabv = new ThreadLocal<>();
    private static final VersionPolicy.IVersions zzabw = new com.google.android.gms.dynamite.zza();
    public static final VersionPolicy PREFER_REMOTE = new com.google.android.gms.dynamite.zzb();
    public static final VersionPolicy PREFER_LOCAL = new zzc();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new zzd();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zze();
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new zzf();
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION_NO_FORCE_STAGING = new zzg();

    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    public static class LoadingException extends Exception {
        private LoadingException(String str) {
            super(str);
        }

        public /* synthetic */ LoadingException(String str, com.google.android.gms.dynamite.zza zzaVar) {
            this(str);
        }

        private LoadingException(String str, Throwable th6) {
            super(str, th6);
        }

        public /* synthetic */ LoadingException(String str, Throwable th6, com.google.android.gms.dynamite.zza zzaVar) {
            this(str, th6);
        }
    }

    public interface VersionPolicy {

        public interface IVersions {
            int getLocalVersion(Context context, String str);

            int getRemoteVersion(Context context, String str, boolean z16);
        }

        public static class SelectionResult {
            public int localVersion = 0;
            public int remoteVersion = 0;
            public int selection = 0;
        }

        SelectionResult selectModule(Context context, String str, IVersions iVersions);
    }

    public static class zza {
        public Cursor zzaby;

        private zza() {
        }

        public /* synthetic */ zza(com.google.android.gms.dynamite.zza zzaVar) {
            this();
        }
    }

    public static class zzb implements VersionPolicy.IVersions {
        private final int zzabz;
        private final int zzaca = 0;

        public zzb(int i16, int i17) {
            this.zzabz = i16;
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy.IVersions
        public final int getLocalVersion(Context context, String str) {
            return this.zzabz;
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy.IVersions
        public final int getRemoteVersion(Context context, String str, boolean z16) {
            return 0;
        }
    }

    private DynamiteModule(Context context) {
        this.zzabx = (Context) Preconditions.checkNotNull(context);
    }

    public static int getLocalVersion(Context context, String str) throws NoSuchFieldException, ClassNotFoundException {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 61);
            sb6.append("com.google.android.gms.dynamite.descriptors.");
            sb6.append(str);
            sb6.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb6.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (declaredField.get(null).equals(str)) {
                return declaredField2.getInt(null);
            }
            new StringBuilder(String.valueOf(declaredField.get(null)).length() + 51 + String.valueOf(str).length());
            return 0;
        } catch (ClassNotFoundException unused) {
            new StringBuilder(String.valueOf(str).length() + 45);
            return 0;
        } catch (Exception e16) {
            String strValueOf = String.valueOf(e16.getMessage());
            if (strValueOf.length() != 0) {
                "Failed to load module descriptor class: ".concat(strValueOf);
            }
            return 0;
        }
    }

    public static Uri getQueryUri(String str, boolean z16) {
        String str2 = z16 ? ProviderConstants.API_PATH_FORCE_STAGING : ProviderConstants.API_PATH;
        StringBuilder sb6 = new StringBuilder(str2.length() + 42 + String.valueOf(str).length());
        sb6.append("content://com.google.android.gms.chimera/");
        sb6.append(str2);
        sb6.append("/");
        sb6.append(str);
        return Uri.parse(sb6.toString());
    }

    public static int getRemoteVersion(Context context, String str) {
        return getRemoteVersion(context, str, false);
    }

    public static synchronized Boolean getUseV2ForTesting() {
        return zzabr;
    }

    public static DynamiteModule load(Context context, VersionPolicy versionPolicy, String str) {
        ThreadLocal<zza> threadLocal = zzabv;
        zza zzaVar = threadLocal.get();
        zza zzaVar2 = new zza(null);
        threadLocal.set(zzaVar2);
        try {
            VersionPolicy.SelectionResult selectionResultSelectModule = versionPolicy.selectModule(context, str, zzabw);
            int i16 = selectionResultSelectModule.localVersion;
            new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str).length());
            int i17 = selectionResultSelectModule.selection;
            if (i17 == 0 || ((i17 == -1 && selectionResultSelectModule.localVersion == 0) || (i17 == 1 && selectionResultSelectModule.remoteVersion == 0))) {
                int i18 = selectionResultSelectModule.localVersion;
                int i19 = selectionResultSelectModule.remoteVersion;
                StringBuilder sb6 = new StringBuilder(91);
                sb6.append("No acceptable module found. Local version is ");
                sb6.append(i18);
                sb6.append(" and remote version is ");
                sb6.append(i19);
                sb6.append(".");
                throw new LoadingException(sb6.toString(), (com.google.android.gms.dynamite.zza) null);
            }
            if (i17 == -1) {
                DynamiteModule dynamiteModuleZzd = zzd(context, str);
                Cursor cursor = zzaVar2.zzaby;
                if (cursor != null) {
                    cursor.close();
                }
                threadLocal.set(zzaVar);
                return dynamiteModuleZzd;
            }
            if (i17 != 1) {
                int i26 = selectionResultSelectModule.selection;
                StringBuilder sb7 = new StringBuilder(47);
                sb7.append("VersionPolicy returned invalid code:");
                sb7.append(i26);
                throw new LoadingException(sb7.toString(), (com.google.android.gms.dynamite.zza) null);
            }
            try {
                DynamiteModule dynamiteModuleZza = zza(context, str, selectionResultSelectModule.remoteVersion);
                Cursor cursor2 = zzaVar2.zzaby;
                if (cursor2 != null) {
                    cursor2.close();
                }
                threadLocal.set(zzaVar);
                return dynamiteModuleZza;
            } catch (LoadingException e16) {
                String strValueOf = String.valueOf(e16.getMessage());
                if (strValueOf.length() != 0) {
                    "Failed to load remote module: ".concat(strValueOf);
                }
                int i27 = selectionResultSelectModule.localVersion;
                if (i27 == 0 || versionPolicy.selectModule(context, str, new zzb(i27, 0)).selection != -1) {
                    throw new LoadingException("Remote load failed. No local fallback found.", e16, null);
                }
                DynamiteModule dynamiteModuleZzd2 = zzd(context, str);
                Cursor cursor3 = zzaVar2.zzaby;
                if (cursor3 != null) {
                    cursor3.close();
                }
                zzabv.set(zzaVar);
                return dynamiteModuleZzd2;
            }
        } catch (Throwable th6) {
            Cursor cursor4 = zzaVar2.zzaby;
            if (cursor4 != null) {
                cursor4.close();
            }
            zzabv.set(zzaVar);
            throw th6;
        }
    }

    public static Cursor queryForDynamiteModule(Context context, String str, boolean z16) {
        return context.getContentResolver().query(getQueryUri(str, z16), null, null, null, null);
    }

    public static synchronized void resetInternalStateForTesting() {
        zzabs = null;
        zzabt = null;
        zzabu = null;
        zzabr = null;
        synchronized (DynamiteLoaderClassLoader.class) {
            DynamiteLoaderClassLoader.sClassLoader = null;
        }
    }

    public static synchronized void setUseV2ForTesting(Boolean bool) {
        zzabr = bool;
    }

    private static int zza(Context context, String str, boolean z16) {
        IDynamiteLoader iDynamiteLoaderZzg = zzg(context);
        if (iDynamiteLoaderZzg == null) {
            return 0;
        }
        try {
            return iDynamiteLoaderZzg.getModuleVersion2(ObjectWrapper.wrap(context), str, z16);
        } catch (RemoteException e16) {
            String strValueOf = String.valueOf(e16.getMessage());
            if (strValueOf.length() != 0) {
                "Failed to retrieve remote module version: ".concat(strValueOf);
            }
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0059  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int zzb(android.content.Context r2, java.lang.String r3, boolean r4) throws java.lang.Throwable {
        /*
            r0 = 0
            android.database.Cursor r2 = queryForDynamiteModule(r2, r3, r4)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            if (r2 == 0) goto L3c
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
            if (r3 == 0) goto L3c
            r3 = 0
            int r3 = r2.getInt(r3)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
            if (r3 <= 0) goto L33
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r4 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r4)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
            r1 = 2
            java.lang.String r1 = r2.getString(r1)     // Catch: java.lang.Throwable -> L30
            com.google.android.gms.dynamite.DynamiteModule.zzabu = r1     // Catch: java.lang.Throwable -> L30
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L30
            java.lang.ThreadLocal<com.google.android.gms.dynamite.DynamiteModule$zza> r4 = com.google.android.gms.dynamite.DynamiteModule.zzabv     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
            java.lang.Object r4 = r4.get()     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
            com.google.android.gms.dynamite.DynamiteModule$zza r4 = (com.google.android.gms.dynamite.DynamiteModule.zza) r4     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
            if (r4 == 0) goto L33
            android.database.Cursor r1 = r4.zzaby     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
            if (r1 != 0) goto L33
            r4.zzaby = r2     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
            goto L34
        L30:
            r3 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L30
            throw r3     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
        L33:
            r0 = r2
        L34:
            if (r0 == 0) goto L39
            r0.close()
        L39:
            return r3
        L3a:
            r3 = move-exception
            goto L48
        L3c:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r3 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
            java.lang.String r4 = "Failed to connect to dynamite module ContentResolver."
            r3.<init>(r4, r0)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
            throw r3     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
        L44:
            r3 = move-exception
            goto L57
        L46:
            r3 = move-exception
            r2 = r0
        L48:
            boolean r4 = r3 instanceof com.google.android.gms.dynamite.DynamiteModule.LoadingException     // Catch: java.lang.Throwable -> L55
            if (r4 == 0) goto L4d
            throw r3     // Catch: java.lang.Throwable -> L55
        L4d:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r4 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch: java.lang.Throwable -> L55
            java.lang.String r1 = "V2 version check failed"
            r4.<init>(r1, r3, r0)     // Catch: java.lang.Throwable -> L55
            throw r4     // Catch: java.lang.Throwable -> L55
        L55:
            r3 = move-exception
            r0 = r2
        L57:
            if (r0 == 0) goto L5c
            r0.close()
        L5c:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zzb(android.content.Context, java.lang.String, boolean):int");
    }

    private static DynamiteModule zzc(Context context, String str, int i16) throws LoadingException {
        IDynamiteLoaderV2 iDynamiteLoaderV2;
        new StringBuilder(String.valueOf(str).length() + 51);
        synchronized (DynamiteModule.class) {
            iDynamiteLoaderV2 = zzabt;
        }
        if (iDynamiteLoaderV2 == null) {
            throw new LoadingException("DynamiteLoaderV2 was not cached.", (com.google.android.gms.dynamite.zza) null);
        }
        zza zzaVar = zzabv.get();
        if (zzaVar == null || zzaVar.zzaby == null) {
            throw new LoadingException("No result cursor", (com.google.android.gms.dynamite.zza) null);
        }
        Context contextZza = zza(context.getApplicationContext(), str, i16, zzaVar.zzaby, iDynamiteLoaderV2);
        if (contextZza != null) {
            return new DynamiteModule(contextZza);
        }
        throw new LoadingException("Failed to get module context", (com.google.android.gms.dynamite.zza) null);
    }

    private static DynamiteModule zzd(Context context, String str) {
        String strValueOf = String.valueOf(str);
        if (strValueOf.length() != 0) {
            "Selected local version of ".concat(strValueOf);
        }
        return new DynamiteModule(context.getApplicationContext());
    }

    private static IDynamiteLoader zzg(Context context) {
        synchronized (DynamiteModule.class) {
            IDynamiteLoader iDynamiteLoader = zzabs;
            if (iDynamiteLoader != null) {
                return iDynamiteLoader;
            }
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context) != 0) {
                return null;
            }
            try {
                IDynamiteLoader iDynamiteLoaderAsInterface = IDynamiteLoader.Stub.asInterface((IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance());
                if (iDynamiteLoaderAsInterface != null) {
                    zzabs = iDynamiteLoaderAsInterface;
                    return iDynamiteLoaderAsInterface;
                }
            } catch (Exception e16) {
                String strValueOf = String.valueOf(e16.getMessage());
                if (strValueOf.length() != 0) {
                    "Failed to load IDynamiteLoader from GmsCore: ".concat(strValueOf);
                }
            }
            return null;
        }
    }

    public final Context getModuleContext() {
        return this.zzabx;
    }

    public final IBinder instantiate(String str) throws LoadingException {
        try {
            return (IBinder) this.zzabx.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e16) {
            String strValueOf = String.valueOf(str);
            throw new LoadingException(strValueOf.length() != 0 ? "Failed to instantiate module class: ".concat(strValueOf) : new String("Failed to instantiate module class: "), e16, null);
        }
    }

    public static int getRemoteVersion(Context context, String str, boolean z16) {
        Class<?> clsLoadClass;
        Field declaredField;
        Boolean bool;
        synchronized (DynamiteModule.class) {
            Boolean bool2 = zzabr;
            if (bool2 == null) {
                try {
                    clsLoadClass = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName());
                    declaredField = clsLoadClass.getDeclaredField("sClassLoader");
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e16) {
                    new StringBuilder(String.valueOf(e16).length() + 30);
                    bool2 = Boolean.FALSE;
                }
                synchronized (clsLoadClass) {
                    ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                    if (classLoader != null) {
                        if (classLoader != ClassLoader.getSystemClassLoader()) {
                            try {
                                zza(classLoader);
                            } catch (LoadingException unused) {
                            }
                            bool = Boolean.TRUE;
                        }
                        bool2 = bool;
                        zzabr = bool2;
                    } else if ("com.google.android.gms".equals(context.getApplicationContext().getPackageName())) {
                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                    } else {
                        try {
                            int iZzb = zzb(context, str, z16);
                            String str2 = zzabu;
                            if (str2 != null && !str2.isEmpty()) {
                                zzh zzhVar = new zzh(zzabu, ClassLoader.getSystemClassLoader());
                                zza(zzhVar);
                                declaredField.set(null, zzhVar);
                                zzabr = Boolean.TRUE;
                                return iZzb;
                            }
                            return iZzb;
                        } catch (LoadingException unused2) {
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                        }
                    }
                    bool = Boolean.FALSE;
                    bool2 = bool;
                    zzabr = bool2;
                }
            }
            if (!bool2.booleanValue()) {
                return zza(context, str, z16);
            }
            try {
                return zzb(context, str, z16);
            } catch (LoadingException e17) {
                String strValueOf = String.valueOf(e17.getMessage());
                if (strValueOf.length() == 0) {
                    return 0;
                }
                "Failed to retrieve remote module version: ".concat(strValueOf);
                return 0;
            }
        }
    }

    private static Context zza(Context context, String str, int i16, Cursor cursor, IDynamiteLoaderV2 iDynamiteLoaderV2) {
        try {
            return (Context) ObjectWrapper.unwrap(iDynamiteLoaderV2.loadModule2(ObjectWrapper.wrap(context), str, i16, ObjectWrapper.wrap(cursor)));
        } catch (Exception e16) {
            String strValueOf = String.valueOf(e16.toString());
            if (strValueOf.length() == 0) {
                return null;
            }
            "Failed to load DynamiteLoader: ".concat(strValueOf);
            return null;
        }
    }

    private static DynamiteModule zzb(Context context, String str, int i16) throws LoadingException {
        new StringBuilder(String.valueOf(str).length() + 51);
        IDynamiteLoader iDynamiteLoaderZzg = zzg(context);
        if (iDynamiteLoaderZzg == null) {
            throw new LoadingException("Failed to create IDynamiteLoader.", (com.google.android.gms.dynamite.zza) null);
        }
        try {
            IObjectWrapper iObjectWrapperCreateModuleContext = iDynamiteLoaderZzg.createModuleContext(ObjectWrapper.wrap(context), str, i16);
            if (ObjectWrapper.unwrap(iObjectWrapperCreateModuleContext) != null) {
                return new DynamiteModule((Context) ObjectWrapper.unwrap(iObjectWrapperCreateModuleContext));
            }
            throw new LoadingException("Failed to load remote module.", (com.google.android.gms.dynamite.zza) null);
        } catch (RemoteException e16) {
            throw new LoadingException("Failed to load remote module.", e16, null);
        }
    }

    private static DynamiteModule zza(Context context, String str, int i16) throws LoadingException {
        Boolean bool;
        synchronized (DynamiteModule.class) {
            bool = zzabr;
        }
        if (bool != null) {
            return bool.booleanValue() ? zzc(context, str, i16) : zzb(context, str, i16);
        }
        throw new LoadingException("Failed to determine which loading route to use.", (com.google.android.gms.dynamite.zza) null);
    }

    private static void zza(ClassLoader classLoader) throws LoadingException {
        try {
            zzabt = IDynamiteLoaderV2.Stub.asInterface((IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]));
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e16) {
            throw new LoadingException("Failed to instantiate dynamite loader", e16, null);
        }
    }
}

package bg5;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.RemoteException;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.tencent.cso.CsoLoader;
import com.tencent.mm.app.j4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.xweb.pinus.sdk.JNIUtils;
import com.tencent.xweb.pinus.sdk.library_loader.Linker;
import com.tencent.xweb.t1;
import com.tencent.xweb.u1;
import dalvik.system.InMemoryDexClassLoader;
import gg5.t3;
import gg5.w3;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a */
    public final String f15730a;

    /* renamed from: b */
    public final String f15731b;

    /* renamed from: c */
    public final String f15732c;

    /* renamed from: d */
    public final boolean f15733d;

    /* renamed from: e */
    public Object f15734e;

    /* renamed from: f */
    public final ClassLoader f15735f;

    /* renamed from: g */
    public Class f15736g;

    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0236: MOVE (r2 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:153:0x0236 */
    public a(Intent intent, Service service, Context context) {
        String str;
        String str2;
        String str3;
        long j16;
        long j17;
        long j18;
        long j19;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        String simpleName = service.getClass().getSimpleName();
        this.f15731b = simpleName;
        Bundle extras = intent.getExtras();
        String string = extras.getString("org.chromium.base.process_launcher.extra.apk_version", "");
        this.f15730a = string;
        String string2 = extras.getString("org.chromium.base.process_launcher.extra.process_name", context.getPackageName());
        this.f15732c = string2;
        IBinder binder = extras.getBinder("preConnection");
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            boolean zF = f();
            this.f15733d = zF;
            w3.f("ChildProcessServiceWrapper", "create, isIsolatedProcess:" + zF + ", browserProcess:" + string2 + ", serviceName:" + simpleName);
            try {
                if (zF) {
                    XWalkEnvironment.s(context, true);
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    binder.transact(2, parcelObtain, parcelObtain2, 0);
                    if (parcelObtain2.readInt() == 1) {
                        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) parcelObtain2.readParcelable(a.class.getClassLoader());
                        ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) parcelObtain2.readParcelable(a.class.getClassLoader());
                        m0 m0Var = n0.f15792a;
                        if (m0Var != null) {
                            ((os4.q) m0Var).getClass();
                            j4.b(a3.f181960a, parcelFileDescriptor, parcelFileDescriptor2);
                        } else {
                            w3.g("ChildProcessServiceWrapper", "create, crash dump callback is null");
                        }
                    }
                    long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis4;
                    long jCurrentTimeMillis6 = System.currentTimeMillis();
                    binder.transact(0, parcelObtain, parcelObtain2, 0);
                    ParcelFileDescriptor parcelFileDescriptor3 = (ParcelFileDescriptor) parcelObtain2.readParcelable(a.class.getClassLoader());
                    Os.lseek(parcelFileDescriptor3.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                    ByteBuffer[] byteBufferArrI = i(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor3));
                    if (XWalkEnvironment.o() && XWalkEnvironment.f(2021)) {
                        parcelFileDescriptor3.close();
                    }
                    StringBuilder sb6 = new StringBuilder("create, Build.VERSION.SDK_INT:");
                    int i16 = Build.VERSION.SDK_INT;
                    sb6.append(i16);
                    w3.g("ChildProcessServiceWrapper", sb6.toString());
                    if (i16 >= 27) {
                        this.f15735f = new InMemoryDexClassLoader(byteBufferArrI, ClassLoader.getSystemClassLoader());
                    } else if (i16 == 26) {
                        this.f15735f = ClassLoader.getSystemClassLoader();
                        for (ByteBuffer byteBuffer : byteBufferArrI) {
                            this.f15735f = new InMemoryDexClassLoader(byteBuffer, this.f15735f);
                        }
                    }
                    if (this.f15735f == null) {
                        w3.c("ChildProcessServiceWrapper", "create, class loader is null");
                        throw new IllegalStateException("InvalidClassLoader");
                    }
                    w3.f("ChildProcessServiceWrapper", "create, dexClassLoader:" + this.f15735f);
                    long jCurrentTimeMillis7 = System.currentTimeMillis() - jCurrentTimeMillis6;
                    w3.f("ChildProcessServiceWrapper", "create, class loader costTime:" + jCurrentTimeMillis7);
                    long jCurrentTimeMillis8 = System.currentTimeMillis();
                    a(service, context);
                    long jCurrentTimeMillis9 = System.currentTimeMillis() - jCurrentTimeMillis8;
                    w3.f("ChildProcessServiceWrapper", "create, child process service costTime:" + jCurrentTimeMillis9);
                    long jCurrentTimeMillis10 = System.currentTimeMillis();
                    g(context, binder, parcelObtain, parcelObtain2);
                    long jCurrentTimeMillis11 = System.currentTimeMillis() - jCurrentTimeMillis10;
                    w3.f("ChildProcessServiceWrapper", "create, load native library costTime:" + jCurrentTimeMillis11);
                    if (k()) {
                        jCurrentTimeMillis2 = 0;
                    } else {
                        long jCurrentTimeMillis12 = System.currentTimeMillis();
                        j(binder, parcelObtain, parcelObtain2);
                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis12;
                    }
                    j19 = jCurrentTimeMillis7;
                    jCurrentTimeMillis = jCurrentTimeMillis2;
                    j16 = jCurrentTimeMillis11;
                    j17 = jCurrentTimeMillis9;
                    j18 = jCurrentTimeMillis5;
                } else {
                    XWalkEnvironment.s(context, false);
                    String strE = e();
                    long jCurrentTimeMillis13 = System.currentTimeMillis();
                    if (n0.f15792a == null) {
                        str3 = "create, class loader is null";
                        w3.g("ChildProcessServiceWrapper", "create, crash dump callback is null");
                    } else if ("render".equals(strE)) {
                        str3 = "create, class loader is null";
                        ((os4.q) n0.f15792a).a(string2, "xweb_render_crash");
                    } else {
                        str3 = "create, class loader is null";
                        if ("gpu".equalsIgnoreCase(strE)) {
                            ((os4.q) n0.f15792a).a(string2, "xweb_gpu_crash");
                        }
                    }
                    long jCurrentTimeMillis14 = System.currentTimeMillis() - jCurrentTimeMillis13;
                    long jCurrentTimeMillis15 = System.currentTimeMillis();
                    ClassLoader classLoaderB = u1.b(Integer.parseInt(string));
                    this.f15735f = classLoaderB;
                    if (classLoaderB == null) {
                        w3.c("ChildProcessServiceWrapper", str3);
                        str = "InvalidClassLoader";
                        try {
                            throw new IllegalStateException(str);
                        } catch (Throwable th6) {
                            th = th6;
                            String stackTraceString = Log.getStackTraceString(th);
                            w3.d("ChildProcessServiceWrapper", "create, error", th);
                            dg5.e.a(b(), this.f15733d, this.f15732c, 4, e(), stackTraceString);
                            if (this.f15733d) {
                                return;
                            }
                            if (stackTraceString.startsWith("android.os.DeadObjectException") && stackTraceString.contains("setCustomFont")) {
                                t1.m(true, "SetCustomFontError");
                                return;
                            }
                            if (stackTraceString.startsWith("java.lang.reflect.InvocationTargetException") && stackTraceString.contains("loadXWebLibraryInNonIsolatedProcess")) {
                                t1.m(true, "LoadXWebLibraryError");
                                return;
                            } else if (stackTraceString.startsWith("java.lang.IllegalStateException") && stackTraceString.contains(str)) {
                                t1.m(true, "InvalidClassloaderError");
                                return;
                            } else {
                                t1.m(true, "SdkUnknownError");
                                return;
                            }
                        }
                    }
                    w3.f("ChildProcessServiceWrapper", "create, dexClassLoader:" + classLoaderB);
                    long jCurrentTimeMillis16 = System.currentTimeMillis() - jCurrentTimeMillis15;
                    w3.f("ChildProcessServiceWrapper", "create, class loader costTime:" + jCurrentTimeMillis16);
                    long jCurrentTimeMillis17 = System.currentTimeMillis();
                    a(service, context);
                    long jCurrentTimeMillis18 = System.currentTimeMillis() - jCurrentTimeMillis17;
                    w3.f("ChildProcessServiceWrapper", "create, child process service costTime:" + jCurrentTimeMillis18);
                    long jCurrentTimeMillis19 = System.currentTimeMillis();
                    h(t3.f(Integer.parseInt(string)) + File.separator + "libxwebcore.so");
                    long jCurrentTimeMillis20 = System.currentTimeMillis() - jCurrentTimeMillis19;
                    StringBuilder sb7 = new StringBuilder("create, load native library costTime:");
                    sb7.append(jCurrentTimeMillis20);
                    w3.f("ChildProcessServiceWrapper", sb7.toString());
                    if (k()) {
                        j16 = jCurrentTimeMillis20;
                        j17 = jCurrentTimeMillis18;
                        j18 = jCurrentTimeMillis14;
                        j19 = jCurrentTimeMillis16;
                        jCurrentTimeMillis = 0;
                    } else {
                        long jCurrentTimeMillis21 = System.currentTimeMillis();
                        if ("render".equals(strE)) {
                            j(binder, parcelObtain, parcelObtain2);
                        }
                        j16 = jCurrentTimeMillis20;
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis21;
                        j17 = jCurrentTimeMillis18;
                        j18 = jCurrentTimeMillis14;
                        j19 = jCurrentTimeMillis16;
                    }
                }
                long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis3;
                long j26 = jCurrentTimeMillis3 - com.tencent.xweb.a3.f204197b;
                dg5.f.a(b(), this.f15733d, this.f15732c, e(), j26, jCurrentTimeMillis22, j19, j16, ((((jCurrentTimeMillis22 - j19) - j16) - j18) - jCurrentTimeMillis) - j17, j18, jCurrentTimeMillis, j17);
                w3.f("ChildProcessServiceWrapper", "create, create service wrapper costTime:" + jCurrentTimeMillis22 + ", applicationToServiceGap:" + j26);
            } catch (Throwable th7) {
                th = th7;
                str = str2;
            }
        } catch (Throwable th8) {
            th = th8;
            str = "InvalidClassLoader";
        }
    }

    public static boolean f() {
        try {
            return Build.VERSION.SDK_INT >= 28 ? Process.isIsolated() : ((Boolean) Process.class.getMethod("isIsolated", new Class[0]).invoke(null, new Object[0])).booleanValue();
        } catch (Throwable th6) {
            w3.d("ChildProcessServiceWrapper", "isIsolatedProcess, error:", th6);
            throw new RuntimeException(th6);
        }
    }

    public static ByteBuffer[] i(FileInputStream fileInputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(fileInputStream));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                zipInputStream.close();
                zipInputStream.close();
                ByteBuffer[] byteBufferArr = new ByteBuffer[arrayList.size()];
                arrayList.toArray(byteBufferArr);
                return byteBufferArr;
            }
            if (nextEntry.getName().endsWith(ShareConstants.DEX_SUFFIX)) {
                w3.f("ChildProcessServiceWrapper", "readDexFileFromApk, dexFile:" + nextEntry.getName());
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i16 = zipInputStream.read(bArr);
                    if (i16 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i16);
                }
                arrayList.add(ByteBuffer.wrap(byteArrayOutputStream.toByteArray()));
            }
            zipInputStream.closeEntry();
        }
    }

    public final void a(Service service, Context context) {
        boolean z16;
        ClassLoader classLoader = this.f15735f;
        try {
            w3.f("ChildProcessServiceWrapper", "createChildProcessServiceByCustom, start");
            this.f15734e = classLoader.loadClass("com.tencent.xweb.pinus.PSViewDelegate").getMethod("createChildProcessService", Service.class, Context.class).invoke(null, service, context);
            z16 = true;
        } catch (Exception e16) {
            w3.g("ChildProcessServiceWrapper", "createChildProcessServiceByCustom, error:" + e16);
            z16 = false;
        }
        if (z16) {
            return;
        }
        w3.f("ChildProcessServiceWrapper", "createChildProcessServiceByChromium, start");
        this.f15734e = classLoader.loadClass("org.chromium.content_public.app.ChildProcessServiceFactory").getMethod("create", Service.class, Context.class).invoke(null, service, context);
    }

    public final int b() {
        gg5.a0 a0VarE = gg5.b0.e(this.f15730a);
        if (a0VarE.f246893a) {
            return a0VarE.b();
        }
        return -1;
    }

    public Class c(String str) {
        try {
            ClassLoader classLoader = this.f15735f;
            if (classLoader == null) {
                w3.g("ChildProcessServiceWrapper", "getBridgeClass, classloader is null");
                return null;
            }
            return classLoader.loadClass("com.tencent.xweb.pinus." + str);
        } catch (Throwable th6) {
            w3.g("ChildProcessServiceWrapper", "getBridgeClass failed, class:" + str + ", error:" + th6);
            return null;
        }
    }

    public final Class d() {
        Class cls = this.f15736g;
        if (cls != null) {
            return cls;
        }
        ClassLoader classLoader = this.f15735f;
        if (classLoader == null) {
            return null;
        }
        try {
            Class<?> clsLoadClass = classLoader.loadClass("org.chromium.base.process_launcher.ChildProcessService");
            this.f15736g = clsLoadClass;
            return clsLoadClass;
        } catch (Throwable th6) {
            w3.c("ChildProcessServiceWrapper", "getChildProcessServiceClass error:" + Log.getStackTraceString(th6));
            return null;
        }
    }

    public final String e() {
        String str = this.f15731b;
        return str != null ? str.contains("SandboxedProcessService") ? "render" : str.contains("PrivilegedProcessService") ? "gpu" : "" : "";
    }

    public final void g(Context context, IBinder iBinder, Parcel parcel, Parcel parcel2) throws IllegalAccessException, RemoteException, ClassNotFoundException, ErrnoException, IllegalArgumentException, InvocationTargetException {
        String absolutePath;
        if (com.tencent.xweb.b0.f204203a == null || (absolutePath = eo.d0.g("xweb_linker")) == null) {
            if (context != null) {
                String str = context.getApplicationInfo().nativeLibraryDir;
                File file = new File(str, "libxweb_linker.so");
                if (file.isDirectory() || !file.canRead()) {
                    w3.g("LibraryLoader", "findLibrary, nativeLibraryDir:" + str);
                } else {
                    absolutePath = file.getAbsolutePath();
                    w3.f("LibraryLoader", "findLibrary, use system library loader, path:" + absolutePath);
                }
            } else {
                w3.g("LibraryLoader", "findLibrary, invalid context");
            }
            w3.f("LibraryLoader", "findLibrary, can not find library:xweb_linker");
            absolutePath = null;
        } else {
            w3.f("LibraryLoader", "findLibrary, use custom library loader, path:".concat(absolutePath));
        }
        iBinder.transact(1, parcel, parcel2, 0);
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) parcel2.readParcelable(a.class.getClassLoader());
        Os.lseek(parcelFileDescriptor.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
        String str2 = "app_xwalk_" + this.f15730a + "/extracted_xwalkcore/libxwebcore.so";
        l lVar = k.f15783a;
        ClassLoader classLoader = this.f15735f;
        if (!lVar.k(classLoader)) {
            JNIUtils.setClassLoader(classLoader);
            w3.f("ChildProcessServiceWrapper", "loadXWebLibraryInIsolatedProcess, from sdk, libPath:" + str2);
            Linker.getInstance().loadLibraryByFd(str2, false, parcelFileDescriptor.detachFd(), true);
            return;
        }
        w3.f("ChildProcessServiceWrapper", "loadXWebLibraryInIsolatedProcess, from runtime, libPath:" + str2 + ", linkerPath:" + absolutePath);
        Class<?> clsLoadClass = classLoader.loadClass("com.tencent.xweb.pinus.PSViewDelegate");
        Class<?> cls = Boolean.TYPE;
        w3.f("ChildProcessServiceWrapper", "loadXWebLibraryInIsolatedProcess, result:" + clsLoadClass.getMethod("loadXWebLibraryInIsolatedProcess", String.class, cls, Integer.TYPE, cls, String.class).invoke(null, str2, Boolean.FALSE, Integer.valueOf(parcelFileDescriptor.detachFd()), Boolean.TRUE, absolutePath));
    }

    public final void h(String path) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        l lVar = k.f15783a;
        ClassLoader classLoader = this.f15735f;
        if (lVar.k(classLoader)) {
            w3.f("ChildProcessServiceWrapper", "loadXWebLibraryInNonIsolatedProcess, from runtime, libPath:" + path);
            w3.f("ChildProcessServiceWrapper", "loadXWebLibraryInNonIsolatedProcess, result:" + classLoader.loadClass("com.tencent.xweb.pinus.PSViewDelegate").getMethod("loadXWebLibraryInNonIsolatedProcess", String.class).invoke(null, path));
            return;
        }
        JNIUtils.setClassLoader(classLoader);
        w3.f("ChildProcessServiceWrapper", "loadXWebLibraryInNonIsolatedProcess, from sdk, libPath:" + path);
        CsoLoader csoLoader = CsoLoader.f27464a;
        kotlin.jvm.internal.o.g(path, "path");
        CsoLoader.h(path);
    }

    public final void j(IBinder iBinder, Parcel parcel, Parcel parcel2) throws IllegalAccessException, RemoteException, IllegalArgumentException, InvocationTargetException {
        iBinder.transact(3, parcel, parcel2, 0);
        boolean z16 = parcel2.readInt() == 1;
        w3.f("ChildProcessServiceWrapper", "setCustomFont, custom font exist:" + z16);
        if (z16) {
            this.f15735f.loadClass("com.tencent.xweb.XWebCommJni").getMethod("SetCustomFontFD", Integer.TYPE).invoke(null, Integer.valueOf(((ParcelFileDescriptor) parcel2.readParcelable(a.class.getClassLoader())).detachFd()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k() {
        /*
            r10 = this;
            r0 = 5
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "ChildProcessServiceWrapper"
            r2 = 0
            java.lang.String r3 = "PSViewDelegate"
            java.lang.Class r3 = r10.c(r3)     // Catch: java.lang.Throwable -> L3f
            if (r3 != 0) goto L1a
            java.lang.String r0 = "invokeRuntimeChannel, clazz is null"
            gg5.w3.g(r1, r0)     // Catch: java.lang.Throwable -> L3f
            goto L45
        L1a:
            gg5.j0 r4 = new gg5.j0     // Catch: java.lang.Throwable -> L3f
            java.lang.String r5 = "invokeRuntimeChannel"
            r6 = 2
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch: java.lang.Throwable -> L3f
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L3f
            r7[r2] = r8     // Catch: java.lang.Throwable -> L3f
            java.lang.Class<java.lang.Object[]> r8 = java.lang.Object[].class
            r9 = 1
            r7[r9] = r8     // Catch: java.lang.Throwable -> L3f
            r4.<init>(r3, r5, r7)     // Catch: java.lang.Throwable -> L3f
            java.lang.Object[] r3 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L3f
            r5 = 80003(0x13883, float:1.12108E-40)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L3f
            r3[r2] = r5     // Catch: java.lang.Throwable -> L3f
            r3[r9] = r0     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r0 = r4.b(r3)     // Catch: java.lang.Throwable -> L3f
            goto L46
        L3f:
            r0 = move-exception
            java.lang.String r3 = "invokeRuntimeChannel error"
            gg5.w3.d(r1, r3, r0)
        L45:
            r0 = 0
        L46:
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto L50
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r2 = r0.booleanValue()
        L50:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: bg5.a.k():boolean");
    }
}

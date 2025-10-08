package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import wq4.q07;

/* loaded from: classes8.dex */
public abstract class t {

    /* renamed from: a */
    public static final ReentrantReadWriteLock f83306a = new ReentrantReadWriteLock();

    /* renamed from: b */
    public static volatile e4 f83307b = null;

    /* renamed from: c */
    public static volatile e4 f83308c = null;

    /* renamed from: d */
    public static volatile int f83309d;

    public static void a(int i16) {
        long j16;
        long j17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandIDKeyBatchReport", "startTimeCount duration:%d", Integer.valueOf(i16));
        if (i16 <= 0) {
            j16 = u.f83317a;
            j17 = 1;
        } else {
            j16 = i16;
            j17 = u.f83317a;
        }
        long j18 = j16 * j17;
        e();
        f83307b = new e4("MicroMsg.AppBrandIDKeyBatchReport", (d4) new q(), true);
        f83307b.c(j18, j18);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b() {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.report.t.b():void");
    }

    public static void c(q07 q07Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandIDKeyBatchReport", "writeReportData type:%d", Integer.valueOf(q07Var.f407876d));
        ReentrantReadWriteLock reentrantReadWriteLock = f83306a;
        reentrantReadWriteLock.writeLock().lock();
        try {
            try {
                byte[] byteArray = q07Var.toByteArray();
                z7 z7VarA = z7.a(u.b());
                String str = z7VarA.f199965f;
                if (str != null) {
                    String strK = e8.k(str, false, false);
                    if (!str.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
                com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                    if (z2VarO2.a()) {
                        z2VarO2.f199952a.t(z2VarO2.f199953b);
                    }
                }
                r6 r6Var = new r6(u.a());
                if (!r6Var.m()) {
                    r6Var.k();
                }
                int length = byteArray.length;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                new DataOutputStream(byteArrayOutputStream).writeInt(length);
                w6.a(u.a(), byteArrayOutputStream.toByteArray());
                w6.a(u.a(), byteArray);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandIDKeyBatchReport", "appendToFile exception:%s", e16.getMessage());
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandIDKeyBatchReport", e16, "", new Object[0]);
            }
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    public static void d() {
        ReentrantReadWriteLock reentrantReadWriteLock = f83306a;
        reentrantReadWriteLock.writeLock().lock();
        try {
            w6.h(u.a());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandIDKeyBatchReport", e16, "removeFile()", new Object[0]);
        }
        reentrantReadWriteLock.writeLock().unlock();
    }

    public static void e() {
        if (f83307b != null) {
            f83307b.d();
            f83307b = null;
        }
    }
}

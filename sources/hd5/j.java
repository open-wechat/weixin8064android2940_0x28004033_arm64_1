package hd5;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.soter.soterserver.SoterExportResult;
import com.tencent.soter.soterserver.SoterSessionResult;
import com.tencent.soter.soterserver.SoterSignResult;
import gd5.o;
import gd5.r;
import java.security.Signature;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public class j extends b implements gd5.b {

    /* renamed from: l, reason: collision with root package name */
    public static id5.c f260715l;

    /* renamed from: m, reason: collision with root package name */
    public static int f260716m;

    /* renamed from: n, reason: collision with root package name */
    public static boolean f260717n;

    /* renamed from: o, reason: collision with root package name */
    public static boolean f260718o;

    /* renamed from: p, reason: collision with root package name */
    public static final Object f260719p = new Object();

    /* renamed from: q, reason: collision with root package name */
    public static final l f260720q = new l();

    /* renamed from: r, reason: collision with root package name */
    public static int f260721r = 0;

    /* renamed from: b, reason: collision with root package name */
    public Context f260722b;

    /* renamed from: h, reason: collision with root package name */
    public k f260728h;

    /* renamed from: c, reason: collision with root package name */
    public int f260723c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f260724d = 3;

    /* renamed from: e, reason: collision with root package name */
    public long f260725e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f260726f = false;

    /* renamed from: g, reason: collision with root package name */
    public final Handler f260727g = new Handler(Looper.getMainLooper());

    /* renamed from: i, reason: collision with root package name */
    public final IBinder.DeathRecipient f260729i = new d(this);

    /* renamed from: j, reason: collision with root package name */
    public final ServiceConnection f260730j = new e(this);

    /* renamed from: k, reason: collision with root package name */
    public final Runnable f260731k = new h(this);

    public static void u(j jVar) {
        jVar.f260723c++;
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - jVar.f260725e) / 1000;
        long jY = y(jVar.f260723c);
        long j16 = jY - jElapsedRealtime;
        gd5.h.c("Soter.SoterCoreTreble", "fib: %s, rebind delay: %sS", Long.valueOf(jY), Long.valueOf(j16));
        if (j16 <= 0) {
            jVar.v(false);
        } else {
            jVar.f260727g.postDelayed(new f(jVar), j16 * 1000);
        }
    }

    public static long y(long j16) {
        long j17 = 0;
        if (j16 < 0) {
            return -1L;
        }
        if (j16 == 0) {
            return 0L;
        }
        long j18 = 1;
        if (j16 == 1 || j16 == 2) {
            return 1L;
        }
        int i16 = 3;
        long j19 = 1;
        while (i16 <= j16) {
            j17 = j18 + j19;
            i16++;
            j18 = j19;
            j19 = j17;
        }
        return j17;
    }

    public void A() {
        if (this.f260726f) {
            try {
                try {
                    this.f260722b.unbindService(this.f260730j);
                } catch (Exception e16) {
                    gd5.h.d("Soter.SoterCoreTreble", e16, "");
                }
            } finally {
                this.f260726f = false;
            }
        }
    }

    @Override // hd5.b
    public byte[] a(long j16) throws Exception {
        SoterSignResult soterSignResultCreateFromParcel;
        gd5.h.c("Soter.SoterCoreTreble", "soter: finishSign in", new Object[0]);
        if (!m()) {
            return null;
        }
        if (this.f260722b == null) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: context is null", new Object[0]);
            return null;
        }
        w();
        if (x()) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: soter service not found", new Object[0]);
            return null;
        }
        byte[] bArr = new byte[0];
        try {
            id5.a aVar = (id5.a) f260715l;
            aVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                parcelObtain.writeLong(j16);
                if (!aVar.f269448d.transact(10, parcelObtain, parcelObtain2, 0)) {
                    int i16 = id5.b.f269449d;
                }
                parcelObtain2.readException();
                soterSignResultCreateFromParcel = parcelObtain2.readInt() != 0 ? SoterSignResult.CREATOR.createFromParcel(parcelObtain2) : null;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                bArr = soterSignResultCreateFromParcel.f201944e;
            } catch (Throwable th6) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th6;
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: finishSign fail: ");
            gd5.i.b(101, "SoterService aidl: finishSign.", e16);
        }
        if (soterSignResultCreateFromParcel.f201943d == 0) {
            return bArr;
        }
        gd5.i.a(102, "SoterService aidl: finishSign. Result.resultCode is not 0");
        throw new Exception("finishSign error");
    }

    @Override // hd5.b
    public gd5.k b() {
        Parcel parcelObtain;
        gd5.h.c("Soter.SoterCoreTreble", "soter: generateAppSecureKey in", new Object[0]);
        if (!m()) {
            return new gd5.k(4);
        }
        if (this.f260722b == null) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: context is null", new Object[0]);
            return new gd5.k(4);
        }
        w();
        if (x()) {
            return new gd5.k(4);
        }
        try {
            id5.c cVar = f260715l;
            int i16 = f260721r;
            id5.a aVar = (id5.a) cVar;
            aVar.getClass();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain = Parcel.obtain();
            try {
                parcelObtain2.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                parcelObtain2.writeInt(i16);
                if (!aVar.f269448d.transact(1, parcelObtain2, parcelObtain, 0)) {
                    int i17 = id5.b.f269449d;
                }
                parcelObtain.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: generateAppSecureKey fail: ");
            gd5.i.b(101, "SoterService aidl: generateAppSecureKey.", e16);
        }
        if (parcelObtain.readInt() == 0) {
            return new gd5.k(0);
        }
        gd5.i.a(102, "SoterService aidl: generateAppSecureKey. Return is not 0");
        return new gd5.k(4);
    }

    @Override // hd5.b
    public gd5.k c(String str) {
        Parcel parcelObtain;
        gd5.h.c("Soter.SoterCoreTreble", "soter: generateAuthKey in", new Object[0]);
        if (!m()) {
            return new gd5.k(6);
        }
        if (this.f260722b == null) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: context is null", new Object[0]);
            return new gd5.k(6);
        }
        w();
        if (x()) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: soter service not found", new Object[0]);
            return new gd5.k(6);
        }
        try {
            id5.c cVar = f260715l;
            int i16 = f260721r;
            id5.a aVar = (id5.a) cVar;
            aVar.getClass();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain = Parcel.obtain();
            try {
                parcelObtain2.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                parcelObtain2.writeInt(i16);
                parcelObtain2.writeString(str);
                if (!aVar.f269448d.transact(4, parcelObtain2, parcelObtain, 0)) {
                    int i17 = id5.b.f269449d;
                }
                parcelObtain.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: generateAuthKey fail: ");
            gd5.i.b(101, "SoterService aidl: generateAuthKey.", e16);
        }
        if (parcelObtain.readInt() == 0) {
            return new gd5.k(0);
        }
        gd5.i.a(102, "SoterService aidl: generateAuthKey. Return is not 0");
        return new gd5.k(6);
    }

    @Override // hd5.b
    public r d() {
        gd5.h.c("Soter.SoterCoreTreble", "soter: getAppGlobalSecureKeyModel in", new Object[0]);
        if (!m()) {
            return null;
        }
        if (this.f260722b == null) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: context is null", new Object[0]);
            return null;
        }
        w();
        if (x()) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: soter service not found", new Object[0]);
            return null;
        }
        try {
            id5.c cVar = f260715l;
            int i16 = f260721r;
            id5.a aVar = (id5.a) cVar;
            aVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                parcelObtain.writeInt(i16);
                if (!aVar.f269448d.transact(2, parcelObtain, parcelObtain2, 0)) {
                    int i17 = id5.b.f269449d;
                }
                parcelObtain2.readException();
                SoterExportResult soterExportResultCreateFromParcel = parcelObtain2.readInt() != 0 ? SoterExportResult.CREATOR.createFromParcel(parcelObtain2) : null;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                byte[] bArr = soterExportResultCreateFromParcel.f201938e;
                if (bArr != null && bArr.length > 0) {
                    return b.q(bArr);
                }
                gd5.h.b("Soter.SoterCoreTreble", "soter: soter: key can not be retrieved", new Object[0]);
                gd5.i.a(102, "SoterService aidl: getAppSecureKey. Result.exportData is null");
                return null;
            } catch (Throwable th6) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th6;
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: getAppGlobalSecureKeyModel fail: ");
            gd5.i.b(101, "SoterService aidl: getAppSecureKey.", e16);
            return null;
        }
    }

    @Override // hd5.b
    public Signature e(String str) {
        return null;
    }

    @Override // hd5.b
    public r f(String str) {
        gd5.h.c("Soter.SoterCoreTreble", "soter: getAuthKeyModel in", new Object[0]);
        if (!m()) {
            return null;
        }
        if (this.f260722b == null) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: context is null", new Object[0]);
            return null;
        }
        w();
        if (x()) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: soter service not found", new Object[0]);
            return null;
        }
        try {
            id5.c cVar = f260715l;
            int i16 = f260721r;
            id5.a aVar = (id5.a) cVar;
            aVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                parcelObtain.writeInt(i16);
                parcelObtain.writeString(str);
                if (!aVar.f269448d.transact(6, parcelObtain, parcelObtain2, 0)) {
                    int i17 = id5.b.f269449d;
                }
                parcelObtain2.readException();
                SoterExportResult soterExportResultCreateFromParcel = parcelObtain2.readInt() != 0 ? SoterExportResult.CREATOR.createFromParcel(parcelObtain2) : null;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                byte[] bArr = soterExportResultCreateFromParcel.f201938e;
                if (bArr != null && bArr.length > 0) {
                    return b.q(bArr);
                }
                gd5.h.b("Soter.SoterCoreTreble", "soter: key can not be retrieved", new Object[0]);
                gd5.i.a(102, "SoterService aidl: getAuthKey. Result.exportData is null");
                return null;
            } catch (Throwable th6) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th6;
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: getAuthKeyModel fail: ");
            gd5.i.b(101, "SoterService aidl: getAuthKey.", e16);
            return null;
        }
    }

    @Override // hd5.b
    public boolean g() {
        gd5.h.c("Soter.SoterCoreTreble", "soter: hasAppGlobalSecureKey in", new Object[0]);
        if (!m()) {
            return false;
        }
        if (this.f260722b == null) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: context is null", new Object[0]);
            return false;
        }
        w();
        if (x()) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: soter service not found", new Object[0]);
            return false;
        }
        try {
            id5.c cVar = f260715l;
            int i16 = f260721r;
            id5.a aVar = (id5.a) cVar;
            aVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                parcelObtain.writeInt(i16);
                if (!aVar.f269448d.transact(3, parcelObtain, parcelObtain2, 0)) {
                    int i17 = id5.b.f269449d;
                }
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: hasAppGlobalSecureKey fail: ");
            gd5.i.b(101, "SoterService aidl: hasAskAlready.", e16);
            return false;
        }
    }

    @Override // hd5.b
    public boolean h(String str) {
        gd5.h.c("Soter.SoterCoreTreble", "soter: hasAuthKey in", new Object[0]);
        if (!m()) {
            return false;
        }
        if (this.f260722b == null) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: context is null", new Object[0]);
            return false;
        }
        w();
        if (x()) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: soter service not found", new Object[0]);
            return false;
        }
        try {
            id5.c cVar = f260715l;
            int i16 = f260721r;
            id5.a aVar = (id5.a) cVar;
            aVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                parcelObtain.writeInt(i16);
                parcelObtain.writeString(str);
                if (!aVar.f269448d.transact(8, parcelObtain, parcelObtain2, 0)) {
                    int i17 = id5.b.f269449d;
                }
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: hasAuthKey fail: ");
            gd5.i.b(101, "SoterService aidl: hasAuthKey.", e16);
            return false;
        }
    }

    @Override // hd5.b
    public SoterSessionResult i(String str, String str2) {
        gd5.h.c("Soter.SoterCoreTreble", "soter: initSigh in", new Object[0]);
        if (!m()) {
            return null;
        }
        if (this.f260722b == null) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: context is null", new Object[0]);
            return null;
        }
        w();
        if (x()) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: soter service not found", new Object[0]);
            return null;
        }
        try {
            id5.c cVar = f260715l;
            int i16 = f260721r;
            id5.a aVar = (id5.a) cVar;
            aVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                parcelObtain.writeInt(i16);
                parcelObtain.writeString(str);
                parcelObtain.writeString(str2);
                if (!aVar.f269448d.transact(9, parcelObtain, parcelObtain2, 0)) {
                    int i17 = id5.b.f269449d;
                }
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0 ? SoterSessionResult.CREATOR.createFromParcel(parcelObtain2) : null;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: initSigh fail: ");
            gd5.i.b(101, "SoterService aidl: initSigh.", e16);
            return null;
        }
    }

    @Override // hd5.b
    public boolean j(Context context) throws InterruptedException {
        this.f260722b = context;
        gd5.h.c("Soter.SoterCoreTreble", "soter: initSoter in", new Object[0]);
        f260717n = true;
        l lVar = f260720q;
        g gVar = new g(this);
        gd5.h.c("Soter.SyncJob", "doAsSyncJob", new Object[0]);
        lVar.f260732a = new CountDownLatch(1);
        gVar.run();
        CountDownLatch countDownLatch = lVar.f260732a;
        if (countDownLatch != null) {
            try {
                countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e16) {
                gd5.h.d("Soter.SyncJob", e16, "");
            }
        }
        f260717n = false;
        if (f260716m == 2) {
            gd5.h.c("Soter.SoterCoreTreble", "soter: initSoter finish", new Object[0]);
            f260718o = true;
            return true;
        }
        f260716m = 0;
        gd5.h.b("Soter.SoterCoreTreble", "soter: initSoter error", new Object[0]);
        gd5.i.a(102, "bind SoterService fail: DISCONNECT");
        return false;
    }

    @Override // hd5.b
    public boolean k() {
        gd5.h.c("Soter.SoterCoreTreble", "soter: isAppGlobalSecureKeyValid in", new Object[0]);
        return g() && d() != null;
    }

    @Override // hd5.b
    public boolean l(String str, boolean z16) {
        gd5.h.c("Soter.SoterCoreTreble", "soter: isAuthKeyValid in", new Object[0]);
        return h(str) && f(str) != null;
    }

    @Override // hd5.b
    public boolean m() {
        if (!o.f237619a.b()) {
            return true;
        }
        gd5.h.f("Soter.SoterCoreTreble", "soter: the device has already triggered OOM. mark as not support", new Object[0]);
        return false;
    }

    @Override // hd5.b
    public boolean n() {
        return f260716m == 2;
    }

    @Override // hd5.b
    public gd5.k o() {
        gd5.h.c("Soter.SoterCoreTreble", "soter: removeAppGlobalSecureKey in", new Object[0]);
        if (!m()) {
            return new gd5.k(5);
        }
        if (this.f260722b == null) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: context is null", new Object[0]);
            return new gd5.k(5);
        }
        w();
        if (x()) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: soter service not found", new Object[0]);
            return new gd5.k(5);
        }
        try {
            if (((id5.a) f260715l).e(f260721r) == 0) {
                return new gd5.k(0);
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: removeAppGlobalSecureKey fail: ");
        }
        return new gd5.k(5);
    }

    @Override // hd5.b
    public gd5.k p(String str, boolean z16) {
        gd5.h.c("Soter.SoterCoreTreble", "soter: removeAuthKey in", new Object[0]);
        if (!m()) {
            return new gd5.k(7);
        }
        if (this.f260722b == null) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: context is null", new Object[0]);
            return new gd5.k(7);
        }
        w();
        if (x()) {
            gd5.h.f("Soter.SoterCoreTreble", "soter: soter service not found", new Object[0]);
            return new gd5.k(7);
        }
        try {
            id5.c cVar = f260715l;
            int i16 = f260721r;
            id5.a aVar = (id5.a) cVar;
            aVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                parcelObtain.writeInt(i16);
                parcelObtain.writeString(str);
                if (!aVar.f269448d.transact(5, parcelObtain, parcelObtain2, 0)) {
                    int i17 = id5.b.f269449d;
                }
                parcelObtain2.readException();
                if (parcelObtain2.readInt() == 0) {
                    if (z16) {
                        return ((id5.a) f260715l).e(f260721r) == 0 ? new gd5.k(0) : new gd5.k(5);
                    }
                    return new gd5.k(0);
                }
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: removeAuthKey fail: ");
        }
        return new gd5.k(7);
    }

    @Override // hd5.b
    public void r(k kVar) {
        this.f260728h = kVar;
    }

    @Override // hd5.b
    public void s() {
        this.f260723c = 0;
        w();
    }

    @Override // hd5.b
    public void t() {
        try {
            new Thread(new i(this)).start();
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: getExtraParam fail2");
        }
    }

    public final void v(boolean z16) {
        try {
            Intent intent = new Intent();
            intent.setAction("com.tencent.soter.soterserver.ISoterService");
            intent.setPackage("com.tencent.soter.soterserver");
            if (this.f260722b == null) {
                gd5.h.b("Soter.SoterCoreTreble", "soter: bindService context is null ", new Object[0]);
                return;
            }
            f260716m = 1;
            k kVar = this.f260728h;
            if (kVar != null) {
                ((j14.e) kVar).getClass();
                g0.INSTANCE.idkeyStat(1104L, 5L, 1L, false);
            }
            gd5.h.c("Soter.SoterCoreTreble", "soter: bindService binding is start ", new Object[0]);
            this.f260725e = SystemClock.elapsedRealtime();
            this.f260726f = this.f260722b.bindService(intent, this.f260730j, 1);
            z(z16);
        } catch (Error e16) {
            gd5.i.a(101, "mContext.bindService error: " + e16);
        } catch (Exception e17) {
            gd5.i.a(101, "mContext.bindService exception: " + e17);
        }
    }

    public void w() {
        id5.c cVar;
        try {
            if (f260716m == 2 && (cVar = f260715l) != null && cVar.asBinder() != null && f260715l.asBinder().isBinderAlive() && f260715l.asBinder().pingBinder()) {
                gd5.h.c("Soter.SoterCoreTreble", "no need rebind", new Object[0]);
            } else {
                gd5.h.c("Soter.SoterCoreTreble", "soter: bindServiceIfNeeded try to bind", new Object[0]);
                v(false);
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: bindServiceIfNeeded fail: ");
        }
    }

    public final boolean x() {
        if (f260715l != null) {
            return false;
        }
        gd5.h.f("Soter.SoterCoreTreble", "soter: soter service not found", new Object[0]);
        k kVar = this.f260728h;
        if (kVar == null) {
            return true;
        }
        ((j14.e) kVar).getClass();
        m2.j("MicroMsg.SoterInitManager", "no service when calling", null);
        g0.INSTANCE.idkeyStat(1104L, 9L, 1L, false);
        return true;
    }

    public final void z(boolean z16) {
        long jY = y(this.f260724d);
        gd5.h.c("Soter.SoterCoreTreble", "soter: scheduleTimeoutTask isCycle:%b noResponseCount:%d checkDelay:%d ", Boolean.valueOf(z16), Integer.valueOf(this.f260724d), Long.valueOf(jY));
        if (z16 || this.f260724d <= 3) {
            this.f260727g.postDelayed(this.f260731k, jY * 1000);
        }
    }
}

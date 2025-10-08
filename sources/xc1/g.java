package xc1;

import android.database.Cursor;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import gl.w;
import ht4.f0;
import ht4.i0;
import ht4.l0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.o;
import ym5.l;

/* loaded from: classes8.dex */
public final class g extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final c f422326f = new c(null);

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f422327g = {l0.getCreateSQLs(b.f422322v, "AppBrandFakeNativeSplashScreenshot")};

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f422328h = {"appId", "versionType", "appVersion", "isDarkMode"};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f422329d;

    /* renamed from: e, reason: collision with root package name */
    public final ReentrantReadWriteLock f422330e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i0 db6) {
        super(db6, b.f422322v, "AppBrandFakeNativeSplashScreenshot", w.f253224m);
        o.g(db6, "db");
        this.f422329d = db6;
        this.f422330e = new ReentrantReadWriteLock();
    }

    public final void G0(AppBrandInitConfigWC initConfigWC) {
        boolean z16;
        o.g(initConfigWC, "initConfigWC");
        if (initConfigWC.U1) {
            String str = initConfigWC.f72848d;
            int i16 = initConfigWC.f72851g;
            int i17 = initConfigWC.L;
            boolean zC = oj.C();
            ReentrantReadWriteLock.ReadLock lock = this.f422330e.readLock();
            lock.lock();
            if (str != null) {
                try {
                    z16 = str.length() == 0;
                } catch (Throwable th6) {
                    lock.unlock();
                    throw th6;
                }
            }
            if (!z16) {
                b bVar = new b();
                bVar.field_appId = str;
                bVar.field_versionType = i16;
                bVar.field_appVersion = i17;
                bVar.field_isDarkMode = zC;
                String[] strArr = f422328h;
                String str2 = super.get(bVar, (String[]) Arrays.copyOf(strArr, strArr.length)) ? bVar.field_screenshotFilePath : null;
                lock.unlock();
                initConfigWC.f72868g2 = str2;
            }
            lock.unlock();
            initConfigWC.f72868g2 = str2;
        }
    }

    /* JADX WARN: Finally extract failed */
    public final boolean O0(b bVar) {
        int i16 = 0;
        if (bVar == null) {
            return false;
        }
        String str = bVar.field_appId;
        int i17 = bVar.field_versionType;
        int i18 = bVar.field_appVersion;
        boolean z16 = bVar.field_isDarkMode;
        String str2 = bVar.field_screenshotFilePath;
        boolean z17 = true;
        if (str == null || str.length() == 0) {
            return false;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.f422330e;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i19 = 0; i19 < readHoldCount; i19++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            b bVar2 = new b();
            bVar2.field_appId = str;
            bVar2.field_versionType = i17;
            bVar2.field_appVersion = i18;
            bVar2.field_isDarkMode = z16;
            String[] strArr = f422328h;
            boolean z18 = !super.get(bVar2, (String[]) Arrays.copyOf(strArr, strArr.length));
            String str3 = bVar2.field_screenshotFilePath;
            bVar2.field_screenshotFilePath = str2;
            boolean zInsert = z18 ? super.insert(bVar2) : super.update(bVar2, (String[]) Arrays.copyOf(strArr, strArr.length));
            if (str3 != null && str3.length() != 0) {
                z17 = false;
            }
            if (!z17) {
                w6.h(str3);
            }
            while (i16 < readHoldCount) {
                lock.lock();
                i16++;
            }
            writeLock.unlock();
            return zInsert;
        } catch (Throwable th6) {
            while (i16 < readHoldCount) {
                lock.lock();
                i16++;
            }
            writeLock.unlock();
            throw th6;
        }
    }

    @Override // ht4.l0
    public boolean updateNotify(f0 f0Var, boolean z16, String[] keys) {
        b bVar = (b) f0Var;
        o.g(keys, "keys");
        if (bVar == null) {
            return false;
        }
        if (keys.length >= 0) {
            bVar.systemRowid = -1L;
        }
        return super.updateNotify(bVar, z16, (String[]) Arrays.copyOf(keys, keys.length));
    }

    /* JADX WARN: Finally extract failed */
    public final int x0(String str, int i16, f version) {
        i0 i0Var = this.f422329d;
        o.g(version, "version");
        int i17 = 0;
        if (str == null || str.length() == 0) {
            return 0;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add("appId='" + str + '\'');
        if (i16 >= 0) {
            linkedList.add("versionType=" + i16);
            if (!(version instanceof d) && (version instanceof e)) {
                linkedList.add("appVersion<" + ((e) version).f422325a);
            }
        }
        linkedList.add("1=1");
        String strK = l.k(linkedList.toArray(), " AND ");
        o.f(strK, "let(...)");
        LinkedList linkedList2 = new LinkedList();
        ReentrantReadWriteLock reentrantReadWriteLock = this.f422330e;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i18 = 0; i18 < readHoldCount; i18++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Cursor cursorA = i0Var.a("select screenshotFilePath from AppBrandFakeNativeSplashScreenshot where " + strK, null, 2);
            try {
                LinkedList linkedList3 = new LinkedList();
                if (cursorA != null && !cursorA.isClosed() && cursorA.moveToFirst()) {
                    do {
                        linkedList3.add(cursorA.getString(0));
                    } while (cursorA.moveToNext());
                }
                ai5.b.a(cursorA, null);
                linkedList2.addAll(linkedList3);
                int iDelete = i0Var.delete("AppBrandFakeNativeSplashScreenshot", strK, null);
                while (i17 < readHoldCount) {
                    lock.lock();
                    i17++;
                }
                writeLock.unlock();
                Iterator it = linkedList2.iterator();
                while (it.hasNext()) {
                    w6.h((String) it.next());
                }
                if (o.b(d.f422324a, version) && i16 < 0) {
                    w6.g(f422326f.b(str), true);
                }
                return iDelete;
            } finally {
            }
        } catch (Throwable th6) {
            while (i17 < readHoldCount) {
                lock.lock();
                i17++;
            }
            writeLock.unlock();
            throw th6;
        }
    }
}

package t91;

import android.content.res.AssetFileDescriptor;
import com.tencent.mm.plugin.appbrand.appcache.WxaCommLibRuntimeReader$PkgReader;
import com.tencent.mm.plugin.appbrand.appcache.x3;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.appstorage.k1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes8.dex */
public final class l0 extends l23.f0 {

    /* renamed from: m */
    public static final k0 f362658m = new k0(null);

    /* renamed from: e */
    public final String f362659e;

    /* renamed from: f */
    public ICommLibReader f362660f;

    /* renamed from: g */
    public t1 f362661g;

    /* renamed from: h */
    public final ConcurrentHashMap f362662h;

    /* renamed from: i */
    public final ReentrantReadWriteLock f362663i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(String instanceName) {
        super(instanceName);
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        this.f362659e = "MicroMsg.MagicBrushFramePkgManagementDelegate(" + instanceName + ')';
        this.f362662h = new ConcurrentHashMap();
        this.f362663i = new ReentrantReadWriteLock();
    }

    @Override // j23.t
    public String a(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        String strI = k1.i(path);
        kotlin.jvm.internal.o.f(strI, "removeLeadingSlashForEnterPath(...)");
        if (!wk5.i0.w(strI, "WAMagicBrush", false)) {
            return "";
        }
        ICommLibReader iCommLibReader = this.f362660f;
        if (iCommLibReader != null) {
            String strN = iCommLibReader.n(path);
            return strN == null ? "" : strN;
        }
        kotlin.jvm.internal.o.o("wxaCommLib");
        throw null;
    }

    @Override // j23.t
    public t1 b() {
        t1 t1Var = this.f362661g;
        if (t1Var != null) {
            return t1Var;
        }
        kotlin.jvm.internal.o.o("fs");
        throw null;
    }

    @Override // j23.t
    public l23.k0 c(String path, Map map) {
        Object obj;
        kotlin.jvm.internal.o.g(path, "path");
        String string = (map == null || (obj = map.get("appId")) == null) ? null : obj.toString();
        boolean z16 = true;
        if (string != null && wk5.i0.w(string, "CARD_", false)) {
            string = string.substring(5);
            kotlin.jvm.internal.o.f(string, "substring(...)");
        }
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        String str = this.f362659e;
        if (z16) {
            m2.e(str, "provideWxaScriptDescriptor for path:" + path + ", with invalid contextInfoMap", null);
            return null;
        }
        ReentrantReadWriteLock.ReadLock lock = this.f362663i.readLock();
        lock.lock();
        try {
            vb1.t tVar = (vb1.t) this.f362662h.get(string);
            lock.unlock();
            if (tVar == null) {
                m2.e(str, "provideWxaScriptDescriptor for path:" + path + " appId:" + string + ", pkgReader not ready", null);
                return null;
            }
            x3 x3VarOpenReadPartialInfo = tVar.f380778b.openReadPartialInfo(path);
            if (x3VarOpenReadPartialInfo != null) {
                String wxaPkgFilePath = x3VarOpenReadPartialInfo.f71640e;
                kotlin.jvm.internal.o.f(wxaPkgFilePath, "wxaPkgFilePath");
                String fileName = x3VarOpenReadPartialInfo.f71641f;
                kotlin.jvm.internal.o.f(fileName, "fileName");
                return new l23.k0(wxaPkgFilePath, fileName);
            }
            m2.e(str, "provideWxaScriptDescriptor for path:" + path + " appId:" + string + ", resource not found", null);
            return null;
        } catch (Throwable th6) {
            lock.unlock();
            throw th6;
        }
    }

    @Override // j23.t
    public String d() {
        ICommLibReader iCommLibReader = this.f362660f;
        if (iCommLibReader == null) {
            kotlin.jvm.internal.o.o("wxaCommLib");
            throw null;
        }
        if (iCommLibReader instanceof WxaCommLibRuntimeReader$PkgReader) {
            if (iCommLibReader == null) {
                kotlin.jvm.internal.o.o("wxaCommLib");
                throw null;
            }
            String strChecksumMd5 = iCommLibReader.getF85410d().checksumMd5();
            kotlin.jvm.internal.o.d(strChecksumMd5);
            return strChecksumMd5;
        }
        if (iCommLibReader == null) {
            kotlin.jvm.internal.o.o("wxaCommLib");
            throw null;
        }
        String strA = z2.a(iCommLibReader.c1());
        kotlin.jvm.internal.o.d(strA);
        return strA;
    }

    @Override // j23.t
    public void f(di5.l cb6) {
        l23.g0 j0Var;
        kotlin.jvm.internal.o.g(cb6, "cb");
        LinkedList linkedList = new LinkedList();
        ICommLibReader iCommLibReader = this.f362660f;
        if (iCommLibReader == null) {
            kotlin.jvm.internal.o.o("wxaCommLib");
            throw null;
        }
        AssetFileDescriptor assetFileDescriptorK0 = iCommLibReader.K0("WAMagicBrushMainContext.js");
        if (assetFileDescriptorK0 != null) {
            j0Var = new l23.d(assetFileDescriptorK0);
        } else {
            ICommLibReader iCommLibReader2 = this.f362660f;
            if (iCommLibReader2 == null) {
                kotlin.jvm.internal.o.o("wxaCommLib");
                throw null;
            }
            String strN = iCommLibReader2.n("WAMagicBrushMainContext.js");
            if (strN == null) {
                strN = "";
            }
            j0Var = new l23.j0(strN);
        }
        linkedList.add(j0Var);
        cb6.invoke(linkedList);
    }

    @Override // j23.t
    public String g() {
        return "weuse";
    }

    @Override // j23.t
    public void release() throws IOException {
        ConcurrentHashMap concurrentHashMap = this.f362662h;
        ICommLibReader iCommLibReader = this.f362660f;
        if (iCommLibReader != null) {
            iCommLibReader.close();
        }
        t1 t1Var = this.f362661g;
        if (t1Var != null) {
            t1Var.release();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.f362663i;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i16 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i17 = 0; i17 < readHoldCount; i17++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            try {
                Collection collectionValues = concurrentHashMap.values();
                kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((vb1.t) it.next()).f380778b.close();
                }
            } finally {
                concurrentHashMap.clear();
            }
        } finally {
            while (i16 < readHoldCount) {
                lock.lock();
                i16++;
            }
            writeLock.unlock();
        }
    }
}

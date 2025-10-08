package t91;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.gb;
import com.tencent.mm.plugin.appbrand.appcache.jb;
import com.tencent.mm.plugin.appbrand.magicbrush_frame.mb_host.MBFramePkgManagementFsIPCInitArgs;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes8.dex */
public final class k0 {
    public k0(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Finally extract failed */
    public final void a(String bizInstance, String appId, MBFramePkgManagementFsIPCInitArgs initArgs, WxaPkgWrappingInfo pkgWrappingInfo) {
        String str;
        kotlin.jvm.internal.o.g(bizInstance, "bizInstance");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(initArgs, "initArgs");
        kotlin.jvm.internal.o.g(pkgWrappingInfo, "pkgWrappingInfo");
        bv4.n0.c(f0.class);
        l0 l0Var = (l0) ((t6) ((j4) bv4.n0.c(j4.class))).Ba(bizInstance, initArgs);
        ReentrantReadWriteLock reentrantReadWriteLock = l0Var.f362663i;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i16 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i17 = 0; i17 < readHoldCount; i17++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        ConcurrentHashMap concurrentHashMap = l0Var.f362662h;
        try {
            vb1.t tVar = (vb1.t) concurrentHashMap.get(appId);
            if (tVar != null) {
                str = "merge";
                List listQ0 = ph5.n0.Q0(pkgWrappingInfo);
                jb jbVar = tVar.f380778b;
                jbVar.getClass();
                if (!jbVar.f71230h) {
                    jbVar.p(new gb(new LinkedList(listQ0), jbVar));
                }
            } else {
                str = "";
                tVar = null;
            }
            if (tVar == null) {
                str = "insert";
                concurrentHashMap.put(appId, new vb1.t(appId, pkgWrappingInfo));
            }
            while (i16 < readHoldCount) {
                lock.lock();
                i16++;
            }
            writeLock.unlock();
            m2.j(l0Var.f362659e, "registerPkgReader appId:" + appId + ", operation:" + str, null);
        } catch (Throwable th6) {
            while (i16 < readHoldCount) {
                lock.lock();
                i16++;
            }
            writeLock.unlock();
            throw th6;
        }
    }
}

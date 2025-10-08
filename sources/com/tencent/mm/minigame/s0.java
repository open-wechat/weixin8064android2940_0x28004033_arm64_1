package com.tencent.mm.minigame;

import com.tencent.mars.Mars;
import com.tencent.mars.xlog.Xlog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.o2;
import com.tencent.mm.storage.b3;
import com.tencent.shadow.core.common.ILoggerFactory;
import com.tencent.shadow.core.common.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public class s0 implements ILoggerFactory {

    /* renamed from: c, reason: collision with root package name */
    public static final s0 f65080c = new s0();

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f65081d = new AtomicBoolean(false);

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentMap f65082a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f65083b = new ArrayList();

    @Override // com.tencent.shadow.core.common.ILoggerFactory
    public Logger getLogger(String str) {
        ConcurrentMap concurrentMap = this.f65082a;
        Logger logger = (Logger) ((ConcurrentHashMap) concurrentMap).get(str);
        if (logger != null) {
            return logger;
        }
        r0 r0Var = new r0(this, str);
        Logger logger2 = (Logger) ((ConcurrentHashMap) concurrentMap).putIfAbsent(str, r0Var);
        return logger2 == null ? r0Var : logger2;
    }

    @Override // com.tencent.shadow.core.common.ILoggerFactory
    public long getNativeLogFunc() {
        return XLogBridgeNative.getNativeLogFunc();
    }

    @Override // com.tencent.shadow.core.common.ILoggerFactory
    public void init(boolean z16) {
        AtomicBoolean atomicBoolean = f65081d;
        if (!atomicBoolean.get() && z16) {
            eo.d0.o(Mars.libMarsXlog);
            Xlog xlog = new Xlog(true);
            xlog.appenderOpen(2, 0, b3.f183249a, vj0.b.h0(), "WVA_SANDBOX", 3);
            m2.q(xlog);
        }
        atomicBoolean.set(true);
        o2 o2Var = m2.f182329b;
        synchronized (this.f65083b) {
            Iterator it = this.f65083b.iterator();
            while (it.hasNext()) {
                q0 q0Var = (q0) it.next();
                Throwable th6 = q0Var.f65070d;
                String str = th6 == null ? q0Var.f65069c : String.format(q0Var.f65069c, th6);
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                int i16 = q0Var.f65067a;
                if (i16 == 1) {
                    o2Var.logE(0L, q0Var.f65068b, "", "", 0, q0Var.f65071e, q0Var.f65072f, q0Var.f65073g, str2);
                } else if (i16 == 2) {
                    o2Var.logW(0L, q0Var.f65068b, "", "", 0, q0Var.f65071e, q0Var.f65072f, q0Var.f65073g, str2);
                } else if (i16 == 3) {
                    o2Var.logI(0L, q0Var.f65068b, "", "", 0, q0Var.f65071e, q0Var.f65072f, q0Var.f65073g, str2);
                } else if (i16 == 4) {
                    o2Var.logD(0L, q0Var.f65068b, "", "", 0, q0Var.f65071e, q0Var.f65072f, q0Var.f65073g, str2);
                } else if (i16 == 5) {
                    o2Var.logV(0L, q0Var.f65068b, "", "", 0, q0Var.f65071e, q0Var.f65072f, q0Var.f65073g, str2);
                }
            }
            this.f65083b.clear();
        }
    }
}

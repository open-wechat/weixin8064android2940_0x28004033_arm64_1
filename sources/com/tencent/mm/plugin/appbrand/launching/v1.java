package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes8.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w1 f80379d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(w1 w1Var) {
        super(1);
        this.f80379d = w1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ICommLibReader reader = (ICommLibReader) obj;
        kotlin.jvm.internal.o.g(reader, "reader");
        if (!this.f80379d.f80409b.get()) {
            w1 w1Var = this.f80379d;
            ReentrantReadWriteLock reentrantReadWriteLock = w1Var.f80412e;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int i16 = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i17 = 0; i17 < readHoldCount; i17++) {
                lock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                w1Var.f80408a = reader;
                while (!w1Var.f80411d.isEmpty()) {
                    di5.l lVar = (di5.l) w1Var.f80411d.poll();
                    if (lVar != null) {
                        ICommLibReader iCommLibReader = w1Var.f80408a;
                        kotlin.jvm.internal.o.d(iCommLibReader);
                        lVar.invoke(iCommLibReader);
                    }
                }
            } finally {
                while (i16 < readHoldCount) {
                    lock.lock();
                    i16++;
                }
                writeLock.unlock();
            }
        }
        return oh5.f0.f319900a;
    }
}

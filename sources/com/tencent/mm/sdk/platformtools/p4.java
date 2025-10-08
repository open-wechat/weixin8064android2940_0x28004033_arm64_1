package com.tencent.mm.sdk.platformtools;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes8.dex */
public class p4 implements rj.h {
    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        r4 r4Var = (r4) obj2;
        if (((r4) obj3) == null) {
            m2.j("MicroMsg.MultiProcessMMKV", "preRemoveCallback newValue == null, name = " + ((String) r4Var.f182469e.first), null);
            if (r4Var.P()) {
                ReentrantReadWriteLock.WriteLock writeLock = r4Var.f182472h;
                writeLock.lock();
                m2.j("MicroMsg.MultiProcessMMKV", "preRemoveCallback MMKV : %s, will be closed, my hashcode = %d, coreMMKV hashcode = %d", r4Var.f182469e.first, Integer.valueOf(r4Var.hashCode()), Integer.valueOf(r4Var.f182468d.hashCode()));
                r4Var.f182468d.close();
                writeLock.unlock();
            } else {
                r4Var.f182468d.close();
                r4Var.f182468d = null;
            }
        }
        m2.j("MicroMsg.MultiProcessMMKV", "preRemoveCallback done, name = " + ((String) r4Var.f182469e.first), null);
    }
}

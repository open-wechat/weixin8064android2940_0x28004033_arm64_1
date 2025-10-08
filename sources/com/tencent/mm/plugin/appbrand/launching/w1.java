package com.tencent.mm.plugin.appbrand.launching;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes8.dex */
public final class w1 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public volatile ICommLibReader f80408a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f80409b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f80410c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedDeque f80411d = new ConcurrentLinkedDeque();

    /* renamed from: e, reason: collision with root package name */
    public final ReentrantReadWriteLock f80412e = new ReentrantReadWriteLock();

    public void a() {
        this.f80409b.set(true);
        while (true) {
            ConcurrentLinkedDeque concurrentLinkedDeque = this.f80411d;
            if (concurrentLinkedDeque.isEmpty()) {
                return;
            }
            Object objPoll = concurrentLinkedDeque.poll();
            e65.e eVar = objPoll instanceof e65.e ? (e65.e) objPoll : null;
            if (eVar != null) {
                eVar.a(null);
            }
        }
    }

    public final void b(di5.l function) {
        kotlin.jvm.internal.o.g(function, "function");
        if (this.f80409b.get()) {
            e65.e eVar = function instanceof e65.e ? (e65.e) function : null;
            if (eVar != null) {
                eVar.a(null);
                return;
            }
            return;
        }
        if (this.f80410c.getAndSet(true)) {
            ReentrantReadWriteLock.ReadLock lock = this.f80412e.readLock();
            lock.lock();
            try {
                if (this.f80408a != null) {
                    ICommLibReader iCommLibReader = this.f80408a;
                    kotlin.jvm.internal.o.d(iCommLibReader);
                    function.invoke(iCommLibReader);
                } else {
                    this.f80411d.addLast(function);
                }
                return;
            } finally {
                lock.unlock();
            }
        }
        this.f80411d.addLast(function);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeLaunchConditionForCommLib", "startTask instance(" + hashCode() + ") callbacks.size=" + this.f80411d.size(), null);
        v1 v1Var = new v1(this);
        ICommLibReader iCommLibReader2 = com.tencent.mm.plugin.appbrand.appcache.p7.f71324a;
        if (iCommLibReader2 == null) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            ah0.v.J(null, new u1(v1Var, this, SystemClock.elapsedRealtime()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeLaunchConditionForCommLib", "task(" + hashCode() + ") getLoadedReader != NULL", null);
        v1Var.invoke(iCommLibReader2);
    }
}

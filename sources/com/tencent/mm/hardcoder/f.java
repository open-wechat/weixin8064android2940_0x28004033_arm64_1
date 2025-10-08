package com.tencent.mm.hardcoder;

import com.tencent.mm.hardcoder.HardCoderJNI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes14.dex */
public class f {

    /* renamed from: a */
    public final h f64261a;

    /* renamed from: b */
    public final HardCoderJNI.HCPerfManagerThread f64262b;

    /* renamed from: c */
    public final LinkedBlockingQueue f64263c = new LinkedBlockingQueue();

    public f(HardCoderJNI.HCPerfManagerThread hCPerfManagerThread) {
        h hVar = new h();
        this.f64261a = hVar;
        synchronized (hVar) {
            if (hVar.f64271e == null) {
                Thread thread = new Thread(hVar);
                hVar.f64271e = thread;
                thread.setPriority(5);
                hVar.f64271e.start();
            }
        }
        this.f64262b = hCPerfManagerThread;
        Thread threadNewThread = hCPerfManagerThread.newThread(new c(this, null), "HCPerfManager", 10);
        threadNewThread.start();
        n.c("Hardcoder.HCPerfManager", String.format("HCPerfManager new thread[%s]", threadNewThread));
    }

    public static void a(f fVar, long j16, List list, int i16, int i17, int i18, int[] iArr) {
        fVar.getClass();
        g gVar = new g(j16, new ArrayList(list), i16, i17, i18, iArr);
        h hVar = fVar.f64261a;
        if (hVar.f64270d != null) {
            synchronized (hVar) {
                ((ConcurrentLinkedQueue) hVar.f64270d).add(gVar);
                hVar.notify();
            }
        }
    }

    public static void b(String str) {
        if (str != null) {
            throw new AssertionError(str);
        }
        throw new AssertionError();
    }
}

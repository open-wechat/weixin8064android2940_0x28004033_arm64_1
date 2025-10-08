package com.tencent.mm.sdk.platformtools;

import android.os.Looper;
import android.os.Process;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class p3 implements Runnable, bt4.a {

    /* renamed from: f, reason: collision with root package name */
    public static final Map f182419f = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f182420d;

    /* renamed from: e, reason: collision with root package name */
    public final o3 f182421e;

    public p3(Runnable runnable, o3 o3Var) {
        this.f182420d = runnable;
        this.f182421e = o3Var;
    }

    public static p3 a(Runnable runnable, o3 o3Var) {
        p3 p3Var = new p3(runnable, o3Var);
        ((ConcurrentHashMap) f182419f).put(runnable, p3Var);
        return p3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        yg.f fVarM;
        nh.e1 e1Var = (nh.e1) this.f182421e;
        e1Var.getClass();
        Runnable runnable = this.f182420d;
        String name = runnable.getClass().getName();
        int iHashCode = runnable.hashCode();
        m2.j("Matrix.battery.MMHandlerJiffies", "#onTaskStart: " + name + ", hashcode=" + iHashCode, null);
        nh.g1 g1Var = e1Var.f311239b;
        g1Var.getClass();
        if (Looper.myLooper() != Looper.getMainLooper() && (fVarM = g1Var.m(name, Process.myTid())) != null) {
            ((ConcurrentHashMap) g1Var.f436381c).put(Integer.valueOf(iHashCode), fVarM);
            g1Var.r(Process.myTid(), name, ((Long) fVarM.f436367g.f436542a).longValue());
        }
        Thread threadCurrentThread = Thread.currentThread();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) e1Var.f311238a;
        nh.f1 f1Var = (nh.f1) concurrentHashMap.remove(Integer.valueOf(iHashCode));
        if (f1Var != null) {
            g1Var.f436284a.f423266f.removeCallbacks(f1Var);
            f1Var.f311243d = name;
            f1Var.f311244e = threadCurrentThread;
            f1Var.f311245f = System.currentTimeMillis();
        } else {
            f1Var = new nh.f1(g1Var);
            f1Var.f311243d = name;
            f1Var.f311244e = threadCurrentThread;
            f1Var.f311245f = System.currentTimeMillis();
        }
        concurrentHashMap.put(Integer.valueOf(iHashCode), f1Var);
        g1Var.f436284a.f423266f.postDelayed(f1Var, nh.g1.f311248l);
        runnable.run();
        e1Var.getClass();
        String name2 = runnable.getClass().getName();
        int iHashCode2 = runnable.hashCode();
        m2.j("Matrix.battery.MMHandlerJiffies", "#onTaskFinish: " + name2 + ", hashcode=" + iHashCode2, null);
        nh.g1 g1Var2 = e1Var.f311239b;
        yg.f fVar = (yg.f) ((ConcurrentHashMap) g1Var2.f436381c).remove(Integer.valueOf(iHashCode2));
        if (Looper.myLooper() != Looper.getMainLooper() && fVar != null) {
            yg.f fVarM2 = g1Var2.m(name2, Process.myTid());
            if (fVarM2 != null) {
                fVarM2.f436371k = true;
                g1Var2.u(fVar, fVarM2);
            }
            g1Var2.r(Process.myTid(), "thread_pool@idle", ((Long) (fVarM2 == null ? fVar.f436367g : fVarM2.f436367g).f436542a).longValue());
        }
        nh.f1 f1Var2 = (nh.f1) ((ConcurrentHashMap) e1Var.f311238a).remove(Integer.valueOf(iHashCode2));
        if (f1Var2 != null) {
            g1Var2.f436284a.f423266f.removeCallbacks(f1Var2);
            long jCurrentTimeMillis = System.currentTimeMillis() - f1Var2.f311245f;
            if (jCurrentTimeMillis > nh.g1.f311249m) {
                f1Var2.a(false, jCurrentTimeMillis);
            }
        }
    }
}

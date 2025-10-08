package com.tencent.mm.plugin.appbrand.report.quality;

import android.os.Debug;
import android.util.SparseArray;
import c70.h3;
import com.tencent.mm.plugin.performance.elf.AbstractProcessChecker;

/* loaded from: classes8.dex */
public class l1 {

    /* renamed from: a, reason: collision with root package name */
    public volatile int f83149a;

    /* renamed from: b, reason: collision with root package name */
    public j1 f83150b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f83151c;

    /* renamed from: d, reason: collision with root package name */
    public long f83152d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f83153e;

    public l1(h1 h1Var) {
        SparseArray sparseArray = new SparseArray();
        this.f83153e = sparseArray;
        sparseArray.put(1, new k1(1));
        sparseArray.put(2, new k1(2));
        sparseArray.put(3, new k1(3));
        sparseArray.put(4, new k1(4));
        sparseArray.put(5, new k1(5));
        sparseArray.put(6, new k1(6));
        sparseArray.put(7, new k1(7));
    }

    public final void a() {
        fd.b0 b0Var = fd.b0.INST;
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        fd.a0 a0VarA = fd.b0.a(memoryInfo);
        fd.a0 a0VarH = b0Var.h();
        SparseArray sparseArray = this.f83153e;
        ((k1) sparseArray.get(1)).a(a0VarA.f227805a);
        k1 k1Var = (k1) sparseArray.get(2);
        int i16 = a0VarA.f227811g;
        if (i16 <= 0) {
            i16 = a0VarA.f227807c;
        }
        k1Var.a(i16);
        ((k1) sparseArray.get(3)).a(a0VarA.f227806b);
        ((k1) sparseArray.get(4)).a(a0VarH.f227808d);
        ((k1) sparseArray.get(5)).a(a0VarA.f227812h);
        ((k1) sparseArray.get(6)).a(a0VarA.f227813i);
        if (((h3) bv4.n0.c(h3.class)) != null) {
            ((k1) sparseArray.get(7)).a((int) ((AbstractProcessChecker.f() / 1024) / 1024));
        }
    }

    public final k1 b(int i16) {
        k1 k1Var = (k1) this.f83153e.get(i16);
        if (k1Var != null) {
            return k1Var;
        }
        throw new IllegalStateException(String.format("StatisticsWrapper null, type:%d", Integer.valueOf(i16)));
    }
}

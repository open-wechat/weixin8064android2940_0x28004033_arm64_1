package com.tencent.mm.app;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class a4 {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f50640a = new HashSet(16);

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f50641b = new ArrayList(16);

    /* renamed from: c, reason: collision with root package name */
    public static final vs4.a[] f50642c = {null};

    public static void a(z3 z3Var) {
        Objects.requireNonNull(z3Var);
        Set set = f50640a;
        synchronized (set) {
            ((HashSet) set).add(z3Var);
            f50641b.ensureCapacity(((HashSet) set).size() + 4);
        }
    }

    public static void b(Thread thread, String str, Throwable th6) {
        Set set = f50640a;
        synchronized (set) {
            ArrayList arrayList = f50641b;
            arrayList.addAll(set);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((z3) it.next()).a(thread, str, th6);
                } catch (Throwable unused) {
                }
            }
            f50641b.clear();
        }
    }

    public static void c(String str, long j16) {
        vs4.a aVar;
        vs4.a[] aVarArr = f50642c;
        synchronized (aVarArr) {
            aVar = aVarArr[0];
        }
        if (aVar != null) {
            try {
                boolean[] zArr = {false};
                x3.a(new y3(aVar, str, zArr));
                synchronized (zArr) {
                    zArr[0] = true;
                    while (zArr[0]) {
                        zArr.wait(j16);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}

package com.tencent.mm.xcompat.recyclerview.widget;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class z implements Runnable {

    /* renamed from: h */
    public static final ThreadLocal f201344h = new ThreadLocal();

    /* renamed from: i */
    public static final Comparator f201345i = new w();

    /* renamed from: e */
    public long f201347e;

    /* renamed from: f */
    public long f201348f;

    /* renamed from: d */
    public final ArrayList f201346d = new ArrayList();

    /* renamed from: g */
    public final ArrayList f201349g = new ArrayList();

    public void a(RecyclerView recyclerView, int i16, int i17) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.R1 && !this.f201346d.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f201347e == 0) {
                this.f201347e = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        x xVar = recyclerView.f201041x1;
        xVar.f201308a = i16;
        xVar.f201309b = i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(long r17) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.z.b(long):void");
    }

    public final y1 c(RecyclerView recyclerView, int i16, long j16) {
        boolean z16;
        int iH = recyclerView.f201017i.h();
        int i17 = 0;
        while (true) {
            if (i17 >= iH) {
                z16 = false;
                break;
            }
            y1 y1VarK = RecyclerView.K(recyclerView.f201017i.g(i17));
            if (y1VarK.f201327f == i16 && !y1VarK.l()) {
                z16 = true;
                break;
            }
            i17++;
        }
        if (z16) {
            return null;
        }
        n1 n1Var = recyclerView.f201014f;
        try {
            recyclerView.P();
            y1 y1VarJ = n1Var.j(i16, false, j16);
            if (y1VarJ != null) {
                if (!y1VarJ.j() || y1VarJ.l()) {
                    n1Var.a(y1VarJ, false);
                } else {
                    n1Var.g(y1VarJ.f201325d);
                }
            }
            return y1VarJ;
        } finally {
            recyclerView.Q(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Method method = c4.v.f19481b;
            c4.t.a("RV Prefetch");
            ArrayList arrayList = this.f201346d;
            if (arrayList.isEmpty()) {
                this.f201347e = 0L;
                c4.t.b();
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i16 = 0; i16 < size; i16++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i16);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.f201347e = 0L;
                c4.t.b();
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f201348f);
                this.f201347e = 0L;
                c4.t.b();
            }
        } catch (Throwable th6) {
            this.f201347e = 0L;
            Method method2 = c4.v.f19481b;
            c4.t.b();
            throw th6;
        }
    }
}

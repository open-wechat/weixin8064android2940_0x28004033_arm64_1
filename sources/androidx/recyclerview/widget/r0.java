package androidx.recyclerview.widget;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class r0 implements Runnable {

    /* renamed from: h, reason: collision with root package name */
    public static final ThreadLocal f7894h = new ThreadLocal();

    /* renamed from: i, reason: collision with root package name */
    public static final Comparator f7895i = new o0();

    /* renamed from: e, reason: collision with root package name */
    public long f7897e;

    /* renamed from: f, reason: collision with root package name */
    public long f7898f;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f7896d = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f7899g = new ArrayList();

    public void a(RecyclerView recyclerView, int i16, int i17) {
        if (recyclerView.isAttachedToWindow() && this.f7897e == 0) {
            this.f7897e = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        p0 p0Var = recyclerView.f7591x1;
        p0Var.f7868a = i16;
        p0Var.f7869b = i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(long r17) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.r0.b(long):void");
    }

    public final h3 c(RecyclerView recyclerView, int i16, long j16) {
        boolean z16;
        int iH = recyclerView.f7566h.h();
        int i17 = 0;
        while (true) {
            if (i17 >= iH) {
                z16 = false;
                break;
            }
            h3 h3VarW0 = RecyclerView.w0(recyclerView.f7566h.g(i17));
            if (h3VarW0.mPosition == i16 && !h3VarW0.isInvalid()) {
                z16 = true;
                break;
            }
            i17++;
        }
        if (z16) {
            return null;
        }
        w2 w2Var = recyclerView.f7563e;
        try {
            recyclerView.H0();
            h3 h3VarM = w2Var.m(i16, false, j16);
            if (h3VarM != null) {
                if (!h3VarM.isBound() || h3VarM.isInvalid()) {
                    w2Var.a(h3VarM, false);
                } else {
                    w2Var.i(h3VarM.itemView);
                }
            }
            return h3VarM;
        } finally {
            recyclerView.I0(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Method method = c4.v.f19481b;
            c4.t.a("RV Prefetch");
            ArrayList arrayList = this.f7896d;
            if (arrayList.isEmpty()) {
                this.f7897e = 0L;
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
                this.f7897e = 0L;
                c4.t.b();
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f7898f);
                this.f7897e = 0L;
                c4.t.b();
            }
        } catch (Throwable th6) {
            this.f7897e = 0L;
            Method method2 = c4.v.f19481b;
            c4.t.b();
            throw th6;
        }
    }
}

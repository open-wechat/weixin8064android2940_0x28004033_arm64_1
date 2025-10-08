package com.tencent.mapsdk.internal;

import android.os.SystemClock;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class aa implements ba, op {

    /* renamed from: a, reason: collision with root package name */
    public static final int f30190a = 60;

    /* renamed from: m, reason: collision with root package name */
    private static final int f30191m = 200;

    /* renamed from: d, reason: collision with root package name */
    public a f30194d;

    /* renamed from: f, reason: collision with root package name */
    jp f30196f;

    /* renamed from: g, reason: collision with root package name */
    long f30197g;

    /* renamed from: h, reason: collision with root package name */
    boolean f30198h;

    /* renamed from: i, reason: collision with root package name */
    fq f30199i;

    /* renamed from: j, reason: collision with root package name */
    boolean f30200j;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList<jm> f30192b = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f30193c = new byte[0];

    /* renamed from: k, reason: collision with root package name */
    private ArrayList<jm> f30201k = new ArrayList<>();

    /* renamed from: l, reason: collision with root package name */
    private ArrayList<jm> f30202l = new ArrayList<>();

    /* renamed from: e, reason: collision with root package name */
    public int f30195e = 60;

    public static class a extends Thread {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference<aa> f30203a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f30204b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f30205c;

        public a(aa aaVar) {
            super("tms-act");
            this.f30203a = new WeakReference<>(aaVar);
        }

        public final synchronized void a() {
            this.f30205c = true;
        }

        public final synchronized void b() {
            this.f30205c = false;
        }

        @Override // java.lang.Thread
        public final synchronized void destroy() {
            this.f30204b = false;
            interrupt();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            aa aaVar;
            while (this.f30204b && (aaVar = this.f30203a.get()) != null) {
                if (!this.f30205c) {
                    jp jpVar = aaVar.f30196f;
                    if (jpVar != null) {
                        jpVar.c(jm.G);
                    }
                    if (aaVar.f30198h && SystemClock.elapsedRealtime() - aaVar.f30197g > 50 && !aaVar.f30200j) {
                        aaVar.f30198h = false;
                        LogUtil.b(kx.f31644g, "notify onStable");
                        fq fqVar = aaVar.f30199i;
                        if (fqVar != null) {
                            fqVar.u();
                        }
                    }
                }
                try {
                    synchronized (this) {
                        wait(aaVar.c());
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }

        @Override // java.lang.Thread
        public final synchronized void start() {
            this.f30204b = true;
            super.start();
        }
    }

    public aa(jp jpVar) {
        this.f30196f = jpVar;
        jl.d(c());
    }

    private static /* synthetic */ boolean e(aa aaVar) {
        aaVar.f30198h = false;
        return false;
    }

    private void h() {
        a aVar = this.f30194d;
        if (aVar != null) {
            aVar.destroy();
        }
        a aVar2 = new a(this);
        this.f30194d = aVar2;
        aVar2.start();
    }

    private void i() {
        a aVar = this.f30194d;
        if (aVar != null) {
            aVar.destroy();
        }
    }

    private void j() {
        this.f30195e = 60;
    }

    private int k() {
        return this.f30195e;
    }

    private void l() {
    }

    private void m() {
        jp jpVar = this.f30196f;
        if (jpVar != null) {
            jpVar.c(jm.G);
        }
    }

    public final void a() {
        a aVar = this.f30194d;
        if (aVar != null) {
            aVar.a();
        }
        e();
    }

    @Override // com.tencent.mapsdk.internal.op
    public final void d() {
    }

    public final boolean g() {
        boolean zIsEmpty;
        synchronized (this.f30193c) {
            if (this.f30192b.isEmpty()) {
                return false;
            }
            jm jmVar = this.f30192b.get(0);
            if (jmVar != null && jmVar.a(this.f30196f)) {
                synchronized (this.f30193c) {
                    this.f30192b.remove(jmVar);
                }
            }
            synchronized (this.f30193c) {
                zIsEmpty = this.f30192b.isEmpty();
            }
            return !zIsEmpty;
        }
    }

    public final void b() {
        a aVar = this.f30194d;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final long c() {
        long j16 = 1000 / this.f30195e;
        if (j16 == 0) {
            return 1L;
        }
        return j16;
    }

    public final void e() {
        synchronized (this.f30193c) {
            this.f30202l.clear();
            this.f30201k.clear();
            Iterator<jm> it = this.f30192b.iterator();
            boolean z16 = false;
            while (it.hasNext()) {
                jm next = it.next();
                if (next.D) {
                    this.f30201k.add(next);
                    z16 = true;
                } else {
                    this.f30202l.add(next);
                }
            }
            this.f30192b.clear();
            if (z16) {
                ArrayList<jm> arrayList = this.f30192b;
                this.f30192b = this.f30201k;
                this.f30201k = arrayList;
            }
            if (this.f30202l.size() > 0) {
                Iterator<jm> it5 = this.f30202l.iterator();
                while (it5.hasNext()) {
                    it5.next().b();
                }
            }
        }
    }

    public final boolean f() {
        boolean z16;
        synchronized (this.f30193c) {
            z16 = !this.f30192b.isEmpty();
        }
        return z16;
    }

    private void b(int i16) {
        synchronized (this.f30193c) {
            for (int size = this.f30192b.size() - 1; size >= 0; size--) {
                jm jmVar = this.f30192b.get(size);
                if (jmVar.f31478z == i16) {
                    this.f30192b.remove(size);
                    jmVar.b();
                }
            }
        }
    }

    public final void a(int i16) {
        if (i16 <= 0) {
            return;
        }
        this.f30195e = i16;
    }

    private void a(fq fqVar) {
        this.f30199i = fqVar;
    }

    public final void a(jm jmVar) {
        synchronized (this.f30193c) {
            if (this.f30192b.size() > 200) {
                this.f30192b.clear();
            }
            this.f30192b.add(jmVar);
        }
    }

    private void a(double d16, double d17) {
        synchronized (this.f30193c) {
            while (!this.f30192b.isEmpty()) {
                ArrayList<jm> arrayList = this.f30192b;
                if (arrayList.get(arrayList.size() - 1).f31478z != 3) {
                    break;
                }
                ArrayList<jm> arrayList2 = this.f30192b;
                double[] dArr = arrayList2.remove(arrayList2.size() - 1).A;
                d16 += dArr[0];
                d17 += dArr[1];
            }
            a(new jm(3, new double[]{d16, d17}));
        }
    }

    @Override // com.tencent.mapsdk.internal.ba
    public final void a(v vVar) {
        this.f30198h = true;
        this.f30197g = SystemClock.elapsedRealtime();
    }

    private void a(boolean z16) {
        this.f30200j = z16;
    }

    private static /* synthetic */ void a(aa aaVar) {
        jp jpVar = aaVar.f30196f;
        if (jpVar != null) {
            jpVar.c(jm.G);
        }
    }
}

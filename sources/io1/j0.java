package io1;

import android.os.CancellationSignal;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f271543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f271544e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f271545f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f271546g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f271547h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f271548i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f271549m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f271550n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f271551o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f271552p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f271553q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f271554r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f271555s;

    public j0(Set set, CancellationSignal cancellationSignal, AtomicLong atomicLong, AtomicLong atomicLong2, AtomicLong atomicLong3, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, kotlin.jvm.internal.h0 h0Var3, kotlin.jvm.internal.h0 h0Var4, AtomicInteger atomicInteger, int i16, AtomicLong atomicLong4, AtomicLong atomicLong5) {
        this.f271543d = set;
        this.f271544e = cancellationSignal;
        this.f271545f = atomicLong;
        this.f271546g = atomicLong2;
        this.f271547h = atomicLong3;
        this.f271548i = h0Var;
        this.f271549m = h0Var2;
        this.f271550n = h0Var3;
        this.f271551o = h0Var4;
        this.f271552p = atomicInteger;
        this.f271553q = i16;
        this.f271554r = atomicLong4;
        this.f271555s = atomicLong5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(l0.f271565b, new g0("Media-Convert-Pool"));
        Set set = this.f271543d;
        int size = set.size() / l0.f271565b;
        if (size < 1) {
            size = 1;
        }
        List listL = ph5.n0.L(set, size);
        l0.f271570g = true;
        for (Iterator it = listL.iterator(); it.hasNext(); it = it) {
            executorServiceNewFixedThreadPool.execute(new i0((List) it.next(), this.f271544e, this.f271545f, this.f271546g, this.f271547h, this.f271548i, this.f271549m, this.f271550n, this.f271551o, this.f271552p, this.f271553q, this.f271554r, this.f271555s, executorServiceNewFixedThreadPool));
        }
    }
}

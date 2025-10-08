package fy0;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.animation.Interpolator;
import com.tencent.mm.particles.ConfettiView;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes14.dex */
public class j implements l {
    public float A;
    public Float B;
    public Float C;
    public long D;
    public float E;
    public float F;
    public long G;
    public i H;

    /* renamed from: a, reason: collision with root package name */
    public final Random f234038a;

    /* renamed from: b, reason: collision with root package name */
    public f f234039b;

    /* renamed from: c, reason: collision with root package name */
    public k f234040c;

    /* renamed from: d, reason: collision with root package name */
    public hy0.a f234041d;

    /* renamed from: e, reason: collision with root package name */
    public ConfettiView f234042e;

    /* renamed from: f, reason: collision with root package name */
    public final Queue f234043f;

    /* renamed from: g, reason: collision with root package name */
    public final List f234044g;

    /* renamed from: h, reason: collision with root package name */
    public ValueAnimator f234045h;

    /* renamed from: i, reason: collision with root package name */
    public long f234046i;

    /* renamed from: j, reason: collision with root package name */
    public int f234047j;

    /* renamed from: k, reason: collision with root package name */
    public long f234048k;

    /* renamed from: l, reason: collision with root package name */
    public float f234049l;

    /* renamed from: m, reason: collision with root package name */
    public float f234050m;

    /* renamed from: n, reason: collision with root package name */
    public Interpolator f234051n;

    /* renamed from: o, reason: collision with root package name */
    public Rect f234052o;

    /* renamed from: p, reason: collision with root package name */
    public float f234053p;

    /* renamed from: q, reason: collision with root package name */
    public float f234054q;

    /* renamed from: r, reason: collision with root package name */
    public float f234055r;

    /* renamed from: s, reason: collision with root package name */
    public float f234056s;

    /* renamed from: t, reason: collision with root package name */
    public float f234057t;

    /* renamed from: u, reason: collision with root package name */
    public float f234058u;

    /* renamed from: v, reason: collision with root package name */
    public float f234059v;

    /* renamed from: w, reason: collision with root package name */
    public float f234060w;

    /* renamed from: x, reason: collision with root package name */
    public int f234061x;

    /* renamed from: y, reason: collision with root package name */
    public int f234062y;

    /* renamed from: z, reason: collision with root package name */
    public float f234063z;

    public j(Context context, f fVar, k kVar, hy0.a aVar) {
        ConfettiView confettiViewA = ConfettiView.a(context);
        this.f234038a = new Random();
        this.f234043f = new LinkedList();
        this.f234044g = new ArrayList(300);
        this.G = 0L;
        this.H = null;
        c(fVar, kVar, aVar, confettiViewA);
    }

    public final void a(int i16, long j16) {
        for (int i17 = 0; i17 < i16; i17++) {
            gy0.b bVarA = (gy0.b) ((LinkedList) this.f234043f).poll();
            Random random = this.f234038a;
            if (bVarA == null) {
                bVarA = this.f234039b.a(random);
            }
            k kVar = this.f234040c;
            bVarA.i();
            bVarA.f257006d = j16;
            float fNextFloat = random.nextFloat();
            bVarA.f257007e = kVar.f234064a + ((kVar.f234066c - r5) * fNextFloat);
            float fNextFloat2 = random.nextFloat();
            bVarA.f257008f = kVar.f234065b + ((kVar.f234067d - r5) * fNextFloat2);
            bVarA.f257009g = b(this.f234053p, this.f234054q, random);
            bVarA.f257010h = b(this.f234055r, this.f234056s, random);
            bVarA.f257011i = b(this.f234057t, this.f234058u, random);
            bVarA.f257012j = b(this.f234059v, this.f234060w, random);
            Float fValueOf = null;
            bVarA.f257013k = null;
            bVarA.f257014l = null;
            bVarA.f257017o = b(this.f234061x, this.f234062y, random);
            bVarA.f257018p = b(0.0f, 0.0f, random);
            bVarA.f257019q = b(this.f234063z, this.A, random);
            Float f16 = this.B;
            if (f16 != null) {
                fValueOf = Float.valueOf(b(f16.floatValue(), this.C.floatValue(), random));
            }
            bVarA.f257020r = fValueOf;
            bVarA.f257022t = this.D;
            bVarA.f257023u = this.f234051n;
            bVarA.f257024v = b(this.E, this.F, random);
            bVarA.h(this.f234052o);
            ((ArrayList) this.f234044g).add(bVarA);
        }
    }

    public final float b(float f16, float f17, Random random) {
        return f16 + (f17 * ((random.nextFloat() * 2.0f) - 1.0f));
    }

    public void c(f fVar, k kVar, hy0.a aVar, ConfettiView confettiView) {
        this.f234039b = fVar;
        this.f234040c = kVar;
        this.f234041d = aVar;
        this.f234042e = confettiView;
        confettiView.f68183d = this.f234044g;
        confettiView.addOnAttachStateChangeListener(new g(this));
        this.D = -1L;
        this.f234052o = new Rect(0, 0, aVar.getWidth(), aVar.getHeight());
    }

    public j d() {
        ValueAnimator valueAnimator = this.f234045h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f234046i = 0L;
        Iterator it = ((ArrayList) this.f234044g).iterator();
        while (it.hasNext()) {
            ((LinkedList) this.f234043f).add((gy0.b) it.next());
            it.remove();
        }
        this.f234041d.c(this.f234042e);
        this.f234042e.f68184e = false;
        a(this.f234047j, 0L);
        return this;
    }

    public j e(float f16) {
        this.B = Float.valueOf(f16 / 1000.0f);
        this.C = Float.valueOf(0.0f);
        return this;
    }

    public void f() {
        ValueAnimator duration = ValueAnimator.ofInt(0).setDuration(Database.DictDefaultMatchValue);
        this.f234045h = duration;
        duration.addUpdateListener(new h(this));
        this.f234045h.start();
    }

    public void g() {
        ValueAnimator valueAnimator = this.f234045h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f234041d.b(this.f234042e);
        i iVar = this.H;
        if (iVar != null) {
            md2.a aVar = (md2.a) iVar;
            if (aVar.f303933a == null) {
                aVar.f303933a = new ConcurrentLinkedQueue();
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = aVar.f303933a;
            if (concurrentLinkedQueue != null) {
                boolean z16 = concurrentLinkedQueue.size() <= 50 && !concurrentLinkedQueue.contains(this);
                concurrentLinkedQueue.size();
                if (z16) {
                    concurrentLinkedQueue.add(this);
                }
            }
            ((LinkedList) this.f234043f).clear();
        }
    }

    public final void h(long j16) {
        long j17;
        if (j16 < this.f234048k) {
            if (this.f234046i == 0) {
                this.f234046i = j16;
            } else {
                int iNextFloat = (int) (this.f234038a.nextFloat() * this.f234049l * (j16 - r6));
                if (iNextFloat > 0) {
                    this.f234046i = (long) (this.f234046i + (this.f234050m * iNextFloat));
                    a(iNextFloat, j16);
                }
            }
        }
        Iterator it = ((ArrayList) this.f234044g).iterator();
        while (it.hasNext()) {
            gy0.b bVar = (gy0.b) it.next();
            if (bVar.f257006d == -1) {
                bVar.f257006d = j16;
            }
            long j18 = j16 - bVar.f257006d;
            boolean z16 = j18 >= 0;
            bVar.B = z16;
            if (z16 && !bVar.C) {
                bVar.f257026x = bVar.b(j18, bVar.f257007e, bVar.f257009g, bVar.f257011i, bVar.f257015m, bVar.f257013k);
                bVar.f257027y = bVar.b(j18, bVar.f257008f, bVar.f257010h, bVar.f257012j, bVar.f257016n, bVar.f257014l);
                bVar.f257028z = bVar.b(j18, bVar.f257017o, bVar.f257018p, bVar.f257019q, bVar.f257021s, bVar.f257020r);
                Interpolator interpolator = bVar.f257023u;
                if (interpolator != null) {
                    j17 = j18;
                    bVar.A = (int) (interpolator.getInterpolation(j17 / bVar.f257024v) * 255.0f);
                } else {
                    j17 = j18;
                    bVar.A = 255;
                }
                bVar.C = !bVar.D && ((float) j17) >= bVar.f257024v;
                bVar.f257025w = Math.min(1.0f, j17 / bVar.f257024v);
            }
            if (!(!bVar.C)) {
                it.remove();
                ((LinkedList) this.f234043f).add(bVar);
            }
        }
    }
}

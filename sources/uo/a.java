package uo;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicInteger;
import vo.i;
import xo.m;

/* loaded from: classes14.dex */
public abstract class a {

    /* renamed from: z */
    public static final AtomicInteger f374522z = new AtomicInteger();

    /* renamed from: a */
    public final String f374523a;

    /* renamed from: b */
    public final vo.d f374524b;

    /* renamed from: d */
    public long f374526d;

    /* renamed from: e */
    public xo.h f374527e;

    /* renamed from: f */
    public long f374528f;

    /* renamed from: k */
    public float f374533k;

    /* renamed from: l */
    public int f374534l;

    /* renamed from: m */
    public boolean f374535m;

    /* renamed from: n */
    public Bitmap f374536n;

    /* renamed from: o */
    public Canvas f374537o;

    /* renamed from: p */
    public int f374538p;

    /* renamed from: r */
    public boolean f374540r;

    /* renamed from: s */
    public boolean f374541s;

    /* renamed from: y */
    public Object f374547y;

    /* renamed from: c */
    public final int f374525c = f374522z.incrementAndGet();

    /* renamed from: g */
    public final long f374529g = 2000;

    /* renamed from: i */
    public float f374531i = -1.0f;

    /* renamed from: j */
    public float f374532j = -1.0f;

    /* renamed from: q */
    public final int f374539q = -1;

    /* renamed from: t */
    public boolean f374542t = false;

    /* renamed from: u */
    public float f374543u = -1.0f;

    /* renamed from: v */
    public float f374544v = -1.0f;

    /* renamed from: w */
    public volatile boolean f374545w = true;

    /* renamed from: x */
    public volatile boolean f374546x = true;

    /* renamed from: h */
    public final PriorityQueue f374530h = new PriorityQueue();

    public a(vo.d dVar) {
        this.f374523a = "";
        this.f374524b = dVar;
        this.f374523a = dVar.f385238i + "_BaseDanmaku";
        try {
            dVar.c(c());
        } catch (Exception unused) {
            if (to.c.f366056b) {
                throw new RuntimeException("IDanmakuUIConfig should been provided by IDanmakuUIConfigCreator in DanmakuContext");
            }
        }
        i();
    }

    public abstract float[] a(long j16);

    public int b() {
        return vo.d.d().f385250j;
    }

    public abstract int c();

    public boolean d(long j16) {
        long j17 = this.f374526d;
        return j17 > 0 && j16 - j17 >= this.f374527e.f425674a;
    }

    public boolean e() {
        return this.f374531i >= 0.0f && this.f374532j >= 0.0f && !this.f374545w;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Object obj2 = this.f374547y;
        Object obj3 = ((a) obj).f374547y;
        return obj2 != null ? obj2.equals(obj3) : obj3 == null;
    }

    public boolean f(long j16) {
        return !this.f374541s && j16 - this.f374528f >= this.f374527e.f425674a;
    }

    public xo.d g(m mVar) {
        return new xo.d(-1);
    }

    public final void h(long j16, long j17) {
        if (this.f374540r) {
            this.f374526d += j16;
        }
        f fVar = (f) this;
        fVar.A = fVar.j(j17);
        PriorityQueue priorityQueue = this.f374530h;
        if (priorityQueue.isEmpty()) {
            return;
        }
        Iterator it = priorityQueue.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
    }

    public int hashCode() {
        Object obj = this.f374547y;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public void i() {
        i iVarD = vo.d.d();
        this.f374533k = iVarD.f385247g;
        this.f374535m = iVarD.f385249i;
        this.f374530h.clear();
        this.f374531i = -1.0f;
        this.f374532j = -1.0f;
        this.f374534l = 0;
        this.f374536n = null;
        this.f374538p = 0;
        this.f374540r = false;
        this.f374542t = false;
        this.f374545w = true;
        this.f374546x = true;
        this.f374543u = -1.0f;
        this.f374544v = -1.0f;
        this.f374527e = new xo.h(vo.d.d().f385241a);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("BaseDanmaku");
        sb6.append(this.f374525c);
        sb6.append("[left:");
        f fVar = (f) this;
        sb6.append(fVar.A);
        sb6.append(",top:");
        sb6.append(fVar.B);
        sb6.append(",right:");
        sb6.append(fVar.A + fVar.f374531i);
        sb6.append(",bottom:");
        sb6.append(fVar.B + fVar.f374532j);
        sb6.append(", time:");
        sb6.append(this.f374528f);
        sb6.append(", mFirstDrawTime:");
        sb6.append(this.f374526d);
        sb6.append(", mData=");
        sb6.append(String.valueOf(this.f374547y));
        sb6.append("mType=");
        sb6.append(c());
        sb6.append("]");
        return sb6.toString();
    }
}

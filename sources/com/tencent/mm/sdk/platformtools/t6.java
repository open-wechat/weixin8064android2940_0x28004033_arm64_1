package com.tencent.mm.sdk.platformtools;

import android.os.Looper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class t6 {

    /* renamed from: a, reason: collision with root package name */
    public final u2 f182507a;

    /* renamed from: c, reason: collision with root package name */
    public final s6 f182509c;

    /* renamed from: d, reason: collision with root package name */
    public final e4 f182510d;

    /* renamed from: e, reason: collision with root package name */
    public final e4 f182511e;

    /* renamed from: f, reason: collision with root package name */
    public final long f182512f;

    /* renamed from: g, reason: collision with root package name */
    public final long f182513g;

    /* renamed from: h, reason: collision with root package name */
    public final long f182514h;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f182508b = new LinkedHashMap();

    /* renamed from: i, reason: collision with root package name */
    public boolean f182515i = true;

    /* renamed from: j, reason: collision with root package name */
    public volatile boolean f182516j = false;

    public t6(s6 s6Var, Looper looper, int i16, int i17, long j16, long j17) {
        if (s6Var == null) {
            throw new IllegalArgumentException("arg appender can not be null!");
        }
        if (looper == null) {
            throw new IllegalArgumentException("arg looper can not be null!");
        }
        if (i16 <= 0) {
            throw new IllegalArgumentException("arg size can not be <= 0!");
        }
        this.f182509c = s6Var;
        this.f182507a = new u2(i16);
        this.f182512f = i17 > 0 ? i17 : 40L;
        this.f182513g = j16 <= 0 ? 60000L : j16;
        this.f182514h = j17 <= 0 ? 60000L : j17;
        this.f182510d = new e4(looper, (d4) new o6(this), false);
        this.f182511e = new e4("RWCache_timeoutChecker", (d4) new p6(this), false);
    }

    public void a(boolean z16) {
        m2.j("MicroMsg.RWCache", "summer appendAll force: " + z16 + " tid: " + Thread.currentThread().getId() + " holderMap size: " + this.f182508b.size(), null);
        synchronized (this) {
            this.f182515i = true;
            if (this.f182508b.isEmpty()) {
                return;
            }
            if (this.f182509c.s()) {
                Iterator it = this.f182508b.entrySet().iterator();
                if (z16) {
                    while (it.hasNext()) {
                        this.f182509c.U(this, (r6) ((Map.Entry) it.next()).getValue());
                        it.remove();
                    }
                } else {
                    this.f182516j = false;
                    e4 e4Var = this.f182511e;
                    long j16 = this.f182514h;
                    e4Var.c(j16, j16);
                    while (!this.f182516j && it.hasNext()) {
                        this.f182509c.U(this, (r6) ((Map.Entry) it.next()).getValue());
                        it.remove();
                    }
                    if (this.f182516j) {
                        m2.j("MicroMsg.RWCache", "summer appendAll timeout size[%d] hasNext[%b] end", Integer.valueOf(this.f182508b.size()), Boolean.valueOf(it.hasNext()));
                    }
                    this.f182511e.d();
                }
                this.f182509c.q();
            }
        }
    }

    public Object b(Object obj) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        u2 u2Var = this.f182507a;
        q6 q6Var = (q6) u2Var.get(obj);
        if (q6Var != null) {
            return q6Var.f182450a;
        }
        u2Var.put(obj, new q6(null));
        return null;
    }

    public boolean c(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        q6 q6Var = (q6) this.f182507a.get(obj);
        q6 q6Var2 = new q6(obj2);
        if (q6Var2.equals(q6Var)) {
            return false;
        }
        this.f182507a.put(obj, q6Var2);
        r6 r6Var = new r6();
        r6Var.f182475b = obj;
        r6Var.f182476c = obj2;
        r6Var.f182474a = obj2 == null ? 2 : 1;
        synchronized (this) {
            this.f182508b.put(obj, r6Var);
            if (this.f182515i && this.f182508b.size() > this.f182512f) {
                this.f182510d.c(0L, 0L);
                this.f182515i = false;
            } else if (this.f182510d.e()) {
                e4 e4Var = this.f182510d;
                long j16 = this.f182513g;
                e4Var.c(j16, j16);
            }
        }
        return true;
    }
}

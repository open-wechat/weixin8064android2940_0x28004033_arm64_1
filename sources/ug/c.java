package ug;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.o;
import nh.d;
import oh5.g;
import oh5.h;
import oh5.i;
import wg.u;
import yg.c1;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final g f372743d = h.b(i.f319903d, a.f372741d);

    /* renamed from: a, reason: collision with root package name */
    public final String f372744a;

    /* renamed from: b, reason: collision with root package name */
    public final int f372745b;

    /* renamed from: c, reason: collision with root package name */
    public c1 f372746c;

    public c(String module) {
        o.g(module, "module");
        this.f372744a = module;
        int andIncrement = ((AtomicInteger) f372743d.getValue()).getAndIncrement();
        this.f372745b = andIncrement;
        m2.j("FinderPowerProfiler", "new: " + module + '@' + andIncrement, null);
    }

    public final void a() {
        StringBuilder sb6 = new StringBuilder("cancel: ");
        sb6.append(this.f372744a);
        sb6.append('@');
        sb6.append(this.f372745b);
        sb6.append(", hashcode=");
        c1 c1Var = this.f372746c;
        sb6.append(c1Var != null ? Integer.valueOf(c1Var.hashCode()) : null);
        m2.j("FinderPowerProfiler", sb6.toString(), null);
        if (d.e() != null) {
            synchronized (this) {
                c1 c1Var2 = this.f372746c;
                if (c1Var2 != null) {
                    c1Var2.a();
                }
            }
        }
    }

    public final void b() {
        StringBuilder sb6 = new StringBuilder("clear: ");
        sb6.append(this.f372744a);
        sb6.append('@');
        sb6.append(this.f372745b);
        sb6.append(", hashcode=");
        c1 c1Var = this.f372746c;
        sb6.append(c1Var != null ? Integer.valueOf(c1Var.hashCode()) : null);
        m2.j("FinderPowerProfiler", sb6.toString(), null);
        if (d.e() != null) {
            synchronized (this) {
                c1 c1Var2 = this.f372746c;
                if (c1Var2 != null) {
                    c1Var2.b();
                }
            }
        }
    }

    public final c1 c() {
        StringBuilder sb6 = new StringBuilder("finish: ");
        sb6.append(this.f372744a);
        sb6.append('@');
        sb6.append(this.f372745b);
        sb6.append(", hashcode=");
        c1 c1Var = this.f372746c;
        c1 c1Var2 = null;
        sb6.append(c1Var != null ? Integer.valueOf(c1Var.hashCode()) : null);
        m2.j("FinderPowerProfiler", sb6.toString(), null);
        if (d.e() == null) {
            return null;
        }
        synchronized (this) {
            c1 c1Var3 = this.f372746c;
            if (c1Var3 != null) {
                c1Var3.l();
                c1Var2 = c1Var3;
            }
        }
        return c1Var2;
    }

    public final void d() {
        m2.j("FinderPowerProfiler", "start: " + this.f372744a + '@' + this.f372745b, null);
        if (d.e() != null) {
            synchronized (this) {
                u uVarE = d.e();
                c1 c1Var = uVarE != null ? new b(this, uVarE.f391888h).f311236a : null;
                this.f372746c = c1Var;
                if (c1Var != null) {
                    c1Var.I();
                }
                StringBuilder sb6 = new StringBuilder("startCompositors: ");
                sb6.append(this.f372744a);
                sb6.append('@');
                sb6.append(this.f372745b);
                sb6.append(", hashcode=");
                c1 c1Var2 = this.f372746c;
                sb6.append(c1Var2 != null ? Integer.valueOf(c1Var2.hashCode()) : null);
                m2.j("FinderPowerProfiler", sb6.toString(), null);
            }
        }
    }
}

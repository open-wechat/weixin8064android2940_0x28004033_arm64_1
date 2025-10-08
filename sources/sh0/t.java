package sh0;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.List;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import lc0.a0;
import ri0.g0;
import ri0.h0;
import ri0.j0;
import tw4.u7;
import wm4.e1;
import wm4.f1;
import wm4.h1;
import wm4.t0;
import wm4.u0;
import wm4.v0;

/* loaded from: classes13.dex */
public final class t implements f {

    /* renamed from: a, reason: collision with root package name */
    public final h f356116a;

    /* renamed from: b, reason: collision with root package name */
    public final j0 f356117b;

    /* renamed from: c, reason: collision with root package name */
    public final v0 f356118c;

    /* renamed from: d, reason: collision with root package name */
    public final t0 f356119d;

    /* renamed from: e, reason: collision with root package name */
    public final u0 f356120e;

    /* renamed from: f, reason: collision with root package name */
    public int f356121f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f356122g;

    /* renamed from: h, reason: collision with root package name */
    public final x0 f356123h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f356124i;

    /* renamed from: j, reason: collision with root package name */
    public int f356125j;

    public t(h liveCore, j0 renderManager) {
        kotlin.jvm.internal.o.g(liveCore, "liveCore");
        kotlin.jvm.internal.o.g(renderManager, "renderManager");
        this.f356116a = liveCore;
        this.f356117b = renderManager;
        ((kc0.k) ((a0) n0.c(a0.class))).getClass();
        this.f356118c = new h1();
        ((kc0.k) ((a0) n0.c(a0.class))).getClass();
        this.f356119d = new e1();
        ((kc0.k) ((a0) n0.c(a0.class))).getClass();
        this.f356120e = new f1();
        this.f356123h = y0.b();
        b();
    }

    public final void b() {
        j0 j0Var = this.f356117b;
        j0Var.getClass();
        v0 effect = this.f356118c;
        kotlin.jvm.internal.o.g(effect, "effect");
        j0Var.t(new ri0.l(j0Var, effect));
    }

    public vh0.p c() {
        return ((ei0.v0) this.f356116a).D;
    }

    public void d(List res) {
        kotlin.jvm.internal.o.g(res, "res");
        t0 effect = this.f356119d;
        j0 j0Var = this.f356117b;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(effect, "effect");
        j0Var.t(new ri0.g(j0Var, effect));
        j0Var.t(new m(this, res));
    }

    public void e(int i16, boolean z16, boolean z17) {
        if (!((h1) this.f356118c).f393775j && this.f356122g != z16 && z17) {
            if (z16) {
                Context context = a3.f181960a;
                u7.m(context, context.getResources().getString(R.string.d7c));
            } else {
                Context context2 = a3.f181960a;
                u7.m(context2, context2.getResources().getString(R.string.d7d));
            }
        }
        this.f356122g = z16;
        if (!z16) {
            this.f356121f = i16;
        }
        b();
        this.f356125j = i16;
        boolean z18 = this.f356124i;
        j0 j0Var = this.f356117b;
        if (z18) {
            j0Var.t(new o(this));
        } else {
            j0Var.t(new p(this, i16));
        }
    }

    public void f(int i16, int i17) {
        b();
        this.f356117b.t(new q(this, i16, i17));
    }

    public void g(String str, String str2) {
        b();
        this.f356117b.t(new r(this, str, str2));
    }

    public void h(List res) {
        kotlin.jvm.internal.o.g(res, "res");
        u0 effect = this.f356120e;
        j0 j0Var = this.f356117b;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(effect, "effect");
        j0Var.t(new ri0.n(j0Var, effect));
        j0Var.t(new s(this, res));
    }

    public void i(int i16) {
        j0 j0Var = this.f356117b;
        j0Var.getClass();
        j0Var.t(new h0(j0Var, i16));
    }

    public void j(boolean z16) {
        j0 j0Var = this.f356117b;
        j0Var.getClass();
        j0Var.t(new g0(j0Var, z16));
    }
}

package sg1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;

/* loaded from: classes9.dex */
public final class x1 {

    /* renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f355975a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.p f355976b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f355977c;

    /* renamed from: d, reason: collision with root package name */
    public q2 f355978d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f355979e;

    public x1(kotlinx.coroutines.x0 scope, di5.p block) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(block, "block");
        this.f355975a = scope;
        this.f355976b = block;
        this.f355977c = new Object();
    }

    public final void a() {
        synchronized (this.f355977c) {
            q2 q2Var = this.f355978d;
            boolean z16 = false;
            if (q2Var != null && q2Var.a()) {
                z16 = true;
            }
            if (z16) {
                this.f355979e = true;
            } else {
                b();
            }
        }
    }

    public final void b() {
        kotlinx.coroutines.x0 x0Var = this.f355975a;
        if (kotlinx.coroutines.y0.h(x0Var)) {
            q2 q2VarD = kotlinx.coroutines.l.d(this.f355975a, null, kotlinx.coroutines.z0.LAZY, new w1(this, null), 1, null);
            ((b3) q2VarD).c0();
            this.f355978d = q2VarD;
            return;
        }
        String str = "scope is cancelled. scope=" + x0Var + ", block=" + this.f355976b;
        int i16 = uk.b.f373543a;
        m2.e("MM.Mig.ThrottleCoroutine", str, null);
    }
}

package y62;

import kotlin.Result;

/* loaded from: classes3.dex */
public final class k1 implements wm4.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f431070a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m1 f431071b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f431072c;

    public k1(kotlin.jvm.internal.c0 c0Var, m1 m1Var, kotlinx.coroutines.q qVar) {
        this.f431070a = c0Var;
        this.f431071b = m1Var;
        this.f431072c = qVar;
    }

    public void a() {
        kotlin.jvm.internal.c0 c0Var = this.f431070a;
        if (c0Var.f292771d) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f431071b.f431229m, hashCode() + ", animEnd", null);
        c0Var.f292771d = true;
        this.f431072c.resumeWith(Result.m311constructorimpl("f"));
    }
}

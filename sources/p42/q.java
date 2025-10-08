package p42;

import android.os.SystemClock;

/* loaded from: classes3.dex */
public final class q implements oj0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f324325a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f324326b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f324327c;

    public q(kotlin.jvm.internal.g0 g0Var, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.g0 g0Var2) {
        this.f324325a = g0Var;
        this.f324326b = h0Var;
        this.f324327c = g0Var2;
    }

    @Override // oj0.c
    public void a(sj0.a aVar, mj0.n nVar, rj0.e eVar) {
        this.f324327c.f292780d = SystemClock.elapsedRealtime();
    }

    @Override // oj0.c
    public void b(sj0.a aVar, mj0.n nVar) {
        this.f324325a.f292780d = SystemClock.elapsedRealtime();
        String string = aVar != null ? aVar.f356742a.toString() : null;
        if (string == null) {
            string = "";
        }
        this.f324326b.f292782d = string;
    }
}

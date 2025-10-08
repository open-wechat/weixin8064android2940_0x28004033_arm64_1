package b32;

import android.content.Context;
import pp2.m4;
import pp2.m9;

/* loaded from: classes2.dex */
public final class f0 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lf0.g f11549a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f11550b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m4 f11551c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f11552d;

    public f0(lf0.g gVar, Context context, m4 m4Var, di5.l lVar) {
        this.f11549a = gVar;
        this.f11550b = context;
        this.f11551c = m4Var;
        this.f11552d = lVar;
    }

    @Override // i90.t0
    public void a() {
    }

    @Override // i90.t0
    public void onSuccess() {
        a1 a1Var = a1.f11528a;
        lf0.g extInfo = this.f11549a;
        kotlin.jvm.internal.o.f(extInfo, "$extInfo");
        m9.b(a1Var, extInfo, this.f11550b, this.f11551c, null, false, null, this.f11552d, 56, null);
    }
}

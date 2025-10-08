package b32;

import android.content.Context;
import pp2.m4;
import pp2.m9;

/* loaded from: classes2.dex */
public final class i0 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lf0.g f11561a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f11562b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m4 f11563c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f11564d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m4 f11565e;

    public i0(lf0.g gVar, Context context, m4 m4Var, String str, m4 m4Var2) {
        this.f11561a = gVar;
        this.f11562b = context;
        this.f11563c = m4Var;
        this.f11564d = str;
        this.f11565e = m4Var2;
    }

    @Override // i90.t0
    public void a() {
    }

    @Override // i90.t0
    public void onSuccess() {
        a1 a1Var = a1.f11528a;
        lf0.g extInfo = this.f11561a;
        kotlin.jvm.internal.o.f(extInfo, "$extInfo");
        Context context = this.f11562b;
        m4 m4Var = this.f11563c;
        String appid = this.f11564d;
        kotlin.jvm.internal.o.f(appid, "$appid");
        m9.b(a1Var, extInfo, context, m4Var, appid, true, this.f11565e, null, 64, null);
    }
}

package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f77175a;

    /* renamed from: b, reason: collision with root package name */
    public final int f77176b;

    /* renamed from: c, reason: collision with root package name */
    public final int f77177c;

    /* renamed from: d, reason: collision with root package name */
    public final int f77178d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f77179e;

    /* renamed from: f, reason: collision with root package name */
    public final int f77180f;

    /* renamed from: g, reason: collision with root package name */
    public final int f77181g;

    public r0(com.tencent.mm.plugin.appbrand.jsapi.l mComponent, int i16, int i17, int i18, boolean z16, int i19, int i26) {
        kotlin.jvm.internal.o.g(mComponent, "mComponent");
        this.f77175a = mComponent;
        this.f77176b = i16;
        this.f77177c = i17;
        this.f77178d = i18;
        this.f77179e = z16;
        this.f77180f = Math.min(Math.max(i19, 1), 60);
        this.f77181g = Math.min(Math.max(i26, 1), 9);
    }

    public static final ma5.g a(r0 r0Var) {
        r0Var.getClass();
        ma5.g gVarS = ma5.h.a().s(new b0(r0Var)).s(new d0(r0Var));
        kotlin.jvm.internal.o.f(gVarS, "$ui(...)");
        return gVarS;
    }

    public static final ma5.g b(r0 r0Var) {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = r0Var.f77175a;
        if (!(x8.w(lVar.getContext()) > 200)) {
            co.a.makeText(lVar.getContext(), lVar.getContext().getString(R.string.f46053kb), 1).show();
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f292771d = true;
        ma5.g gVarS = ma5.h.a().s(new e0(c0Var, r0Var));
        gVarS.H(new f0(r0Var, c0Var));
        ma5.g gVarS2 = gVarS.s(new i0(r0Var));
        kotlin.jvm.internal.o.f(gVarS2, "$ui(...)");
        return gVarS2;
    }
}

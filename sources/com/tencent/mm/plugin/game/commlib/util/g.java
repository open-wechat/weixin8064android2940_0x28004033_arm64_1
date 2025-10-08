package com.tencent.mm.plugin.game.commlib.util;

import android.util.Base64;
import kotlin.jvm.internal.o;
import rg0.j1;
import ue.s;
import vv2.p1;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static final e f130999b = new e(null);

    /* renamed from: c, reason: collision with root package name */
    public static final s f131000c = new s("", "gameSessionId");

    /* renamed from: d, reason: collision with root package name */
    public static final s f131001d = new s(0L, "gameSessionTimeStamp");

    /* renamed from: e, reason: collision with root package name */
    public static volatile g f131002e;

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f131003a;

    public g(kotlin.jvm.internal.i iVar) {
        oh5.g gVarA = oh5.h.a(f.f130998d);
        this.f131003a = gVarA;
        p1 p1Var = new p1();
        p1Var.f386672d = j1.a() ? j1.b().h() : ((Number) ((oh5.n) gVarA).getValue()).intValue();
        e eVar = f130999b;
        p1Var.f386673e = eVar.b();
        String strEncodeToString = Base64.encodeToString(p1Var.toByteArray(), 2);
        o.f(strEncodeToString, "encodeToString(...)");
        f131000c.c(eVar, e.f130997a[0], strEncodeToString);
    }
}

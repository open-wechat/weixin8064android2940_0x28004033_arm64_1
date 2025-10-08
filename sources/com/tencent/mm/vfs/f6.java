package com.tencent.mm.vfs;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes5.dex */
public final class f6 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f199611a;

    /* renamed from: b, reason: collision with root package name */
    public String f199612b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f199613c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f199614d;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f199615e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f199616f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f199617g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f199618h;

    /* renamed from: i, reason: collision with root package name */
    public int f199619i;

    /* renamed from: j, reason: collision with root package name */
    public di5.l f199620j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f199621k;

    /* renamed from: l, reason: collision with root package name */
    public List f199622l;

    /* renamed from: m, reason: collision with root package name */
    public int f199623m;

    /* renamed from: n, reason: collision with root package name */
    public final HashSet f199624n;

    /* renamed from: o, reason: collision with root package name */
    public u f199625o;

    public f6(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f199611a = name;
        this.f199612b = name;
        this.f199621k = new HashMap();
        this.f199622l = ph5.p0.f327427d;
        this.f199624n = new HashSet();
    }

    public static /* synthetic */ void f(f6 f6Var, long j16, di5.l lVar, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            lVar = d6.f199586d;
        }
        f6Var.e(j16, lVar);
    }

    public static void g(f6 f6Var, long j16, long j17, di5.l setup, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            setup = e6.f199596d;
        }
        f6Var.getClass();
        kotlin.jvm.internal.o.g(setup, "setup");
        i3 i3Var = new i3(j16, true);
        i3Var.f199681d = j17;
        setup.invoke(i3Var);
        f6Var.i(i3Var.b());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.vfs.c6 b() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.f6.b():com.tencent.mm.vfs.c6");
    }

    public final void c(long j16) {
        i(new m1(j16));
    }

    public final void d(int... flagList) {
        kotlin.jvm.internal.o.g(flagList, "flagList");
        int i16 = 0;
        for (int i17 : flagList) {
            i16 |= i17;
        }
        this.f199613c = a(i16, 8);
        this.f199614d = a(i16, 1);
        this.f199618h = a(i16, 4);
        this.f199619i = i16;
    }

    public final void e(long j16, di5.l setup) {
        kotlin.jvm.internal.o.g(setup, "setup");
        i3 i3Var = new i3(j16, false);
        setup.invoke(i3Var);
        i(i3Var.b());
    }

    public final void h() {
        i(new m4());
    }

    public final void i(u uVar) {
        if (this.f199625o == null) {
            this.f199625o = uVar;
            return;
        }
        throw new IllegalArgumentException("Clean policy can be set only once for \"" + this.f199611a + '\"');
    }

    public final void j(String v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        this.f199622l = ph5.b0.c(v16);
    }
}

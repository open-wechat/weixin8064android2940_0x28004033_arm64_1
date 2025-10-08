package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes7.dex */
public final class k7 {

    /* renamed from: a, reason: collision with root package name */
    public final e64.b0 f164107a;

    /* renamed from: b, reason: collision with root package name */
    public String f164108b;

    /* renamed from: c, reason: collision with root package name */
    public String f164109c;

    /* renamed from: d, reason: collision with root package name */
    public int f164110d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f164111e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f164112f;

    /* renamed from: g, reason: collision with root package name */
    public long f164113g;

    /* renamed from: h, reason: collision with root package name */
    public long f164114h;

    /* renamed from: i, reason: collision with root package name */
    public String f164115i;

    /* renamed from: j, reason: collision with root package name */
    public long f164116j;

    public k7(e64.b0 curTextStatusExtInfo) {
        kotlin.jvm.internal.o.g(curTextStatusExtInfo, "curTextStatusExtInfo");
        this.f164107a = curTextStatusExtInfo;
        this.f164112f = true;
        this.f164115i = "";
    }

    public final void a(Context context) {
        e64.h2 h2Var;
        int i16 = this.f164110d;
        if (i16 == 2) {
            e64.h2 h2Var2 = (e64.h2) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 8, e64.h2.class);
            if (h2Var2 != null) {
                h2Var2.f219134p = this.f164113g * 1000;
                h2Var2.f219137q = this.f164116j;
                h2Var2.S = (int) this.f164114h;
                h2Var2.T = this.f164115i;
                return;
            }
            return;
        }
        if (i16 != 1 || (h2Var = (e64.h2) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 8, e64.h2.class)) == null) {
            return;
        }
        h2Var.f219134p = 0L;
        h2Var.f219137q = this.f164116j;
        h2Var.S = (int) this.f164114h;
        h2Var.T = this.f164115i;
    }

    public final void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "media reset: ", null);
        this.f164108b = null;
        this.f164109c = null;
        this.f164110d = 0;
        this.f164111e = false;
        this.f164112f = true;
        this.f164113g = 0L;
        this.f164114h = 0L;
        this.f164115i = "";
        this.f164116j = 0L;
    }

    public final void c(s44.d1 d1Var, String str, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        b();
        if (d1Var != null) {
            String str2 = d1Var.f218981e;
            if (!(str2 == null || wk5.n0.K(str2))) {
                int i16 = d1Var.f218980d.f219017f;
                if (i16 == 1) {
                    this.f164110d = 1;
                    if (!TextUtils.isEmpty(str)) {
                        String strA = d64.l.f208437a.a(str);
                        this.f164108b = strA;
                        this.f164109c = strA;
                    }
                    this.f164112f = false;
                } else if (i16 == 2) {
                    this.f164110d = 2;
                    this.f164108b = str;
                    if (str != null) {
                        e80.x0 x0VarAa = ((d80.f2) ((e80.y0) bv4.n0.c(e80.y0.class))).aa(str);
                        this.f164113g = (x0VarAa != null ? x0VarAa.f219713d : 0L) / 1000;
                    }
                    this.f164112f = false;
                    this.f164111e = true;
                }
            }
        }
        long jL = com.tencent.mm.vfs.w6.l(this.f164108b);
        this.f164116j = jL;
        this.f164114h = jL;
        this.f164115i = rj.k.e(this.f164108b);
        a(context);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "[updateFromSetStatusParam] media oriLen:" + this.f164114h + " finalLen:" + this.f164116j + " type:" + this.f164110d + ", useDefaultBackground:" + this.f164112f, null);
    }
}

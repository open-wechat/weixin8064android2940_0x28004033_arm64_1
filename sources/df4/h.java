package df4;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class h extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public final af4.n f210972d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.j0 f210973e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.j0 f210974f;

    /* renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.j0 f210975g;

    /* renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.j0 f210976h;

    /* renamed from: i, reason: collision with root package name */
    public bf4.g f210977i;

    /* renamed from: m, reason: collision with root package name */
    public int f210978m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f210979n;

    /* renamed from: o, reason: collision with root package name */
    public int f210980o;

    /* renamed from: p, reason: collision with root package name */
    public String f210981p;

    /* renamed from: q, reason: collision with root package name */
    public String f210982q;

    public h(af4.n mParams) {
        kotlin.jvm.internal.o.g(mParams, "mParams");
        this.f210972d = mParams;
        this.f210973e = new androidx.lifecycle.j0();
        this.f210974f = new androidx.lifecycle.j0();
        this.f210975g = new androidx.lifecycle.j0();
        this.f210976h = new androidx.lifecycle.j0();
        this.f210980o = -1;
    }

    public final void A3(int i16, int i17, int i18, String str) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[7];
        objArr[0] = Integer.valueOf(this.f210980o);
        String str2 = this.f210981p;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("mSceneSessionID");
            throw null;
        }
        objArr[1] = str2;
        String str3 = this.f210982q;
        if (str3 == null) {
            kotlin.jvm.internal.o.o("mSessionid");
            throw null;
        }
        objArr[2] = str3;
        objArr[3] = Integer.valueOf(i16);
        objArr[4] = Integer.valueOf(i17);
        objArr[5] = Integer.valueOf(i18);
        objArr[6] = str;
        g0Var.c(22129, objArr);
    }

    public final void B3(int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(this.f210980o);
        String str = this.f210981p;
        if (str == null) {
            kotlin.jvm.internal.o.o("mSceneSessionID");
            throw null;
        }
        objArr[1] = str;
        String str2 = this.f210982q;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("mSessionid");
            throw null;
        }
        objArr[2] = str2;
        objArr[3] = Integer.valueOf(i16);
        g0Var.c(21651, objArr);
    }

    public final void C3() {
        m2.j("MicroMsg.RechargeProductsDialogViewModel", "resetCacheValue:", null);
        ff4.a.a(this.f210973e, null);
        ff4.a.a(this.f210975g, null);
    }
}

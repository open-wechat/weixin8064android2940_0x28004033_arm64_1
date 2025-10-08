package uk2;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import md2.k4;

/* loaded from: classes3.dex */
public final class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f373717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f373718e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f373719f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f373720g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f373721h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f373722i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ HalfScreenConfig.CustomSubjectInfo f373723m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ i2 f373724n;

    public h2(Context context, String str, String str2, String str3, int i16, boolean z16, HalfScreenConfig.CustomSubjectInfo customSubjectInfo, i2 i2Var) {
        this.f373717d = context;
        this.f373718e = str;
        this.f373719f = str2;
        this.f373720g = str3;
        this.f373721h = i16;
        this.f373722i = z16;
        this.f373723m = customSubjectInfo;
        this.f373724n = i2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j11.w0 w0Var = new j11.w0();
        boolean z16 = this.f373722i;
        HalfScreenConfig.CustomSubjectInfo customSubjectInfo = this.f373723m;
        String str = this.f373718e;
        w0Var.f275952b = str;
        w0Var.f275960f = this.f373719f;
        w0Var.f275967k = k4.f304092a.A1() ? 1176 : 1177;
        w0Var.f275968l = this.f373720g;
        w0Var.G = new HalfScreenConfig(true, 0, this.f373721h == 0 ? h21.z1.f258424d : h21.z1.f258425e, false, null, false, null, z16 ? h21.a2.f258101e : h21.a2.f258102f, false, z16, null, null, false, false, null, false, 0, null, 0, 0, 0, false, false, false, null, false, customSubjectInfo, 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -67109510, 2047, null);
        kotlin.jvm.internal.o.d(str);
        i2 i2Var = this.f373724n;
        String str2 = i2Var.f373749b;
        Context context = this.f373717d;
        w0Var.f275971o = new i2(context, str, str2, i2Var.f373750c);
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(context, w0Var);
    }
}

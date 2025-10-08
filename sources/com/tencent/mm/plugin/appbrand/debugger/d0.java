package com.tencent.mm.plugin.appbrand.debugger;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.launching.a5;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f73297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f73298e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f73299f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f73300g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f73301h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j11.w0 f73302i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f73303m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f73304n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f73305o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f73306p;

    public d0(c0 c0Var, int i16, String str, String str2, String str3, String str4, j11.w0 w0Var, String str5, String str6, int i17, boolean z16) {
        this.f73297d = i16;
        this.f73298e = str;
        this.f73299f = str2;
        this.f73300g = str3;
        this.f73301h = str4;
        this.f73302i = w0Var;
        this.f73303m = str5;
        this.f73304n = str6;
        this.f73305o = i17;
        this.f73306p = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f73297d;
        if (com.tencent.mm.plugin.appbrand.appcache.g0.a(i16) && !TextUtils.isEmpty(this.f73298e) && !TextUtils.isEmpty(this.f73299f)) {
            h9.ga().k(this.f73300g, this.f73297d, this.f73298e, this.f73299f, 0L, 0L);
        }
        boolean zA = com.tencent.mm.plugin.appbrand.appcache.g0.a(i16);
        String str = this.f73300g;
        if (zA) {
            String str2 = this.f73301h;
            if (!TextUtils.isEmpty(str2)) {
                ((a5) h9.Ma(a5.class)).G0(str, i16, str2);
            }
        }
        j11.w0 w0Var = this.f73302i;
        w0Var.f275952b = str;
        w0Var.f275950a = this.f73303m;
        w0Var.f275954c = i16;
        w0Var.f275960f = this.f73304n;
        w0Var.f275956d = this.f73305o;
        w0Var.f275967k = i51.c.CTRL_INDEX;
        w0Var.Z = this.f73306p;
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(a3.f181960a, w0Var);
    }
}

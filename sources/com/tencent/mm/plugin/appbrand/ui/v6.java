package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class v6 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f85046a;

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f85047b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f85048c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f85049d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f85050e;

    /* renamed from: f, reason: collision with root package name */
    public String f85051f;

    /* renamed from: g, reason: collision with root package name */
    public int f85052g;

    /* renamed from: h, reason: collision with root package name */
    public t6 f85053h;

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f85054i = new u6(this);

    public v6(AppBrandProcessShareMessageProxyUI appBrandProcessShareMessageProxyUI, Context context) {
        this.f85046a = context;
    }

    public void a() {
        t6 t6Var = this.f85053h;
        if (t6Var != null) {
            boolean z16 = this.f85050e;
            String str = this.f85051f;
            int i16 = this.f85052g;
            n6 n6Var = (n6) t6Var;
            n6Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessShareMessageProxyUI", "onProcessDone, result:%b", Boolean.valueOf(z16));
            s6 s6Var = n6Var.f84650c.f84176f;
            if (s6Var != null) {
                s6Var.a(z16, str, i16);
            }
            ((yb1.j) ((vt0.n0) bv4.n0.c(vt0.n0.class))).ya(n6Var.f84648a, n6Var.f84649b);
        }
    }

    public void b(boolean z16, String str, int i16) {
        this.f85048c = true;
        this.f85050e = z16;
        this.f85051f = str;
        this.f85052g = i16;
        if (this.f85049d) {
            a();
        } else if (z16) {
            Context context = this.f85046a;
            this.f85047b = tw4.e1.P(context, "", context.getString(R.string.f46524yb), false, true, null);
            com.tencent.mm.sdk.platformtools.x3.i(this.f85054i, 5000L);
        }
    }
}

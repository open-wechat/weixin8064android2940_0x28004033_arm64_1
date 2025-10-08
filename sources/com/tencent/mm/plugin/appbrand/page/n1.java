package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.protocal.protobuf.AppCommentModule;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class n1 {

    /* renamed from: f */
    public static final HashMap f81798f = new HashMap();

    /* renamed from: g */
    public static final HashMap f81799g = new HashMap();

    /* renamed from: h */
    public static final n1 f81800h = new c1(null);

    /* renamed from: a */
    public final AppBrandRuntime f81801a;

    /* renamed from: b */
    public String f81802b;

    /* renamed from: c */
    public AppCommentModule f81803c;

    /* renamed from: d */
    public boolean f81804d = false;

    /* renamed from: e */
    public String f81805e;

    public n1(AppBrandRuntime appBrandRuntime) {
        this.f81801a = appBrandRuntime;
        if (appBrandRuntime == null) {
            return;
        }
        appBrandRuntime.M.a(new d1(this, appBrandRuntime));
    }

    public static void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeaderDataHelper", "initDeveloperServiceInfo appId:%s", str);
        HashMap map = f81799g;
        synchronized (map) {
            if (map.containsKey(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeaderDataHelper", "init dsInfo ready done", str);
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).p(new e1(str));
        }
    }

    public String b() {
        return this.f81801a.i0().f258266d;
    }

    public String c() {
        return com.tencent.mm.plugin.appbrand.appcache.p.a(this.f81801a.i0().f258277r.f71036d);
    }

    public Runnable d(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        f1 f1Var = new f1(this);
        AppBrandRuntime appBrandRuntime = this.f81801a;
        AppBrandSysConfigLU appBrandSysConfigLU = (AppBrandSysConfigLU) appBrandRuntime.i0();
        AppBrandInitConfigLU appBrandInitConfigLU = (AppBrandInitConfigLU) appBrandRuntime.a0();
        return (appBrandSysConfigLU == null || appBrandInitConfigLU == null) ? f1Var : new g1(this, appBrandInitConfigLU, bVar, appBrandSysConfigLU);
    }

    public String e() {
        return this.f81801a.i0().f258268f;
    }

    public m1 f(int i16) {
        if (i16 == 0) {
            return null;
        }
        m1 m1Var = new m1();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (i16 == 1) {
            m1Var.f81761c = context.getString(R.string.a2y);
            m1Var.f81760b = R.raw.appbrand_menu_header_lbs;
            m1Var.f81759a = R.drawable.ct;
        } else if (i16 == 3) {
            m1Var.f81761c = context.getString(R.string.m4m);
            m1Var.f81760b = R.raw.appbrand_menu_header_camera_white;
            m1Var.f81759a = R.drawable.cu;
        } else {
            if (i16 != 2) {
                return null;
            }
            m1Var.f81761c = context.getString(R.string.a2z);
            m1Var.f81760b = R.raw.appbrand_menu_header_record_voice;
            m1Var.f81759a = R.drawable.cu;
        }
        return m1Var;
    }
}

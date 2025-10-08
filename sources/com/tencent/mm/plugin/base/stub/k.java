package com.tencent.mm.plugin.base.stub;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final Context f88345a;

    /* renamed from: b, reason: collision with root package name */
    public final String f88346b;

    /* renamed from: c, reason: collision with root package name */
    public final String f88347c;

    /* renamed from: d, reason: collision with root package name */
    public final j f88348d;

    public k(Context context, String str, String str2, j jVar) {
        this.f88345a = context;
        this.f88346b = str;
        this.f88347c = str2;
        this.f88348d = jVar;
    }

    public void a() {
        j jVar = this.f88348d;
        String str = this.f88347c;
        if (str == null || str.length() == 0) {
            m2.s("MicroMsg.OpenIdChecker", "doCheck, openId is null", null);
            jVar.a(true);
            return;
        }
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        String str2 = this.f88346b;
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str2, false, false);
        if (mVarI == null) {
            m2.e("MicroMsg.OpenIdChecker", "doCheck fail, local app is null, appId = " + str2, null);
            jVar.a(true);
            return;
        }
        if (x8.K0(mVarI.field_openId)) {
            m2.s("MicroMsg.OpenIdChecker", "doCheck fail, local openId is null, appId = " + str2, null);
            l5.ya().b(str2);
            jVar.a(true);
            return;
        }
        if (str.equalsIgnoreCase(mVarI.field_openId)) {
            jVar.a(true);
            return;
        }
        m2.s("MicroMsg.OpenIdChecker", "doCheck fail, appId = " + str2 + ", openId = " + str + ", localOpenId = " + mVarI.field_openId, null);
        b();
    }

    public void b() {
        tw4.e1.o(this.f88345a, R.string.hfc, R.string.f46545yv, false, new i(this));
    }
}

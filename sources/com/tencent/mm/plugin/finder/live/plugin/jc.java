package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import wq4.pr0;

/* loaded from: classes3.dex */
public final class jc implements ul0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f107068d;

    /* renamed from: e, reason: collision with root package name */
    public final i f107069e;

    /* renamed from: f, reason: collision with root package name */
    public final qd2.t f107070f;

    /* renamed from: g, reason: collision with root package name */
    public final String f107071g;

    /* renamed from: h, reason: collision with root package name */
    public final ViewGroup f107072h;

    public jc(Context context, tb2.e buContext, aj0.c statusMonitor, i basePlugin, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f107068d = context;
        this.f107069e = basePlugin;
        this.f107070f = tVar;
        this.f107071g = "FinderLiveBulkBuyBubble";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.f44950e41, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f107072h = (ViewGroup) viewInflate;
    }

    public static final void a(jc jcVar, pr0 pr0Var, String str) {
        jcVar.getClass();
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434379s;
        lf0.g gVar = new lf0.g();
        yc2.u3 u3Var = yc2.u3.f434607e;
        gVar.o("commerceAction", com.tencent.mm.plugin.appbrand.jsapi.o6.CTRL_INDEX);
        gVar.p(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, pr0Var.getLong(0));
        gVar.h("request_id", pr0Var.getString(23));
        gVar.h("extra_report_json", pr0Var.getString(22));
        if (str.length() > 0) {
            gVar.h("btn_word", str);
        }
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f107070f;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(qd2.i0 r26) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.jc.b(qd2.i0):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.bys;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.i0) {
            b((qd2.i0) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        return this.f107072h;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.i0) {
            qd2.i0 i0Var = (qd2.i0) data;
            b(i0Var);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.q3 q3Var = yc2.q3.f434379s;
            lf0.g gVar = new lf0.g();
            yc2.u3 u3Var = yc2.u3.f434607e;
            gVar.o("commerceAction", 1082);
            pr0 pr0Var = i0Var.f335592v;
            gVar.p(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, pr0Var.getLong(0));
            gVar.h("request_id", pr0Var.getString(23));
            gVar.h("extra_report_json", pr0Var.getString(22));
            yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.hhj;
    }
}

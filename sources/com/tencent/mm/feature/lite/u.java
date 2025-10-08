package com.tencent.mm.feature.lite;

import android.content.Context;
import android.os.Bundle;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import nt0.w1;

/* loaded from: classes12.dex */
public class u implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f63326a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f63327b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f63328c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppCenter.OpenExtraData f63329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppStartReport f63330e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i40.f0 f63331f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f63332g;

    public u(i iVar, Context context, Bundle bundle, boolean z16, LiteAppCenter.OpenExtraData openExtraData, WxaLiteAppStartReport wxaLiteAppStartReport, i40.f0 f0Var) {
        this.f63332g = iVar;
        this.f63326a = context;
        this.f63327b = bundle;
        this.f63328c = z16;
        this.f63329d = openExtraData;
        this.f63330e = wxaLiteAppStartReport;
        this.f63331f = f0Var;
    }

    @Override // i90.t0
    public void a() {
        this.f63331f.fail();
    }

    @Override // i90.t0
    public void onSuccess() {
        rg0.j1.u().d().w(147457, Long.valueOf(w1.k() & (-8388609)));
        this.f63332g.Xd(this.f63326a, this.f63327b, this.f63328c, this.f63329d, this.f63330e, this.f63331f);
    }
}

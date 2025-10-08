package com.tencent.mm.plugin.appbrand.app;

import com.tencent.mm.plugin.appbrand.jsapi.op_report.AppBrandOpReportLogic$AppBrandOnOpReportStartEvent;

/* loaded from: classes8.dex */
public class d8 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f70714a;

    public d8(b8 b8Var, String str) {
        this.f70714a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        if (!rg0.j1.b().m()) {
            e65.u.b().a(new nt0.c());
            return null;
        }
        AppBrandOpReportLogic$AppBrandOnOpReportStartEvent appBrandOpReportLogic$AppBrandOnOpReportStartEvent = new AppBrandOpReportLogic$AppBrandOnOpReportStartEvent();
        String str = this.f70714a;
        appBrandOpReportLogic$AppBrandOnOpReportStartEvent.f77606d = str;
        com.tencent.mm.plugin.appbrand.ipc.j0.b(str, appBrandOpReportLogic$AppBrandOnOpReportStartEvent);
        rg0.j1.n().f345592b.a(1345, new c8(this, e65.u.c()));
        return null;
    }
}

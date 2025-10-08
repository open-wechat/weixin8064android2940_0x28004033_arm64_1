package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class xd implements zc {

    /* renamed from: d */
    public final AppBrandRuntime f85109d;

    /* renamed from: e */
    public final oh5.g f85110e;

    /* renamed from: f */
    public final oh5.g f85111f;

    public xd(AppBrandRuntime rt5) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        this.f85109d = rt5;
        oh5.i iVar = oh5.i.f319905f;
        this.f85110e = oh5.h.b(iVar, new vd(this));
        this.f85111f = oh5.h.b(iVar, new wd(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.zc
    public yc G3() {
        nb1.m mVarA = this.f85109d.k0().getOrientationHandler().a();
        nb1.m mVar = nb1.m.PORTRAIT;
        oh5.g gVar = this.f85111f;
        return mVarA == mVar ? new yc(0, (a(b(), R.dimen.ay) - a((Context) gVar.getValue(), R.dimen.m8)) / 2, a(b(), R.dimen.lt), 0) : new yc(0, (a(b(), R.dimen.ay) - a((Context) gVar.getValue(), R.dimen.m8)) / 2, a(b(), R.dimen.lu), 0);
    }

    public final int a(Context context, int i16) {
        if (context == null) {
            context = this.f85109d.f70463d;
        }
        return context.getResources().getDimensionPixelSize(i16);
    }

    public final Context b() {
        return (Context) this.f85110e.getValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.zc
    public int h3(com.tencent.mm.plugin.appbrand.t8 service) {
        nb1.f statusBar;
        kotlin.jvm.internal.o.g(service, "service");
        nb1.g gVar = service.C;
        if (gVar == null || (statusBar = gVar.getStatusBar()) == null || 8 == statusBar.f309621b) {
            return 0;
        }
        return statusBar.f309620a;
    }
}

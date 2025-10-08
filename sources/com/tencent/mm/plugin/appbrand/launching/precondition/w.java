package com.tencent.mm.plugin.appbrand.launching.precondition;

import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI;
import com.tencent.mm.plugin.appbrand.service.AppBrandUIEnterAnimationCompleteEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.n9;

/* loaded from: classes8.dex */
public class w extends ContextWrapper implements y {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f80156h = 0;

    /* renamed from: d, reason: collision with root package name */
    public final IListener f80157d;

    /* renamed from: e, reason: collision with root package name */
    public int f80158e;

    /* renamed from: f, reason: collision with root package name */
    public String f80159f;

    /* renamed from: g, reason: collision with root package name */
    public s f80160g;

    public w(AppBrandLaunchProxyUI appBrandLaunchProxyUI) {
        super(appBrandLaunchProxyUI);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f80157d = new IListener<AppBrandUIEnterAnimationCompleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.launching.precondition.FromMMProxyUI$1
            {
                this.__eventId = 551436157;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = w.f80156h;
                w wVar = this.f80063d;
                s sVar = wVar.f80160g;
                if (sVar != null && !sVar.f80065e) {
                    return false;
                }
                m2.j("MicroMsg.FromMMProxyUI", "reason[%s] process[%s] isFinished, just finish activity", "AppBrand_onEnterAnimationComplete", wVar.f80159f);
                wVar.getBaseContext().finish();
                return false;
            }
        };
        this.f80158e = 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.y
    public void a(Intent intent, Bundle bundle) {
        n9.e(getBaseContext().getWindow());
        n9.c(getBaseContext().getWindow(), true);
        String stringExtra = intent.getStringExtra("extra_entry_token");
        s sVarL = s.l(stringExtra);
        if (sVarL == null) {
            getBaseContext().finish();
            return;
        }
        getBaseContext().overridePendingTransition(0, 0);
        sVarL.setBaseContext(getBaseContext());
        this.f80159f = stringExtra;
        this.f80160g = sVarL;
        this.f80157d.alive();
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.y
    public boolean b() {
        return true;
    }

    @Override // android.content.ContextWrapper
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AppBrandLaunchProxyUI getBaseContext() {
        return (AppBrandLaunchProxyUI) super.getBaseContext();
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.y
    public void onDestroy() {
        this.f80157d.dead();
        s sVar = this.f80160g;
        if (sVar != null) {
            sVar.d();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.y
    public void onPause() {
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.precondition.y
    public void onResume() {
        int i16 = this.f80158e + 1;
        this.f80158e = i16;
        m2.j("MicroMsg.FromMMProxyUI", "onResume, resume count:%d", Integer.valueOf(i16));
        if (this.f80158e > 1) {
            s sVar = this.f80160g;
            if (sVar == null || sVar.f80065e) {
                m2.j("MicroMsg.FromMMProxyUI", "reason[%s] process[%s] isFinished, just finish activity", "NotFirstResume", this.f80159f);
                getBaseContext().finish();
            }
        }
    }
}

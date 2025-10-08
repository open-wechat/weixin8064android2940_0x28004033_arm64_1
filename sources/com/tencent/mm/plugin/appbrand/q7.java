package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appcache.NotifyWxaCommLibUpdatedEvent;

/* loaded from: classes8.dex */
public class q7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NotifyWxaCommLibUpdatedEvent f82646d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeWC$30 f82647e;

    public q7(AppBrandRuntimeWC$30 appBrandRuntimeWC$30, NotifyWxaCommLibUpdatedEvent notifyWxaCommLibUpdatedEvent) {
        this.f82647e = appBrandRuntimeWC$30;
        this.f82646d = notifyWxaCommLibUpdatedEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        k6 k6Var = this.f82647e.f70539d;
        NotifyWxaCommLibUpdatedEvent.UpdateResult updateResult = this.f82646d.f71013g;
        updateResult.getClass();
        boolean z16 = updateResult instanceof NotifyWxaCommLibUpdatedEvent.UpdateResult.Succeed;
        Activity activityU = k6Var.U();
        if (activityU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RuntimeRestartHelper", "showRestartPromptForCommLibUpdated(rt:%s, isUpdateSucceed:%b), get NULL activity", k6Var, Boolean.valueOf(z16));
            return;
        }
        if (z16) {
            com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(activityU);
            f0Var.d(R.string.a0c);
            f0Var.f(R.string.a0a);
            com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
            aVar.A = false;
            aVar.E = new se(k6Var);
            f0Var.h();
            return;
        }
        com.tencent.mm.ui.widget.dialog.f0 f0Var2 = new com.tencent.mm.ui.widget.dialog.f0(activityU);
        f0Var2.d(R.string.a0b);
        f0Var2.f(R.string.a0a);
        com.tencent.mm.ui.widget.dialog.a aVar2 = f0Var2.f198396b;
        aVar2.A = false;
        aVar2.E = new te(k6Var);
        f0Var2.h();
    }
}

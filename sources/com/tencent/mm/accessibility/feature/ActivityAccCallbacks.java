package com.tencent.mm.accessibility.feature;

import android.app.Activity;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.app.h6;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/accessibility/feature/ActivityAccCallbacks;", "Lcom/tencent/mm/app/h6;", "Landroid/app/Activity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "Landroid/os/Bundle;", "bundle", "Loh5/f0;", "onActivityCreated", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "onActivityDestroyed", "<init>", "()V", "feature-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class ActivityAccCallbacks implements h6 {
    @Override // com.tencent.mm.app.h6
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        IAccExptService iAccExptService = (IAccExptService) n0.c(IAccExptService.class);
        if (iAccExptService != null) {
            iAccExptService.onActivityCreate(activity);
        }
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityDestroyed(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityPaused(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostDestroyed(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostPaused(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostResumed(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostStarted(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostStopped(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPreCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPreDestroyed(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPrePaused(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPreResumed(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPreSaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPreStarted(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPreStopped(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityResumed(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.app.h6
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        o.g(bundle, "bundle");
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityStarted(Activity activity) {
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityStopped(Activity activity) {
        o.g(activity, "activity");
    }
}

package com.tencent.mm.plugin.appbrand.ipc;

import android.content.Intent;
import android.content.res.Configuration;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes8.dex */
public abstract class v implements v9 {
    private d0 mProxyUI;

    /* JADX WARN: Multi-variable type inference failed */
    public final void attach(d0 d0Var) {
        this.mProxyUI = d0Var;
        if (this instanceof androidx.lifecycle.x) {
            getActivityContext().getLifecycle().a((androidx.lifecycle.x) this);
        }
    }

    public final void finishProcess(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        runOnUiThread(new s(this, appBrandProxyUIProcessTask$ProcessResult));
    }

    public final MMActivity getActivityContext() {
        AppBrandProcessProxyUI appBrandProcessProxyUI = (AppBrandProcessProxyUI) this.mProxyUI;
        appBrandProcessProxyUI.getClass();
        return appBrandProcessProxyUI;
    }

    public AppBrandTaskProxyUI getAppBrandTaskProxyUI() {
        d0 d0Var = this.mProxyUI;
        if (d0Var instanceof AppBrandTaskProxyUI) {
            return (AppBrandTaskProxyUI) d0Var;
        }
        return null;
    }

    public final String getString(int i16) {
        return a3.f181964e.getString(i16);
    }

    public abstract void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest);

    public final boolean isProcessTerminated() {
        d0 d0Var = this.mProxyUI;
        if (d0Var == null) {
            return true;
        }
        AppBrandProcessProxyUI appBrandProcessProxyUI = (AppBrandProcessProxyUI) d0Var;
        return appBrandProcessProxyUI.activityHasDestroyed() || appBrandProcessProxyUI.isFinishing() || appBrandProcessProxyUI.f73940m;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public boolean onInterceptFinishActivityAction() {
        return false;
    }

    public void onProcessInterrupted() {
    }

    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
    }

    public final void runOnUiThread(Runnable runnable) {
        d0 d0Var = this.mProxyUI;
        if (d0Var == null) {
            return;
        }
        d0Var.runOnUiThread(runnable);
    }

    public final void sendResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        d0 d0Var = this.mProxyUI;
        if (d0Var != null) {
            ((AppBrandProcessProxyUI) d0Var).L6(appBrandProxyUIProcessTask$ProcessResult);
        }
    }

    public boolean shouldOverrideExitAnimation() {
        return false;
    }

    public final void startActivity(String str, String str2) {
        oq4.l.h(getActivityContext(), str, str2);
    }

    public final void startActivityForResult(String str, String str2, Intent intent, int i16) {
        getActivityContext().mmSetOnActivityResultCallback(this);
        oq4.l.n(getActivityContext(), str, str2, intent, i16);
    }

    public final void startActivityForResult(Intent intent, int i16) throws ClassNotFoundException {
        getActivityContext().mmSetOnActivityResultCallback(this);
        getActivityContext().startActivityForResult(intent, i16);
    }
}

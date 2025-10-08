package com.tencent.mm.plugin.appbrand.launching;

import android.R;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0014R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/launching/fc;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "", "shouldOverrideExitAnimation", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "Lcom/tencent/mm/plugin/appbrand/ui/p9;", "d", "Lcom/tencent/mm/plugin/appbrand/ui/p9;", "weakNetReloadButtonContainer", "e", "Z", "closeByHomeButton", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class fc extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private com.tencent.mm.plugin.appbrand.ui.p9 weakNetReloadButtonContainer;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean closeByHomeButton;

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(final AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof ShowFallbackErrorReloadUIRequest)) {
            finishProcess(null);
            return;
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tencent.mm.plugin.appbrand.launching.ShowFallbackErrorReloadUITask$handleRequest$reloadListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/appbrand/launching/ShowFallbackErrorReloadUITask$handleRequest$reloadListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest2 = appBrandProxyUIProcessTask$ProcessRequest;
                AppBrandInitConfigWC initConfig = ((ShowFallbackErrorReloadUIRequest) appBrandProxyUIProcessTask$ProcessRequest2).getInitConfig();
                initConfig.R1 = ((ShowFallbackErrorReloadUIRequest) appBrandProxyUIProcessTask$ProcessRequest2).getStatObject();
                LaunchParcel launchParcelA = h21.f0.a(initConfig);
                String str = ((ShowFallbackErrorReloadUIRequest) appBrandProxyUIProcessTask$ProcessRequest2).getInitConfig().f28808w;
                kotlin.jvm.internal.o.f(str, "getWxaLaunchInstanceId(...)");
                launchParcelA.M = new AppBrandRuntimeReloadReportBundle(str, k91.b.f287805i.h());
                launchParcelA.d();
                com.tencent.mm.plugin.appbrand.launching.precondition.x xVar = com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a;
                final fc fcVar = this;
                ((a) xVar).a(fcVar.getActivityContext(), launchParcelA);
                fcVar.getActivityContext().getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.mm.plugin.appbrand.launching.ShowFallbackErrorReloadUITask$handleRequest$reloadListener$1.2
                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onStop(androidx.lifecycle.y owner) {
                        kotlin.jvm.internal.o.g(owner, "owner");
                        fcVar.finishProcess(null);
                    }
                });
                ie0.a.h(this, "com/tencent/mm/plugin/appbrand/launching/ShowFallbackErrorReloadUITask$handleRequest$reloadListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        };
        ViewGroup viewGroup = (ViewGroup) getActivityContext().findViewById(R.id.content);
        boolean z16 = true;
        com.tencent.mm.ui.n9.c(getActivityContext().getWindow(), !oj.C());
        MMActivity activityContext = getActivityContext();
        MMActivity activityContext2 = getActivityContext();
        Object obj = u3.j.f369215a;
        com.tencent.mm.ui.n9.f(activityContext, u3.f.a(activityContext2, com.tencent.mm.R.color.f35332c));
        View.inflate(getActivityContext(), com.tencent.mm.R.layout.dhg, viewGroup);
        kotlin.jvm.internal.o.d(viewGroup);
        com.tencent.mm.plugin.appbrand.ui.p9 p9Var = new com.tencent.mm.plugin.appbrand.ui.p9(onClickListener, viewGroup);
        ShowFallbackErrorReloadUIRequest showFallbackErrorReloadUIRequest = (ShowFallbackErrorReloadUIRequest) appBrandProxyUIProcessTask$ProcessRequest;
        String retryMsg = showFallbackErrorReloadUIRequest.getRetryMsg();
        if (retryMsg != null && retryMsg.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            p9Var.f84698d = showFallbackErrorReloadUIRequest.getRetryMsg();
            TextView textView = (TextView) p9Var.f84697c.getValue();
            if (textView != null) {
                textView.setText(p9Var.f84698d);
            }
        }
        this.weakNetReloadButtonContainer = p9Var;
        com.tencent.mm.plugin.appbrand.page.t tVarA = com.tencent.mm.plugin.appbrand.page.v.f82054a.a(com.tencent.mm.plugin.appbrand.task.v0.WASERVICE);
        MMActivity activityContext3 = getActivityContext();
        kotlin.jvm.internal.o.f(activityContext3, "getActivityContext(...)");
        cb1.i iVar = (cb1.i) tVarA.a(activityContext3, cb1.i.class);
        if (iVar != null) {
            viewGroup.addView(iVar, new ViewGroup.LayoutParams(-1, getActivityContext().getResources().getDimensionPixelSize(com.tencent.mm.R.dimen.f36436aw)));
            iVar.setStyleColor(oj.C() ? -1 : -16777216);
            iVar.setHomeButtonOnClickListener(new ec(this));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        nb1.m mVar = newConfig.orientation == 2 ? nb1.m.LANDSCAPE_SENSOR : nb1.m.PORTRAIT;
        com.tencent.mm.plugin.appbrand.ui.p9 p9Var = this.weakNetReloadButtonContainer;
        if (p9Var != null) {
            if (p9Var != null) {
                p9Var.a(mVar);
            } else {
                kotlin.jvm.internal.o.o("weakNetReloadButtonContainer");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public boolean shouldOverrideExitAnimation() {
        if (!this.closeByHomeButton) {
            return false;
        }
        getActivityContext().overridePendingTransition(com.tencent.mm.R.anim.f34573p, com.tencent.mm.R.anim.f34591a7);
        return true;
    }
}

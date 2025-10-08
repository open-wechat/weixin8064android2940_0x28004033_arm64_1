package com.tencent.mm.plugin.appbrand.launching;

import android.content.Context;
import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0007\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/launching/AppBrandLaunchErrorActionShowFallbackErrorReloadUI;", "Lcom/tencent/mm/plugin/appbrand/launching/AppBrandLaunchErrorAction;", "", "appId", "", "versionType", "retryMsg", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandLaunchErrorActionShowFallbackErrorReloadUI extends AppBrandLaunchErrorAction {

    /* renamed from: g, reason: collision with root package name */
    public final String f79471g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandLaunchErrorActionShowFallbackErrorReloadUI(String appId, int i16, String str) {
        super(appId, i16);
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f79471g = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchErrorAction
    public void a(Context context, com.tencent.mm.plugin.appbrand.k6 k6Var, String str) {
        if (k6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandLaunchErrorActionShowFallbackErrorReloadUI", "showError with null runtime, reason:" + str, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLaunchErrorActionShowFallbackErrorReloadUI", "showError context:" + context + ", runtime:" + k6Var + ", reason:" + str, null);
        AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
        kotlin.jvm.internal.o.d(appBrandInitConfigWCA0);
        AppBrandStatObject appBrandStatObjectH1 = k6Var.H1();
        kotlin.jvm.internal.o.f(appBrandStatObjectH1, "getStatObject(...)");
        ShowFallbackErrorReloadUIRequest showFallbackErrorReloadUIRequest = new ShowFallbackErrorReloadUIRequest(appBrandInitConfigWCA0, appBrandStatObjectH1, this.f79471g);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, showFallbackErrorReloadUIRequest, null, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchErrorAction, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        super.writeToParcel(dest, i16);
        dest.writeString(this.f79471g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandLaunchErrorActionShowFallbackErrorReloadUI(Parcel parcel) {
        super(parcel);
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f79471g = parcel.readString();
    }
}

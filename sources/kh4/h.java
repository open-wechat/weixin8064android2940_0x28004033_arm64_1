package kh4;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.core.k3;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a */
    public final Class f289519a;

    /* renamed from: b */
    public final String f289520b;

    /* renamed from: c */
    public final String f289521c;

    /* renamed from: d */
    public final JsapiPermissionWrapper f289522d;

    /* renamed from: e */
    public final String f289523e;

    public h(Class stubService, String name, String appId, JsapiPermissionWrapper jsapiPermissionWrapper) {
        kotlin.jvm.internal.o.g(stubService, "stubService");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f289519a = stubService;
        this.f289520b = name;
        this.f289521c = appId;
        this.f289522d = jsapiPermissionWrapper;
        this.f289523e = "MicroMsg.JsApiHandlerBuilder";
    }

    public final gj4.m a() {
        int iHashCode = hashCode();
        gj4.m mVar = new gj4.m(null, null, iHashCode);
        Bundle bundle = new Bundle();
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.f289520b);
        bundle.putString("appId", this.f289521c);
        mVar.H = this.f289522d;
        mVar.I = bundle;
        mVar.f247422J = true;
        k3.f171845a.a(true, this.f289519a, new g(mVar, iHashCode, this));
        return mVar;
    }
}

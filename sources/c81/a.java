package c81;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.ui.y6;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.MMWebView;
import yr.o3;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: d */
    public final com.tencent.mm.plugin.appbrand.jsapi.webview.o f20650d;

    /* renamed from: e */
    public final MMWebView f20651e;

    /* renamed from: f */
    public com.tencent.mm.plugin.webview.stub.v0 f20652f;

    /* renamed from: g */
    public com.tencent.mm.plugin.webview.permission.v f20653g;

    public a(com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar) {
        this.f20650d = oVar;
        this.f20651e = oVar.getWebView();
    }

    public final Context a() {
        Activity activityA = mt4.a.a(this.f20650d.getAndroidContext());
        if (activityA != null) {
            return activityA;
        }
        o3 o3Var = (o3) bv4.n0.c(o3.class);
        Context context = a3.f181960a;
        ((xr.m) o3Var).getClass();
        return y6.b(context);
    }
}

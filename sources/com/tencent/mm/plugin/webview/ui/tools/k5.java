package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import android.webkit.ValueCallback;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class k5 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f175541a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l5 f175542b;

    public k5(l5 l5Var, View view) {
        this.f175542b = l5Var;
        this.f175541a = view;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "getWXLongPressImageEventConfig value %s", str);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        l5 l5Var = this.f175542b;
        if (!zK0) {
            try {
                boolean z16 = new JSONObject(ym5.k.e(str)).optInt("forbidForward", 0) == 1;
                Map map = z4.f177508u;
                z4 z4Var = l5Var.f175578e;
                ((HashMap) map).put(z4Var.m(z4Var.f177521i), Boolean.valueOf(z16));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewLongClickHelper", "reportOnLeave, ex = %s", e16.getMessage());
            }
        }
        z4.a(l5Var.f175578e, this.f175541a);
    }
}

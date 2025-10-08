package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/yb;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiShowOpenIMContactProfile$JumpProfileData;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class yb implements com.tencent.mm.ipcinvoker.j {
    public final Bundle a(String backInfo, String str) {
        kotlin.jvm.internal.o.g(backInfo, "backInfo");
        Bundle bundle = new Bundle();
        bundle.putString("KEY_BACK_INFO", backInfo);
        if (!(str == null || wk5.n0.K(str))) {
            bundle.putString("KEY_ERR_TIPS", str);
        }
        return bundle;
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        ah0.v.V(new vb(this, (JsApiShowOpenIMContactProfile$JumpProfileData) obj, rVar));
    }
}

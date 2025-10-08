package com.tencent.mm.plugin.appbrand.headless;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.l8;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.sdk.platformtools.m2;
import ue.a0;

/* loaded from: classes8.dex */
public final class m extends l8 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, g3 pageContainer) {
        super(context, pageContainer);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageContainer, "pageContainer");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.l8, com.tencent.mm.plugin.appbrand.page.u2
    public void C(long j16, String str, qd qdVar) {
        m2.j("MicroMsg.AppBrand.HeadlessPage", "loadUrl appId:" + getAppId() + " url:" + str + ", type:" + qdVar, null);
        super.C(j16, str, qdVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.l8, com.tencent.mm.plugin.appbrand.page.u2
    public View l() {
        n nVar = new n(this);
        nVar.Z = true;
        nVar.j1(getContext(), getRuntime());
        nVar.W = this;
        String currentUrl = getCurrentUrl();
        nVar.D = a0.a(currentUrl);
        nVar.E = currentUrl;
        this.V = nVar;
        ViewGroup viewGroup = nVar.F;
        kotlin.jvm.internal.o.d(viewGroup);
        return viewGroup;
    }
}

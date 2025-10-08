package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.os.Bundle;

/* loaded from: classes12.dex */
public class h6 implements f6 {

    /* renamed from: a */
    public final /* synthetic */ i6 f172299a;

    public h6(i6 i6Var) {
        this.f172299a = i6Var;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.f6
    public void a(boolean z16, String str, String str2) {
        i6 i6Var = this.f172299a;
        lj4.e eVar = i6Var.f172316b;
        if (eVar != null) {
            if (!z16) {
                eVar.f(null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("media_id", str);
            bundle.putString("media_url", str2);
            i6Var.f172316b.f(bundle);
        }
    }
}

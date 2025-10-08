package com.tencent.mm.plugin.appbrand.extendplugin;

import com.tencent.mm.plugin.appbrand.jsapi.w;

/* loaded from: classes6.dex */
public class e implements w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ze.e f73613d;

    public e(b bVar, ze.e eVar) {
        this.f73613d = eVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        ze.e eVar = this.f73613d;
        if (eVar != null) {
            eVar.onDestroy();
        }
    }
}

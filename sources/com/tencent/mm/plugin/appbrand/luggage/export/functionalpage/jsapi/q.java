package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes8.dex */
public final class q implements v9 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f80728d;

    /* renamed from: e */
    public final /* synthetic */ int f80729e;

    /* renamed from: f */
    public final /* synthetic */ s f80730f;

    /* renamed from: g */
    public final /* synthetic */ MMActivity f80731g;

    public q(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, s sVar, MMActivity mMActivity) {
        this.f80728d = lVar;
        this.f80729e = i16;
        this.f80730f = sVar;
        this.f80731g = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f80728d;
        if (lVar != null) {
            lVar.a(this.f80729e, this.f80730f.o("ok"));
        }
        this.f80731g.finish();
    }
}

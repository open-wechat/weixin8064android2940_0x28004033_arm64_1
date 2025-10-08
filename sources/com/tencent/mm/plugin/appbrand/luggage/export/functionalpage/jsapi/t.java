package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes6.dex */
public final class t implements v9 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f80736d;

    /* renamed from: e */
    public final /* synthetic */ int f80737e;

    /* renamed from: f */
    public final /* synthetic */ v f80738f;

    /* renamed from: g */
    public final /* synthetic */ MMActivity f80739g;

    public t(com.tencent.mm.plugin.appbrand.y yVar, int i16, v vVar, MMActivity mMActivity) {
        this.f80736d = yVar;
        this.f80737e = i16;
        this.f80738f = vVar;
        this.f80739g = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.plugin.appbrand.y yVar = this.f80736d;
        if (yVar != null) {
            yVar.a(this.f80737e, this.f80738f.o("ok"));
        }
        this.f80739g.finish();
    }
}

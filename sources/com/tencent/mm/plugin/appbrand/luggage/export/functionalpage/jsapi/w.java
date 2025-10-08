package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes8.dex */
public final class w implements v9 {

    /* renamed from: d */
    public final /* synthetic */ c0 f80744d;

    /* renamed from: e */
    public final /* synthetic */ int f80745e;

    /* renamed from: f */
    public final /* synthetic */ y f80746f;

    /* renamed from: g */
    public final /* synthetic */ MMActivity f80747g;

    public w(c0 c0Var, int i16, y yVar, MMActivity mMActivity) {
        this.f80744d = c0Var;
        this.f80745e = i16;
        this.f80746f = yVar;
        this.f80747g = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        this.f80744d.a(this.f80745e, this.f80746f.o("ok"));
        this.f80747g.finish();
    }
}

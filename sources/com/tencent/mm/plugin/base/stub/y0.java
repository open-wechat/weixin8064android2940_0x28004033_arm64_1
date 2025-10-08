package com.tencent.mm.plugin.base.stub;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;

/* loaded from: classes9.dex */
public class y0 implements ds.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f88400a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n1 f88401b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f88402c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXEntryActivity f88403d;

    public y0(WXEntryActivity wXEntryActivity, com.tencent.mm.pluginsdk.model.app.m mVar, n1 n1Var, Bundle bundle) {
        this.f88403d = wXEntryActivity;
        this.f88400a = mVar;
        this.f88401b = n1Var;
        this.f88402c = bundle;
    }

    @Override // ds.h0
    public void a(com.tencent.mm.pluginsdk.model.app.m mVar) throws Throwable {
        if (mVar == null) {
            mVar = this.f88400a;
        }
        WXEntryActivity wXEntryActivity = this.f88403d;
        if (wXEntryActivity.f88282w.get() != null) {
            ((WXEntryActivity) wXEntryActivity.f88282w.get()).R6();
            ((WXEntryActivity) wXEntryActivity.f88282w.get()).Q6(this.f88401b, mVar, this.f88402c);
        }
        wXEntryActivity.finish();
    }
}

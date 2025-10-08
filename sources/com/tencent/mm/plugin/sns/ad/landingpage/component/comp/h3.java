package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes13.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3 f153107d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f153108e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f153109f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(k3 k3Var, kotlin.jvm.internal.e0 e0Var, di5.a aVar) {
        super(1);
        this.f153107d = k3Var;
        this.f153108e = e0Var;
        this.f153109f = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Boolean bool;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1$3$1");
        dl.g0 data = (dl.g0) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1$3$1");
        kotlin.jvm.internal.o.g(data, "data");
        if (data.f212877a == 6) {
            StringBuilder sb6 = new StringBuilder("seek end! ");
            yt0.d dVarD = yt0.c.d(k3.O(this.f153107d));
            sb6.append(dVarD != null ? dVarD.f439343e : 0);
            sb6.append(' ');
            sb6.append(this.f153108e.f292774d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingMusicComponent", sb6.toString(), null);
            this.f153109f.invoke();
            bool = Boolean.TRUE;
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1$3$1");
        } else {
            bool = Boolean.FALSE;
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1$3$1");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$suc$1$1$3$1");
        return bool;
    }
}

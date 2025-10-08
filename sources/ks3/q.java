package ks3;

import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y64.c f293992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdThumbPlayerVideoView f293993e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(y64.c cVar, AdThumbPlayerVideoView adThumbPlayerVideoView) {
        super(0);
        this.f293992d = cVar;
        this.f293993e = adThumbPlayerVideoView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$release$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$release$1");
        this.f293992d.release();
        m2.j(AdThumbPlayerVideoView.n(this.f293993e), "Player instance has been released", null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$release$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$release$1");
        return f0Var;
    }
}

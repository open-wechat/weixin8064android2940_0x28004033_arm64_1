package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class e3 extends vh5.d {

    /* renamed from: d */
    public Object f153068d;

    /* renamed from: e */
    public /* synthetic */ Object f153069e;

    /* renamed from: f */
    public final /* synthetic */ k3 f153070f;

    /* renamed from: g */
    public int f153071g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(k3 k3Var, Continuation continuation) {
        super(continuation);
        this.f153070f = k3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$1");
        this.f153069e = obj;
        this.f153071g |= Integer.MIN_VALUE;
        Object objP = k3.P(this.f153070f, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$prepareAndPlay$1");
        return objP;
    }
}

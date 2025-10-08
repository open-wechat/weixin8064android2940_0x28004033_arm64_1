package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.q84;

/* loaded from: classes4.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f153963d;

    /* renamed from: e, reason: collision with root package name */
    public Object f153964e;

    /* renamed from: f, reason: collision with root package name */
    public Object f153965f;

    /* renamed from: g, reason: collision with root package name */
    public int f153966g;

    /* renamed from: h, reason: collision with root package name */
    public int f153967h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f153968i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ AdLivingStreamContainer f153969m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ q84 f153970n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f153971o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f153972p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AdLivingStreamContainer adLivingStreamContainer, q84 q84Var, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f153969m = adLivingStreamContainer;
        this.f153970n = q84Var;
        this.f153971o = i16;
        this.f153972p = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1");
        q qVar = new q(this.f153969m, this.f153970n, this.f153971o, this.f153972p, continuation);
        qVar.f153968i = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1");
        return qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1");
        Object objInvokeSuspend = ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.living.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

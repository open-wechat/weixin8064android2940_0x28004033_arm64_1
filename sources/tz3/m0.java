package tz3;

import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import wq4.q84;

/* loaded from: classes4.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f368366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f368367e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368368f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f368369g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f368370h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q84 f368371i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(boolean z16, FlexibleVideoView flexibleVideoView, boolean z17, boolean z18, q84 q84Var, Continuation continuation) {
        super(2, continuation);
        this.f368367e = z16;
        this.f368368f = flexibleVideoView;
        this.f368369g = z17;
        this.f368370h = z18;
        this.f368371i = q84Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$play$1");
        m0 m0Var = new m0(this.f368367e, this.f368368f, this.f368369g, this.f368370h, this.f368371i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$play$1");
        return m0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$play$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$play$1");
        Object objInvokeSuspend = ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$play$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$play$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0121  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tz3.m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

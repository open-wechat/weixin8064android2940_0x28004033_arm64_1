package tz3;

import com.tencent.mm.autogen.events.SnsVideoMenuEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f368313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsVideoMenuEvent f368314e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f368315f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(SnsVideoMenuEvent snsVideoMenuEvent, e0 e0Var, Continuation continuation) {
        super(2, continuation);
        this.f368314e = snsVideoMenuEvent;
        this.f368315f = e0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1$callback$1");
        a0 a0Var = new a0(this.f368314e, this.f368315f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1$callback$1");
        return a0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1$callback$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1$callback$1");
        Object objInvokeSuspend = ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1$callback$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$menuEventListener$1$callback$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x024a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tz3.a0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

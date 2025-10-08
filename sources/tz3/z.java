package tz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class z extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f368422d;

    /* renamed from: e */
    public final /* synthetic */ e0 f368423e;

    /* renamed from: f */
    public int f368424f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(e0 e0Var, Continuation continuation) {
        super(continuation);
        this.f368423e = e0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$handleResourceDownload$2");
        this.f368422d = obj;
        this.f368424f |= Integer.MIN_VALUE;
        Object objC = this.f368423e.c(0, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleShareHelper$handleResourceDownload$2");
        return objC;
    }
}

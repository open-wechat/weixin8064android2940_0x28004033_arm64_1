package tz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class w extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f368406d;

    /* renamed from: e, reason: collision with root package name */
    public Object f368407e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f368408f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y f368409g;

    /* renamed from: h, reason: collision with root package name */
    public int f368410h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar, Continuation continuation) {
        super(continuation);
        this.f368409g = yVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$waitForComplete$1");
        this.f368408f = obj;
        this.f368410h |= Integer.MIN_VALUE;
        Object objF = this.f368409g.f(0, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$waitForComplete$1");
        return objF;
    }
}

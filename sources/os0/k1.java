package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f321933d;

    /* renamed from: e, reason: collision with root package name */
    public Object f321934e;

    /* renamed from: f, reason: collision with root package name */
    public Object f321935f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f321936g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321937h;

    /* renamed from: i, reason: collision with root package name */
    public int f321938i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(continuation);
        this.f321937h = maasSdkUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f321936g = obj;
        this.f321938i |= Integer.MIN_VALUE;
        return this.f321937h.Q3(this);
    }
}

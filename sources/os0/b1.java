package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f321805d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f321806e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321807f;

    /* renamed from: g, reason: collision with root package name */
    public int f321808g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(continuation);
        this.f321807f = maasSdkUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f321806e = obj;
        this.f321808g |= Integer.MIN_VALUE;
        return MaasSdkUIC.D3(this.f321807f, this);
    }
}

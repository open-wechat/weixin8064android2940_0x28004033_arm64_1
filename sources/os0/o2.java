package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f321984d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f321985e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321986f;

    /* renamed from: g, reason: collision with root package name */
    public int f321987g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(continuation);
        this.f321986f = maasSdkUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f321985e = obj;
        this.f321987g |= Integer.MIN_VALUE;
        return this.f321986f.g4(false, false, this);
    }
}

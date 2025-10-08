package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f321943d;

    /* renamed from: e, reason: collision with root package name */
    public Object f321944e;

    /* renamed from: f, reason: collision with root package name */
    public Object f321945f;

    /* renamed from: g, reason: collision with root package name */
    public Object f321946g;

    /* renamed from: h, reason: collision with root package name */
    public Object f321947h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f321948i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f321949m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321950n;

    /* renamed from: o, reason: collision with root package name */
    public int f321951o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(continuation);
        this.f321950n = maasSdkUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f321949m = obj;
        this.f321951o |= Integer.MIN_VALUE;
        return this.f321950n.F3(null, null, null, this);
    }
}

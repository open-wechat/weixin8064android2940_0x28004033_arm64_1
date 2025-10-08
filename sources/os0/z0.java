package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f322102d;

    /* renamed from: e, reason: collision with root package name */
    public Object f322103e;

    /* renamed from: f, reason: collision with root package name */
    public Object f322104f;

    /* renamed from: g, reason: collision with root package name */
    public Object f322105g;

    /* renamed from: h, reason: collision with root package name */
    public Object f322106h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f322107i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322108m;

    /* renamed from: n, reason: collision with root package name */
    public int f322109n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(continuation);
        this.f322108m = maasSdkUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f322107i = obj;
        this.f322109n |= Integer.MIN_VALUE;
        return this.f322108m.K3(null, this);
    }
}

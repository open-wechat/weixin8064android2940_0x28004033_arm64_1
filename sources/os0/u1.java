package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f322048d;

    /* renamed from: e, reason: collision with root package name */
    public Object f322049e;

    /* renamed from: f, reason: collision with root package name */
    public Object f322050f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f322051g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322052h;

    /* renamed from: i, reason: collision with root package name */
    public int f322053i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(continuation);
        this.f322052h = maasSdkUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f322051g = obj;
        this.f322053i |= Integer.MIN_VALUE;
        return this.f322052h.S3(null, null, this);
    }
}

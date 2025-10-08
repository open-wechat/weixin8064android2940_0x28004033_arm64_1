package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f322005d;

    /* renamed from: e, reason: collision with root package name */
    public Object f322006e;

    /* renamed from: f, reason: collision with root package name */
    public Object f322007f;

    /* renamed from: g, reason: collision with root package name */
    public Object f322008g;

    /* renamed from: h, reason: collision with root package name */
    public Object f322009h;

    /* renamed from: i, reason: collision with root package name */
    public float f322010i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f322011m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322012n;

    /* renamed from: o, reason: collision with root package name */
    public int f322013o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(continuation);
        this.f322012n = maasSdkUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f322011m = obj;
        this.f322013o |= Integer.MIN_VALUE;
        return this.f322012n.G3(null, null, 0.0f, this);
    }
}

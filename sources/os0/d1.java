package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f321831d;

    /* renamed from: e, reason: collision with root package name */
    public Object f321832e;

    /* renamed from: f, reason: collision with root package name */
    public Object f321833f;

    /* renamed from: g, reason: collision with root package name */
    public Object f321834g;

    /* renamed from: h, reason: collision with root package name */
    public Object f321835h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f321836i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321837m;

    /* renamed from: n, reason: collision with root package name */
    public int f321838n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(continuation);
        this.f321837m = maasSdkUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f321836i = obj;
        this.f321838n |= Integer.MIN_VALUE;
        return this.f321837m.P3(this);
    }
}

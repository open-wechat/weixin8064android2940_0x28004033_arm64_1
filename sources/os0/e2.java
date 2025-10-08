package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f321856d;

    /* renamed from: e, reason: collision with root package name */
    public Object f321857e;

    /* renamed from: f, reason: collision with root package name */
    public Object f321858f;

    /* renamed from: g, reason: collision with root package name */
    public Object f321859g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f321860h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321861i;

    /* renamed from: m, reason: collision with root package name */
    public int f321862m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(continuation);
        this.f321861i = maasSdkUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f321860h = obj;
        this.f321862m |= Integer.MIN_VALUE;
        return this.f321861i.V3(null, null, this);
    }
}

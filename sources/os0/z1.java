package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f322110d;

    /* renamed from: e, reason: collision with root package name */
    public Object f322111e;

    /* renamed from: f, reason: collision with root package name */
    public Object f322112f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f322113g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f322114h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322115i;

    /* renamed from: m, reason: collision with root package name */
    public int f322116m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(continuation);
        this.f322115i = maasSdkUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f322114h = obj;
        this.f322116m |= Integer.MIN_VALUE;
        return this.f322115i.U3(null, false, this);
    }
}

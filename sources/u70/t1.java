package u70;

import com.tencent.mm.ui.base.FlowLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f370637e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k2 f370638f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f370639g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f370640h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f370641i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f370642m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.a f370643n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f370644o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ di5.l f370645p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ di5.l f370646q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(String str, k2 k2Var, FlowLayout flowLayout, di5.a aVar, di5.a aVar2, di5.a aVar3, di5.a aVar4, FlowLayout flowLayout2, di5.l lVar, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f370637e = str;
        this.f370638f = k2Var;
        this.f370639g = flowLayout;
        this.f370640h = aVar;
        this.f370641i = aVar2;
        this.f370642m = aVar3;
        this.f370643n = aVar4;
        this.f370644o = flowLayout2;
        this.f370645p = lVar;
        this.f370646q = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t1(this.f370637e, this.f370638f, this.f370639g, this.f370640h, this.f370641i, this.f370642m, this.f370643n, this.f370644o, this.f370645p, this.f370646q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370636d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            s1 s1Var = new s1(this.f370637e, this.f370638f, this.f370639g, this.f370640h, this.f370641i, this.f370642m, this.f370643n, this.f370644o, this.f370645p, this.f370646q, null);
            this.f370636d = 1;
            if (kotlinx.coroutines.l.g(o0Var, s1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}

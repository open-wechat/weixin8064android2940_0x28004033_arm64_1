package cc2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f22724d;

    /* renamed from: e */
    public Object f22725e;

    /* renamed from: f */
    public int f22726f;

    /* renamed from: g */
    public /* synthetic */ boolean f22727g;

    /* renamed from: h */
    public final /* synthetic */ p8 f22728h;

    /* renamed from: i */
    public final /* synthetic */ y f22729i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(p8 p8Var, y yVar, Continuation continuation) {
        super(2, continuation);
        this.f22728h = p8Var;
        this.f22729i = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w wVar = new w(this.f22728h, this.f22729i, continuation);
        wVar.f22727g = ((Boolean) obj).booleanValue();
        return wVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22726f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z16 = this.f22727g;
            p8 p8Var = this.f22728h;
            this.f22724d = p8Var;
            y yVar = this.f22729i;
            this.f22725e = yVar;
            this.f22727g = z16;
            this.f22726f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            p8Var.i(268435456, !z16, yVar.k(), new v(new us4.n(rVar)));
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}

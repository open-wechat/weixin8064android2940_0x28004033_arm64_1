package nt0;

import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f314209d;

    /* renamed from: e, reason: collision with root package name */
    public int f314210e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f314211f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f314212g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f314213h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(g1 g1Var, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f314211f = g1Var;
        this.f314212g = str;
        this.f314213h = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f314211f, this.f314212g, this.f314213h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        g1 g1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f314210e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h1 h1Var = h1.f314242a;
            g1 g1Var2 = this.f314211f;
            this.f314209d = g1Var2;
            this.f314210e = 1;
            obj = h1Var.a(this.f314212g, this.f314213h, this);
            if (obj == aVar) {
                return aVar;
            }
            g1Var = g1Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g1Var = (g1) this.f314209d;
            ResultKt.throwOnFailure(obj);
        }
        g1Var.a(((Boolean) obj).booleanValue());
        return oh5.f0.f319900a;
    }
}

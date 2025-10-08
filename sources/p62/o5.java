package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class o5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f325018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f325019e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rv1 f325020f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f325021g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(l8 l8Var, rv1 rv1Var, Integer num, Continuation continuation) {
        super(2, continuation);
        this.f325019e = l8Var;
        this.f325020f = rv1Var;
        this.f325021g = num;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o5(this.f325019e, this.f325020f, this.f325021g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        rv1 rv1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f325018d;
        l8 l8Var = this.f325019e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rv1 rv1Var2 = l8Var.f324936s1.f325028b;
            if (rv1Var2 != null) {
                rv1Var2.set(18, Integer.valueOf(this.f325020f.getInteger(18)));
            }
            this.f325018d = 1;
            obj = l8.G3(l8Var, 0, this, 1, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue() && (rv1Var = l8Var.f324936s1.f325028b) != null) {
            Integer num = this.f325021g;
            rv1Var.set(18, Integer.valueOf(num != null ? num.intValue() : 0));
        }
        l8.l4(l8Var, false, null, 2, null);
        return oh5.f0.f319900a;
    }
}

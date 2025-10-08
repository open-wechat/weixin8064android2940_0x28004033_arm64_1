package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.dg1;

/* loaded from: classes.dex */
public final class z1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f268026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f268027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dg1 f268028f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(y2 y2Var, dg1 dg1Var, Continuation continuation) {
        super(2, continuation);
        this.f268027e = y2Var;
        this.f268028f = dg1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z1(this.f268027e, this.f268028f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f268026d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y2 y2Var = this.f268027e;
            dg1 dg1Var = this.f268028f;
            int i17 = dg1Var.getInteger(2) == 10 ? 5 : 4;
            String string = dg1Var.getString(0);
            if (string == null) {
                string = "";
            }
            y1 y1Var = y1.f268007d;
            this.f268026d = 1;
            if (y2.V3(y2Var, i17, string, false, y1Var, this, 4, null) == aVar) {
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

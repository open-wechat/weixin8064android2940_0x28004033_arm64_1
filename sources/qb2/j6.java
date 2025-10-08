package qb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f334511d;

    /* renamed from: e */
    public final /* synthetic */ z52.h f334512e;

    /* renamed from: f */
    public final /* synthetic */ String f334513f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(z52.h hVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f334512e = hVar;
        this.f334513f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j6(this.f334512e, this.f334513f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f334511d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f334512e.field_animationPagUrl;
            i6 i6Var = new i6(this.f334513f);
            this.f334511d = 1;
            obj = q6.a(str, i6Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }
}

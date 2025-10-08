package qb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f334453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z52.h f334454e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(z52.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f334454e = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h6(this.f334454e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f334453d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f334454e.field_previewPagUrl;
            this.f334453d = 1;
            obj = q6.f(str, null, this, 2, null);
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

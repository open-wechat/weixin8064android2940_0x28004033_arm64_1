package r44;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f341997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f341998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f341999f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f342000g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(int i16, String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f341998e = i16;
        this.f341999f = str;
        this.f342000g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f341998e, this.f341999f, this.f342000g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f341997d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f64.o.f226133a.l(1L, (122 & 2) != 0 ? null : new Integer(this.f341998e), (122 & 4) != 0 ? null : new Integer(u.f342026f), (122 & 8) != 0 ? null : this.f341999f, (122 & 16) != 0 ? null : null, (122 & 32) != 0 ? null : null, (122 & 64) != 0 ? null : null);
            this.f341997d = 1;
            obj = this.f342000g.invoke(this);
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

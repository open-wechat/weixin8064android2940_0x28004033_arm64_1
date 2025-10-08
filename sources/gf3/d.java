package gf3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f237992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f237993e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f237994f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f237995g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(boolean z16, j jVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f237993e = z16;
        this.f237994f = jVar;
        this.f237995g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f237993e, this.f237994f, this.f237995g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f237992d;
        j jVar = this.f237994f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f237993e) {
                q qVarF = jVar.f();
                this.f237992d = 2;
                if (qVarF.b(this.f237995g, this) == aVar) {
                    return aVar;
                }
            } else {
                this.f237992d = 1;
                if (jVar.e(this) == aVar) {
                    return aVar;
                }
                jVar.h(false);
            }
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
            jVar.h(false);
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}

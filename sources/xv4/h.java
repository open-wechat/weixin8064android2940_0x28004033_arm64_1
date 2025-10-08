package xv4;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes7.dex */
public final class h extends l implements p {

    /* renamed from: d */
    public int f427923d;

    /* renamed from: e */
    public final /* synthetic */ j f427924e;

    /* renamed from: f */
    public final /* synthetic */ String f427925f;

    /* renamed from: g */
    public final /* synthetic */ String f427926g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f427924e = jVar;
        this.f427925f = str;
        this.f427926g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f427924e, this.f427925f, this.f427926g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f427923d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f427923d = 1;
            if (this.f427924e.aa(this.f427925f, this.f427926g, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}

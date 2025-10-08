package jk;

import android.media.AudioDeviceInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.u2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f280476d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f280477e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f280478f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AudioDeviceInfo f280479g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar, AudioDeviceInfo audioDeviceInfo, Continuation continuation) {
        super(2, continuation);
        this.f280478f = wVar;
        this.f280479g = audioDeviceInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t tVar = new t(this.f280478f, this.f280479g, continuation);
        tVar.f280477e = obj;
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        x0 x0Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f280476d;
        w wVar = this.f280478f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var3 = (x0) this.f280477e;
            q2 q2Var = wVar.f280490g;
            if (q2Var == null) {
                x0Var = x0Var3;
                wVar.f280490g = kotlinx.coroutines.l.b(x0Var, null, null, new s(wVar, this.f280479g, null), 3, null);
                return f0.f319900a;
            }
            this.f280477e = x0Var3;
            this.f280476d = 1;
            if (u2.d(q2Var, this) == aVar) {
                return aVar;
            }
            x0Var2 = x0Var3;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var2 = (x0) this.f280477e;
            ResultKt.throwOnFailure(obj);
        }
        x0Var = x0Var2;
        wVar.f280490g = kotlinx.coroutines.l.b(x0Var, null, null, new s(wVar, this.f280479g, null), 3, null);
        return f0.f319900a;
    }
}

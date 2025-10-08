package wl0;

import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f393332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f393333e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f393334f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(t tVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f393333e = tVar;
        this.f393334f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f393333e, this.f393334f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f393332d;
        f0 f0Var = f0.f319900a;
        t tVar = this.f393333e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f393332d = 1;
            if (tVar.s(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        tVar.N("GrabStopPreview");
        Bundle bundle = new Bundle();
        bundle.putString("camera_string", this.f393334f);
        i2 i2Var = tVar.f393396t;
        oh5.l lVar = new oh5.l(em0.g.f222063e, bundle);
        this.f393332d = 2;
        ((g3) i2Var).emit(lVar, this);
        return f0Var == aVar ? aVar : f0Var;
    }
}

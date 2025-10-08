package rq0;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348023e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f348023e = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i3(this.f348023e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348022d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c5 c5Var = this.f348023e;
            View view = c5Var.K;
            if (view == null) {
                kotlin.jvm.internal.o.o("doneButton");
                throw null;
            }
            view.setEnabled(true);
            y8 y8VarG3 = c5Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f348022d = 1;
            obj = y8.T3(y8VarG3, null, null, false, this, 7, null);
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

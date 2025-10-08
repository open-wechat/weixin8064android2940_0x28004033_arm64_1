package ke2;

import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import wq4.oq1;

/* loaded from: classes9.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f288924d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f288925e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f288926f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, TextView textView, Continuation continuation) {
        super(2, continuation);
        this.f288925e = xVar;
        this.f288926f = textView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f288925e, this.f288926f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288924d;
        TextView textView = this.f288926f;
        x xVar = this.f288925e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k72.r0 r0Var = xVar.f288930f;
            String string = textView.getText().toString();
            this.f288924d = 1;
            obj = r0Var.d4(string, null, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        u uVar = new u((oq1) obj, xVar, textView, null);
        this.f288924d = 2;
        if (kotlinx.coroutines.l.g(f3Var, uVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}

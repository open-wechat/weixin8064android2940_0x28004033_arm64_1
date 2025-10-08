package rg2;

import android.view.View;
import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f345692d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f345693e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i2 f345694f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(int i16, i2 i2Var, Continuation continuation) {
        super(2, continuation);
        this.f345693e = i16;
        this.f345694f = i2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e2(this.f345693e, this.f345694f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f345692d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = this.f345693e;
            if (i17 > 0) {
                this.f345692d = 1;
                if (kotlinx.coroutines.j1.b(i17, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        i2 i2Var = this.f345694f;
        View decorView = i2Var.getActivity().getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            viewGroup.addView(i2Var.C3(), -1, -1);
        }
        i2Var.C3().post(new d2(i2Var));
        return oh5.f0.f319900a;
    }
}

package s72;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o4 f353135e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f4 f353136f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(o4 o4Var, f4 f4Var, Continuation continuation) {
        super(2, continuation);
        this.f353135e = o4Var;
        this.f353136f = f4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m4(this.f353135e, this.f353136f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353134d;
        o4 o4Var = this.f353135e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f353134d = 1;
            obj = o4.M3(o4Var, false, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            o4Var.R3();
        }
        f4 f4Var = this.f353136f;
        if (f4Var.f352943b.hasStarted()) {
            com.tencent.mm.sdk.platformtools.m2.j(o4Var.f353190e, "[toastViewIn] view:" + f4Var.f352942a + " has started in anim.", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(o4Var.f353190e, "[toastViewIn] view:" + f4Var.f352942a, null);
            ViewGroup viewGroupN3 = o4Var.N3();
            if (viewGroupN3 != null) {
                viewGroupN3.setVisibility(0);
            }
            ViewGroup viewGroupN32 = o4Var.N3();
            if (viewGroupN32 != null) {
                viewGroupN32.addView(f4Var.f352942a);
            }
            f4Var.f352943b.setAnimationListener(new h4(o4Var, f4Var));
            f4Var.f352942a.startAnimation(f4Var.f352943b);
        }
        return oh5.f0.f319900a;
    }
}

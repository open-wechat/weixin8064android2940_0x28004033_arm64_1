package he2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;

/* loaded from: classes3.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f260902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f260903e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f260904f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b0 f260905g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(k kVar, View view, b0 b0Var, Continuation continuation) {
        super(2, continuation);
        this.f260903e = kVar;
        this.f260904f = view;
        this.f260905g = b0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f260903e, this.f260904f, this.f260905g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f260902d;
        k kVar = this.f260903e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = kVar.f260844f.f260804b;
            this.f260902d = 1;
            if (j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            }
            ResultKt.throwOnFailure(obj);
        }
        System.out.print((Object) "\t\u5927R:step1-1 begin scaleInAnim!");
        Object parent = this.f260904f.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            return null;
        }
        long j17 = kVar.f260844f.f260805c;
        this.f260902d = 2;
        this.f260905g.getClass();
        th5.n nVar = new th5.n(uh5.f.b(this));
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        AnimatorSet animatorSet = new AnimatorSet();
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        animatorSet.setDuration(150L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.16f), ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.16f));
        animatorSet.setDuration(j17);
        animatorSet.addListener(new t(c0Var, nVar));
        animatorSet.start();
        obj = nVar.a();
        if (obj == aVar) {
            return aVar;
        }
        return Boolean.valueOf(((Boolean) obj).booleanValue());
    }
}

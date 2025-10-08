package com.tencent.mm.plugin.finder.view;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f124228d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f124229e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f124230f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124231g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f124232h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FinderCommentEditText f124233i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ CharSequence f124234m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ CharSequence f124235n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(di5.l lVar, FinderCommentFooter finderCommentFooter, FrameLayout frameLayout, FinderCommentEditText finderCommentEditText, CharSequence charSequence, CharSequence charSequence2, Continuation continuation) {
        super(2, continuation);
        this.f124230f = lVar;
        this.f124231g = finderCommentFooter;
        this.f124232h = frameLayout;
        this.f124233i = finderCommentEditText;
        this.f124234m = charSequence;
        this.f124235n = charSequence2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g5 g5Var = new g5(this.f124230f, this.f124231g, this.f124232h, this.f124233i, this.f124234m, this.f124235n, continuation);
        g5Var.f124229e = obj;
        return g5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.e1 e1VarB;
        Object objF;
        Object objF2;
        View view;
        View view2;
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f124228d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f124229e;
            kotlinx.coroutines.e1 e1VarB2 = kotlinx.coroutines.l.b(x0Var, null, null, new e5(this.f124231g, this.f124232h, this.f124233i, this.f124234m, null), 3, null);
            e1VarB = kotlinx.coroutines.l.b(x0Var, null, null, new d5(this.f124231g, this.f124232h, this.f124233i, this.f124235n, null), 3, null);
            this.f124229e = e1VarB;
            this.f124228d = 1;
            objF = ((kotlinx.coroutines.f1) e1VarB2).f(this);
            if (objF == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                View view3 = (View) this.f124229e;
                ResultKt.throwOnFailure(obj);
                objF2 = obj;
                view = view3;
                view2 = (View) objF2;
                f0Var = oh5.f0.f319900a;
                if (view != null || view2 == null) {
                    Objects.toString(view);
                    Objects.toString(view2);
                    return f0Var;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.65f, 0.0f, 0.35f, 1.0f));
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.addUpdateListener(new a5(view));
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.65f, 0.0f, 0.35f, 1.0f));
                valueAnimatorOfFloat2.setDuration(200L);
                valueAnimatorOfFloat2.setStartDelay(100L);
                valueAnimatorOfFloat2.addUpdateListener(new b5(view2));
                AnimatorSet animatorSet = new AnimatorSet();
                FinderCommentEditText finderCommentEditText = this.f124233i;
                CharSequence charSequence = this.f124235n;
                FrameLayout frameLayout = this.f124232h;
                animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                c5 c5Var = new c5(finderCommentEditText, charSequence, frameLayout, view2, view);
                animatorSet.addListener(new f5(c5Var, c5Var, finderCommentEditText));
                this.f124230f.invoke(animatorSet);
                return f0Var;
            }
            e1VarB = (kotlinx.coroutines.e1) this.f124229e;
            ResultKt.throwOnFailure(obj);
            objF = obj;
        }
        View view4 = (View) objF;
        this.f124229e = view4;
        this.f124228d = 2;
        objF2 = e1VarB.f(this);
        if (objF2 == aVar) {
            return aVar;
        }
        view = view4;
        view2 = (View) objF2;
        f0Var = oh5.f0.f319900a;
        if (view != null) {
        }
        Objects.toString(view);
        Objects.toString(view2);
        return f0Var;
    }
}

package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ml0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107458d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ul0 f107459e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f107460f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Rect f107461g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f107462h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml0(ul0 ul0Var, View view, Rect rect, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f107459e = ul0Var;
        this.f107460f = view;
        this.f107461g = rect;
        this.f107462h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ml0(this.f107459e, this.f107460f, this.f107461g, this.f107462h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ml0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107458d;
        Rect rect = this.f107461g;
        View view = this.f107460f;
        ul0 ul0Var = this.f107459e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f107458d = 1;
            ul0Var.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            Path path = new Path();
            path.moveTo(0.0f, 0.0f);
            path.cubicTo(0.25f, 0.1f, 0.25f, 0.1f, 1.0f, 1.0f);
            PathInterpolator pathInterpolator = new PathInterpolator(path);
            View viewFindViewById = view.findViewById(R.id.hhb);
            View viewFindViewById2 = view.findViewById(R.id.t_a);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/IFinderLivePromoteItem", "hideBubbleAnim", "(Landroid/view/View;Landroid/graphics/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/IFinderLivePromoteItem", "hideBubbleAnim", "(Landroid/view/View;Landroid/graphics/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/plugin/IFinderLivePromoteItem", "hideBubbleAnim", "(Landroid/view/View;Landroid/graphics/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/plugin/IFinderLivePromoteItem", "hideBubbleAnim", "(Landroid/view/View;Landroid/graphics/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.3f);
            valueAnimatorOfFloat.addUpdateListener(new gl0(view, rect));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById, "alpha", 1.0f, 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, objectAnimatorOfFloat);
            animatorSet.setInterpolator(pathInterpolator);
            animatorSet.setDuration(333L);
            animatorSet.addListener(new hl0(nVar));
            animatorSet.start();
            Object objI = rVar.i();
            if (objI != aVar) {
                objI = f0Var;
            }
            if (objI == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f107462h.invoke();
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f107458d = 2;
        ul0Var.getClass();
        kotlinx.coroutines.r rVar2 = new kotlinx.coroutines.r(uh5.f.b(this), 1);
        rVar2.j();
        us4.n nVar2 = new us4.n(rVar2);
        Path path2 = new Path();
        path2.moveTo(0.0f, 0.0f);
        path2.cubicTo(0.25f, 0.1f, 0.25f, 0.1f, 1.0f, 1.0f);
        PathInterpolator pathInterpolator2 = new PathInterpolator(path2);
        View viewFindViewById3 = view.findViewById(R.id.hal);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view.findViewById(R.id.t_a), "alpha", 1.0f, 0.0f);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.3f, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new il0(view, rect, viewFindViewById3));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat2, valueAnimatorOfFloat2);
        animatorSet2.setInterpolator(pathInterpolator2);
        animatorSet2.setDuration(666L);
        animatorSet2.addListener(new jl0(nVar2));
        animatorSet2.start();
        Object objI2 = rVar2.i();
        if (objI2 != aVar) {
            objI2 = f0Var;
        }
        if (objI2 == aVar) {
            return aVar;
        }
        this.f107462h.invoke();
        return f0Var;
    }
}

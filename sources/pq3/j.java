package pq3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$$c;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f329971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f329972e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f329973f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f329974g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f329975h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(com.tencent.mm.ui.widget.dialog.r3 r3Var, int i16, p pVar, int i17, SnsInfo snsInfo, Continuation continuation) {
        super(2, continuation);
        this.f329971d = r3Var;
        this.f329972e = i16;
        this.f329973f = pVar;
        this.f329974g = i17;
        this.f329975h = snsInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1$1");
        j jVar = new j(this.f329971d, this.f329972e, this.f329973f, this.f329974g, this.f329975h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1$1");
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1$1");
        j jVar = (j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f329971d.dismiss();
        if (this.f329972e == 1) {
            p pVar = this.f329973f;
            SnsMethodCalculate.markStartTimeMs("access$setStarFeed$p", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            pVar.f330037f = true;
            SnsMethodCalculate.markEndTimeMs("access$setStarFeed$p", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            u7.e(this.f329973f.c(), this.f329973f.c().getString(R.string.jf7), R.raw.sns_icons_filled_top);
            gx3.x0.f256933a.a(1, this.f329974g, this.f329975h);
            p pVar2 = this.f329973f;
            SnsMethodCalculate.markStartTimeMs("access$doScaleVisibleAni", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            pVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("doScaleVisibleAni", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            View viewD = pVar2.d();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewD, arrayList.toArray(), "com/tencent/mm/plugin/sns/CommentDetailStarHelper", "doScaleVisibleAni", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewD.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewD, "com/tencent/mm/plugin/sns/CommentDetailStarHelper", "doScaleVisibleAni", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(pVar2.d(), "scaleX", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(pVar2.d(), "scaleY", 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(200L);
            animatorSet.setInterpolator(new LinearInterpolator());
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSet.start();
            SnsMethodCalculate.markEndTimeMs("doScaleVisibleAni", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            SnsMethodCalculate.markEndTimeMs("access$doScaleVisibleAni", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            p pVar3 = this.f329973f;
            SnsMethodCalculate.markStartTimeMs("access$getClickCallback$p", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            o2 o2Var = pVar3.f330036e;
            SnsMethodCalculate.markEndTimeMs("access$getClickCallback$p", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            if (o2Var != null) {
                ((SnsCommentDetailUI$$c) o2Var).a();
            }
        } else {
            p pVar4 = this.f329973f;
            SnsMethodCalculate.markStartTimeMs("access$setStarFeed$p", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            pVar4.f330037f = false;
            SnsMethodCalculate.markEndTimeMs("access$setStarFeed$p", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            u7.e(this.f329973f.c(), this.f329973f.c().getString(R.string.jey), R.raw.sns_icons_filled_top_off);
            gx3.x0.f256933a.a(2, this.f329974g, this.f329975h);
            p pVar5 = this.f329973f;
            SnsMethodCalculate.markStartTimeMs("access$doScaleGoneAni", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            pVar5.getClass();
            SnsMethodCalculate.markStartTimeMs("doScaleGoneAni", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(pVar5.d(), "scaleX", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(pVar5.d(), "scaleY", 1.0f, 0.0f);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setDuration(200L);
            animatorSet2.setInterpolator(new LinearInterpolator());
            animatorSet2.addListener(new m(pVar5));
            animatorSet2.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
            animatorSet2.start();
            SnsMethodCalculate.markEndTimeMs("doScaleGoneAni", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
            SnsMethodCalculate.markEndTimeMs("access$doScaleGoneAni", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        }
        if (this.f329974g == 1) {
            synchronized (ug0.k.f372755i) {
                rg0.j1.b().c();
                if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
            }
            ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).W3(this.f329975h.field_snsId, kt4.b.f294021d);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1$1");
        return f0Var;
    }
}

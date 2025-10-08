package s72;

import android.content.Context;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.convert.view.FinderLiveFeedToastView;
import java.util.ArrayList;
import pp2.qa;
import wq4.xh5;

/* loaded from: classes2.dex */
public final class i7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z7 f353017d;

    /* renamed from: e */
    public final /* synthetic */ xh5 f353018e;

    /* renamed from: f */
    public final /* synthetic */ Context f353019f;

    public i7(z7 z7Var, xh5 xh5Var, Context context) {
        this.f353017d = z7Var;
        this.f353018e = xh5Var;
        this.f353019f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderLiveFeedToastView finderLiveFeedToastView;
        Context context;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveSatisfactionQuestController$genSatisfactionView$1$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.q1 q1Var = yc2.q1.C2;
        z7 z7Var = this.f353017d;
        oh5.l lVar = new oh5.l("liveId", z7.N3(z7Var));
        oh5.l lVar2 = new oh5.l("feedId", z7.M3(z7Var));
        oh5.l lVar3 = new oh5.l("panel_sence", "1");
        xh5 xh5Var = this.f353018e;
        qa.j5(qaVar, q1Var, ph5.c1.k(lVar, lVar2, lVar3, new oh5.l("survey_select", String.valueOf(xh5Var.getInteger(0)))), null, null, null, null, false, 124, null);
        int integer = xh5Var.getInteger(0);
        c75.s0 s0Var = z7Var.f369882d.f369890i;
        if (s0Var == null || (context = s0Var.f20431e) == null) {
            finderLiveFeedToastView = null;
        } else {
            finderLiveFeedToastView = new FinderLiveFeedToastView(context);
            finderLiveFeedToastView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
            String string = context.getString(R.string.loi);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            finderLiveFeedToastView.setTitle(string);
            if (integer != 1) {
                String string2 = context.getString(R.string.loh);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                finderLiveFeedToastView.setDesc(string2);
                finderLiveFeedToastView.setDescClickListener(new j7(z7Var, finderLiveFeedToastView, integer));
            }
        }
        FinderLiveFeedToastView finderLiveFeedToastView2 = finderLiveFeedToastView;
        if (finderLiveFeedToastView2 != null) {
            AnimationSet animationSet = new AnimationSet(false);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, ((Number) ((oh5.n) z7Var.f353531n).getValue()).intValue(), 0.0f);
            translateAnimation.setDuration(300L);
            translateAnimation.setInterpolator(new DecelerateInterpolator());
            animationSet.addAnimation(alphaAnimation);
            animationSet.addAnimation(translateAnimation);
            animationSet.setFillAfter(true);
            AnimationSet animationSet2 = new AnimationSet(false);
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation2.setDuration(300L);
            animationSet2.addAnimation(alphaAnimation2);
            f4 f4Var = new f4(finderLiveFeedToastView2, animationSet, animationSet2, z7Var.f353534q, new h7(z7Var, xh5Var, this.f353019f));
            o4 o4Var = (o4) z7Var.A3(o4.class);
            if (o4Var != null) {
                o4Var.S3(f4Var);
            }
            z7Var.f353539v = true;
            z7Var.f353540w = Integer.valueOf(xh5Var.getInteger(0));
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa.w4((qa) mVarC2, yc2.r1.A2, ph5.c1.k(new oh5.l("liveId", z7.N3(z7Var)), new oh5.l("feedId", z7.M3(z7Var)), new oh5.l("panel_sence", "1"), new oh5.l("survey_select", String.valueOf(xh5Var.getInteger(0)))), null, null, null, null, false, 124, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveSatisfactionQuestController$genSatisfactionView$1$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

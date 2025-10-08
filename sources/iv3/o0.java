package iv3;

import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f272916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f272917e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f272918f;

    public o0(q1 q1Var, kotlin.jvm.internal.h0 h0Var, int i16) {
        this.f272916d = q1Var;
        this.f272917e = h0Var;
        this.f272918f = i16;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ViewGroup viewGroupI;
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startAnim$1$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent$startAnim$1$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent == null) {
            ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent$startAnim$1$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startAnim$1$3");
            return true;
        }
        int action = motionEvent.getAction();
        int i16 = this.f272918f;
        kotlin.jvm.internal.h0 h0Var = this.f272917e;
        kotlinx.coroutines.q2 q2VarD = null;
        q1 q1Var = this.f272916d;
        if (action == 0) {
            l lVar = q1.Y;
            SnsMethodCalculate.markStartTimeMs("access$cancelBreezeAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
            q1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("cancelBreezeAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
            com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "cancelBreezeAnim", null);
            ValueAnimator valueAnimator = q1Var.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ViewGroup viewGroupH = q1Var.H();
            if (viewGroupH != null) {
                viewGroupH.setScaleX(1.0f);
            }
            ViewGroup viewGroupH2 = q1Var.H();
            if (viewGroupH2 != null) {
                viewGroupH2.setScaleY(1.0f);
            }
            ViewGroup viewGroupG = q1Var.G();
            if (viewGroupG != null) {
                viewGroupG.setScaleX(1.0f);
            }
            ViewGroup viewGroupG2 = q1Var.G();
            if (viewGroupG2 != null) {
                viewGroupG2.setScaleY(1.0f);
            }
            SnsMethodCalculate.markEndTimeMs("cancelBreezeAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
            SnsMethodCalculate.markEndTimeMs("access$cancelBreezeAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
            kotlinx.coroutines.q2 q2Var = (kotlinx.coroutines.q2) h0Var.f292782d;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            ViewGroup viewGroupI2 = q1Var.I();
            if (viewGroupI2 != null) {
                viewGroupI2.setScaleX(0.95f);
            }
            ViewGroup viewGroupI3 = q1Var.I();
            if (viewGroupI3 != null) {
                viewGroupI3.setScaleY(0.95f);
            }
            ViewGroup viewGroupG3 = q1Var.G();
            if (viewGroupG3 != null) {
                viewGroupG3.setBackground(new ColorDrawable(x3.b.c(i16, -16777216, 0.15f)));
            }
            ViewGroup viewGroupH3 = q1Var.H();
            if (viewGroupH3 != null) {
                viewGroupH3.setBackground(null);
            }
        } else if (action == 1 || action == 3) {
            ViewGroup viewGroupI4 = q1Var.I();
            if (viewGroupI4 != null) {
                viewGroupI4.setScaleX(1.0f);
            }
            ViewGroup viewGroupI5 = q1Var.I();
            if (viewGroupI5 != null) {
                viewGroupI5.setScaleY(1.0f);
            }
            ViewGroup viewGroupG4 = q1Var.G();
            if (viewGroupG4 != null) {
                viewGroupG4.setBackground(new ColorDrawable(i16));
            }
            ViewGroup viewGroupH4 = q1Var.H();
            if (viewGroupH4 != null) {
                viewGroupH4.setBackground(new ColorDrawable(x3.b.i(i16, 38)));
            }
            if (motionEvent.getAction() == 1 && (viewGroupI = q1Var.I()) != null) {
                viewGroupI.performClick();
            }
            kotlinx.coroutines.q2 q2Var2 = (kotlinx.coroutines.q2) h0Var.f292782d;
            if (q2Var2 != null) {
                kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
            }
            kotlinx.coroutines.x0 x0VarH = q1Var.h();
            if (x0VarH != null) {
                SnsMethodCalculate.markStartTimeMs("access$getExceptionHandler$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
                kotlinx.coroutines.q0 q0Var = q1Var.f272963t;
                SnsMethodCalculate.markEndTimeMs("access$getExceptionHandler$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
                q2VarD = kotlinx.coroutines.l.d(x0VarH, q0Var, null, new n0(q1Var, null), 2, null);
            }
            h0Var.f292782d = q2VarD;
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent$startAnim$1$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startAnim$1$3");
        return true;
    }
}

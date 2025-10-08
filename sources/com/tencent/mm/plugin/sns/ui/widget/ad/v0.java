package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import uu3.p4;

/* loaded from: classes3.dex */
public abstract class v0 extends com.tencent.mm.plugin.sns.ui.widget.l {
    public final oh5.g A;
    public AnimatorSet B;

    /* renamed from: o */
    public final View f161198o;

    /* renamed from: p */
    public final Context f161199p;

    /* renamed from: q */
    public int f161200q;

    /* renamed from: r */
    public int f161201r;

    /* renamed from: s */
    public final oh5.g f161202s;

    /* renamed from: t */
    public final oh5.g f161203t;

    /* renamed from: u */
    public final oh5.g f161204u;

    /* renamed from: v */
    public final oh5.g f161205v;

    /* renamed from: w */
    public final oh5.g f161206w;

    /* renamed from: x */
    public final oh5.g f161207x;

    /* renamed from: y */
    public final oh5.g f161208y;

    /* renamed from: z */
    public final oh5.g f161209z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(View actionBtnContainer, Context context, String str, androidx.lifecycle.y yVar, View view) {
        super(str, yVar, view);
        kotlin.jvm.internal.o.g(actionBtnContainer, "actionBtnContainer");
        kotlin.jvm.internal.o.g(context, "context");
        this.f161198o = actionBtnContainer;
        this.f161199p = context;
        this.f161202s = oh5.h.a(new i(this, yVar));
        this.f161203t = oh5.h.a(new d(this));
        this.f161204u = oh5.h.a(new c(this));
        this.f161205v = oh5.h.a(new u0(this));
        this.f161206w = oh5.h.a(new t0(this));
        this.f161207x = oh5.h.a(new g(this));
        this.f161208y = oh5.h.a(new b(this));
        this.f161209z = oh5.h.a(new h(this));
        this.A = oh5.h.a(new f(this));
    }

    public static final void x(v0 v0Var) {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("access$processSingleImageViews", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        v0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("processSingleImageViews", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        SnsInfo snsInfo = (SnsInfo) v0Var.i();
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("processSingleImageViews", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
            str = "access$processSingleImageViews";
            str2 = "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent";
        } else {
            boolean z16 = !snsInfo.getAdXml().adMultiProductsInfo.a().isEmpty();
            Context context = v0Var.f161199p;
            if (z16) {
                bv3.z.c((String) snsInfo.getAdXml().adMultiProductsInfo.a().get(0), v0Var.M());
                ImageView imageViewM = v0Var.M();
                if (imageViewM != null) {
                    imageViewM.setClipToOutline(true);
                }
                ImageView imageViewM2 = v0Var.M();
                if (imageViewM2 != null) {
                    imageViewM2.setOutlineProvider(new a(is4.a.b(context, 4)));
                }
            } else {
                ImageView imageViewM3 = v0Var.M();
                if (imageViewM3 != null) {
                    imageViewM3.setVisibility(4);
                }
            }
            EdgeAlphaFrameLayout edgeAlphaFrameLayoutF = v0Var.F();
            int height = edgeAlphaFrameLayoutF != null ? edgeAlphaFrameLayoutF.getHeight() : is4.a.b(context, 48);
            EdgeAlphaFrameLayout edgeAlphaFrameLayoutF2 = v0Var.F();
            int width = edgeAlphaFrameLayoutF2 != null ? edgeAlphaFrameLayoutF2.getWidth() : is4.a.b(context, 200);
            ViewGroup viewGroupI = v0Var.I();
            if (viewGroupI != null) {
                viewGroupI.setVisibility(4);
            }
            TextView textViewL = v0Var.L();
            if (textViewL != null) {
                textViewL.setVisibility(4);
            }
            TextView textViewL2 = v0Var.L();
            if (textViewL2 != null) {
                textViewL2.setAlpha(1.0f);
            }
            TextView textViewL3 = v0Var.L();
            if (textViewL3 != null) {
                textViewL3.setTranslationY(0.0f);
            }
            TextView textViewL4 = v0Var.L();
            if (textViewL4 != null) {
                textViewL4.setTranslationX(0.0f);
            }
            ImageView imageViewM4 = v0Var.M();
            if (imageViewM4 != null) {
                imageViewM4.setVisibility(4);
            }
            ImageView imageViewM5 = v0Var.M();
            if (imageViewM5 != null) {
                imageViewM5.setAlpha(1.0f);
            }
            ImageView imageViewM6 = v0Var.M();
            if (imageViewM6 != null) {
                imageViewM6.setTranslationY(0.0f);
            }
            ImageView imageViewM7 = v0Var.M();
            if (imageViewM7 != null) {
                imageViewM7.setTranslationX(0.0f);
            }
            TextView textViewC = v0Var.C();
            if (textViewC != null) {
                textViewC.setTranslationY(0.0f);
            }
            TextView textViewB = v0Var.B();
            if (textViewB != null) {
                textViewB.setTranslationY(0.0f);
            }
            TextView textViewC2 = v0Var.C();
            if (textViewC2 != null) {
                textViewC2.setAlpha(1.0f);
            }
            TextView textViewB2 = v0Var.B();
            if (textViewB2 != null) {
                textViewB2.setAlpha(1.0f);
            }
            Button buttonA = v0Var.A();
            if (buttonA != null) {
                buttonA.setScaleX(1.0f);
            }
            Button buttonA2 = v0Var.A();
            if (buttonA2 != null) {
                buttonA2.setScaleY(1.0f);
            }
            AnimatorSet animatorSet = v0Var.B;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            v0Var.B = new AnimatorSet();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setStartDelay(3200L);
            valueAnimatorOfFloat.setDuration(1000L);
            p4 p4Var = p4.f375976a;
            valueAnimatorOfFloat.setInterpolator(p4Var.e());
            valueAnimatorOfFloat.addUpdateListener(new j(height, v0Var));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setStartDelay(3000L);
            valueAnimatorOfFloat2.setDuration(1000L);
            valueAnimatorOfFloat2.setInterpolator(p4Var.e());
            valueAnimatorOfFloat2.addUpdateListener(new k(height, v0Var));
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat3.setStartDelay(3400L);
            valueAnimatorOfFloat3.setDuration(1000L);
            valueAnimatorOfFloat3.setInterpolator(p4Var.e());
            valueAnimatorOfFloat3.addUpdateListener(new l(height, v0Var));
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat4.setStartDelay(3600L);
            valueAnimatorOfFloat4.setDuration(1000L);
            valueAnimatorOfFloat4.setInterpolator(p4Var.e());
            valueAnimatorOfFloat4.addUpdateListener(new m(height, v0Var));
            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat5.setStartDelay(11800L);
            valueAnimatorOfFloat5.setDuration(1000L);
            valueAnimatorOfFloat5.setInterpolator(p4Var.e());
            valueAnimatorOfFloat5.addUpdateListener(new n(v0Var));
            ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat6.setStartDelay(11100L);
            valueAnimatorOfFloat6.setDuration(1500L);
            valueAnimatorOfFloat6.setInterpolator(p4Var.e());
            valueAnimatorOfFloat6.addUpdateListener(new o(v0Var, width));
            ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
            str = "access$processSingleImageViews";
            valueAnimatorOfFloat7.setStartDelay(11000L);
            valueAnimatorOfFloat7.setDuration(1500L);
            valueAnimatorOfFloat7.setInterpolator(p4Var.e());
            valueAnimatorOfFloat7.addUpdateListener(new p(v0Var, width));
            ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(1.0f, 1.1f, 1.0f);
            valueAnimatorOfFloat8.setStartDelay(12200L);
            valueAnimatorOfFloat8.setDuration(600L);
            valueAnimatorOfFloat8.setInterpolator(p4Var.e());
            valueAnimatorOfFloat8.addUpdateListener(new q(v0Var));
            AnimatorSet animatorSet2 = v0Var.B;
            if (animatorSet2 != null) {
                animatorSet2.play(valueAnimatorOfFloat);
            }
            AnimatorSet animatorSet3 = v0Var.B;
            if (animatorSet3 != null) {
                animatorSet3.play(valueAnimatorOfFloat2);
            }
            AnimatorSet animatorSet4 = v0Var.B;
            if (animatorSet4 != null) {
                animatorSet4.play(valueAnimatorOfFloat3);
            }
            AnimatorSet animatorSet5 = v0Var.B;
            if (animatorSet5 != null) {
                animatorSet5.play(valueAnimatorOfFloat4);
            }
            AnimatorSet animatorSet6 = v0Var.B;
            if (animatorSet6 != null) {
                animatorSet6.play(valueAnimatorOfFloat5);
            }
            AnimatorSet animatorSet7 = v0Var.B;
            if (animatorSet7 != null) {
                animatorSet7.play(valueAnimatorOfFloat6);
            }
            AnimatorSet animatorSet8 = v0Var.B;
            if (animatorSet8 != null) {
                animatorSet8.play(valueAnimatorOfFloat7);
            }
            AnimatorSet animatorSet9 = v0Var.B;
            if (animatorSet9 != null) {
                animatorSet9.play(valueAnimatorOfFloat8);
            }
            AnimatorSet animatorSet10 = v0Var.B;
            if (animatorSet10 != null) {
                animatorSet10.addListener(new s(v0Var));
            }
            AnimatorSet animatorSet11 = v0Var.B;
            if (animatorSet11 != null) {
                animatorSet11.start();
            }
            str2 = "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent";
            SnsMethodCalculate.markEndTimeMs("processSingleImageViews", str2);
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:340:0x022b A[LOOP:2: B:338:0x0223->B:340:0x022b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0519  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void y(com.tencent.mm.plugin.sns.ui.widget.ad.v0 r27) {
        /*
            Method dump skipped, instructions count: 1378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.ad.v0.y(com.tencent.mm.plugin.sns.ui.widget.ad.v0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:339:0x0254 A[LOOP:2: B:337:0x024c->B:339:0x0254, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x050f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void z(com.tencent.mm.plugin.sns.ui.widget.ad.v0 r24) {
        /*
            Method dump skipped, instructions count: 1366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.ad.v0.z(com.tencent.mm.plugin.sns.ui.widget.ad.v0):void");
    }

    public final Button A() {
        SnsMethodCalculate.markStartTimeMs("getActionBtn", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        Button button = (Button) ((oh5.n) this.f161208y).getValue();
        SnsMethodCalculate.markEndTimeMs("getActionBtn", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return button;
    }

    public final TextView B() {
        SnsMethodCalculate.markStartTimeMs("getActionDesc", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        TextView textView = (TextView) ((oh5.n) this.f161204u).getValue();
        SnsMethodCalculate.markEndTimeMs("getActionDesc", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return textView;
    }

    public final TextView C() {
        SnsMethodCalculate.markStartTimeMs("getActionTitle", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        TextView textView = (TextView) ((oh5.n) this.f161203t).getValue();
        SnsMethodCalculate.markEndTimeMs("getActionTitle", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return textView;
    }

    public final float D(int i16) {
        SnsMethodCalculate.markStartTimeMs("getDp", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        float fB = is4.a.b(this.f161199p, i16);
        SnsMethodCalculate.markEndTimeMs("getDp", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return fB;
    }

    public final List E() {
        SnsMethodCalculate.markStartTimeMs("getImageContainerList", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        List list = (List) ((oh5.n) this.A).getValue();
        SnsMethodCalculate.markEndTimeMs("getImageContainerList", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return list;
    }

    public final EdgeAlphaFrameLayout F() {
        SnsMethodCalculate.markStartTimeMs("getLeftFrameLayout", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        EdgeAlphaFrameLayout edgeAlphaFrameLayout = (EdgeAlphaFrameLayout) ((oh5.n) this.f161207x).getValue();
        SnsMethodCalculate.markEndTimeMs("getLeftFrameLayout", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return edgeAlphaFrameLayout;
    }

    public final int G() {
        SnsMethodCalculate.markStartTimeMs("getMeasureDescHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        int i16 = this.f161201r;
        SnsMethodCalculate.markEndTimeMs("getMeasureDescHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return i16;
    }

    public final int H() {
        SnsMethodCalculate.markStartTimeMs("getMeasureTitleHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        int i16 = this.f161200q;
        SnsMethodCalculate.markEndTimeMs("getMeasureTitleHeight", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return i16;
    }

    public final ViewGroup I() {
        SnsMethodCalculate.markStartTimeMs("getMultiProductLayout", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f161209z).getValue();
        SnsMethodCalculate.markEndTimeMs("getMultiProductLayout", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return viewGroup;
    }

    public final int J() {
        ADXml adXml;
        com.tencent.mm.plugin.sns.storage.o0 o0Var;
        List listA;
        SnsMethodCalculate.markStartTimeMs("getMultiType", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        SnsInfo snsInfo = (SnsInfo) i();
        int size = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (o0Var = adXml.adMultiProductsInfo) == null || (listA = o0Var.a()) == null) ? 0 : listA.size();
        if (size > 3) {
            SnsMethodCalculate.markEndTimeMs("getMultiType", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
            return 3;
        }
        if (size < 1) {
            SnsMethodCalculate.markEndTimeMs("getMultiType", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
            return 1;
        }
        SnsMethodCalculate.markEndTimeMs("getMultiType", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return size;
    }

    public final ViewGroup K() {
        SnsMethodCalculate.markStartTimeMs("getMultiViewGroup", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f161202s).getValue();
        SnsMethodCalculate.markEndTimeMs("getMultiViewGroup", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return viewGroup;
    }

    public final TextView L() {
        SnsMethodCalculate.markStartTimeMs("getProductDesc", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        TextView textView = (TextView) ((oh5.n) this.f161206w).getValue();
        SnsMethodCalculate.markEndTimeMs("getProductDesc", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return textView;
    }

    public final ImageView M() {
        SnsMethodCalculate.markStartTimeMs("getSingleImage", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        ImageView imageView = (ImageView) ((oh5.n) this.f161205v).getValue();
        SnsMethodCalculate.markEndTimeMs("getSingleImage", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return imageView;
    }

    public abstract boolean N(SnsInfo snsInfo);

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        SnsInfo lastModel = (SnsInfo) obj;
        SnsInfo currentModel = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        kotlin.jvm.internal.o.g(lastModel, "lastModel");
        kotlin.jvm.internal.o.g(currentModel, "currentModel");
        boolean zB = kotlin.jvm.internal.o.b(lastModel.getSnsId(), currentModel.getSnsId());
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        return zB;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void p(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onDetach", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        SnsInfo model = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("onDetach", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        kotlin.jvm.internal.o.g(model, "model");
        super.p(model);
        AnimatorSet animatorSet = this.B;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        m2.j(j(), "onDetach " + model.getSnsId(), null);
        SnsMethodCalculate.markEndTimeMs("onDetach", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        SnsMethodCalculate.markEndTimeMs("onDetach", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
    }
}

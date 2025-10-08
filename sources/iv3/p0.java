package iv3;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* loaded from: classes4.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q1 f272939d;

    public p0(q1 q1Var) {
        this.f272939d = q1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        zx3.n nVarL;
        int iNextInt;
        String str6;
        double d16;
        double d17;
        int i16;
        Object[] objArr;
        List listA;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startAnim$1$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent$startAnim$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = q1.Y;
        SnsMethodCalculate.markStartTimeMs("access$triggerNumAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        q1 q1Var = this.f272939d;
        q1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("triggerNumAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "triggerNumAnim", null);
        q1Var.N++;
        n nVar = q1Var.T;
        nVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getTotalLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
        int i17 = nVar.f272898c;
        SnsMethodCalculate.markEndTimeMs("getTotalLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
        SnsMethodCalculate.markStartTimeMs("setTotalLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
        nVar.f272898c = i17 + 1;
        SnsMethodCalculate.markEndTimeMs("setTotalLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
        n nVar2 = q1Var.T;
        nVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("getContinuousLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
        int i18 = nVar2.f272899d;
        SnsMethodCalculate.markEndTimeMs("getContinuousLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
        SnsMethodCalculate.markStartTimeMs("setContinuousLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
        nVar2.f272899d = i18 + 1;
        SnsMethodCalculate.markEndTimeMs("setContinuousLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
        StringBuilder sb6 = new StringBuilder("x");
        int i19 = q1Var.N;
        sb6.append(i19 > 999 ? "999+" : String.valueOf(i19));
        sb6.append(' ');
        String string = sb6.toString();
        TextView textViewN = q1Var.N();
        if (textViewN != null) {
            textViewN.setText(string);
        }
        TextView textViewN2 = q1Var.N();
        if (textViewN2 != null) {
            textViewN2.setPivotX(0.0f);
        }
        TextView textViewN3 = q1Var.N();
        if (textViewN3 != null) {
            textViewN3.setPivotY(q1Var.I() != null ? r11.getMeasuredHeight() : 0);
        }
        ValueAnimator valueAnimator = q1Var.M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        q1Var.M = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setInterpolator(uu3.p4.f375976a.f());
        }
        ValueAnimator valueAnimator2 = q1Var.M;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(150L);
        }
        ValueAnimator valueAnimator3 = q1Var.M;
        if (valueAnimator3 != null) {
            valueAnimator3.addUpdateListener(new p1(q1Var));
        }
        ValueAnimator valueAnimator4 = q1Var.M;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
        SnsMethodCalculate.markEndTimeMs("triggerNumAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        SnsMethodCalculate.markEndTimeMs("access$triggerNumAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        q1.D(q1Var);
        SnsMethodCalculate.markStartTimeMs("setClickHapticFeedback", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
        pw3.x0.H0(new long[]{0, 100});
        SnsMethodCalculate.markEndTimeMs("setClickHapticFeedback", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
        SnsMethodCalculate.markStartTimeMs("access$triggerBarAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        SnsMethodCalculate.markStartTimeMs("triggerBarAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "triggerBarAnim", null);
        if (q1Var.Q >= 10) {
            com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "currentAnimBarCount is " + q1Var.Q + " > 10", null);
            SnsMethodCalculate.markEndTimeMs("triggerBarAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        } else {
            n nVar3 = q1Var.T;
            nVar3.getClass();
            SnsMethodCalculate.markStartTimeMs("getBannerPlayCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            int i26 = nVar3.f272900e;
            SnsMethodCalculate.markEndTimeMs("getBannerPlayCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            SnsMethodCalculate.markStartTimeMs("setBannerPlayCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            nVar3.f272900e = i26 + 1;
            SnsMethodCalculate.markEndTimeMs("setBannerPlayCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            AdSocialAttitudeView adSocialAttitudeView = q1Var.f272958o;
            Context context = adSocialAttitudeView != null ? adSocialAttitudeView.getContext() : null;
            if (context != null) {
                SnsInfo snsInfo = (SnsInfo) q1Var.i();
                if (snsInfo == null || (nVarL = q1Var.L(snsInfo)) == null) {
                    str = "access$triggerBarAnim";
                    str2 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent";
                    str3 = "onClick";
                    str4 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startAnim$1$4";
                    SnsMethodCalculate.markEndTimeMs("triggerBarAnim", str2);
                } else {
                    zx3.g gVarA = nVarL.a();
                    int size = (gVarA == null || (listA = gVarA.a()) == null) ? 0 : listA.size();
                    if (size < 2) {
                        SnsMethodCalculate.markEndTimeMs("triggerBarAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
                    } else {
                        AdAttitudePlayView adAttitudePlayView = q1Var.f272959p;
                        int width = adAttitudePlayView != null ? adAttitudePlayView.getWidth() : 0;
                        AdAttitudePlayView adAttitudePlayView2 = q1Var.f272959p;
                        int height = adAttitudePlayView2 != null ? adAttitudePlayView2.getHeight() : 0;
                        double d18 = width * q1.f272951b0;
                        double d19 = height - q1.f272954e0;
                        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
                        int i27 = q1Var.O;
                        Random random = q1Var.f272964u;
                        if (i27 == -1) {
                            iNextInt = random.nextInt(size);
                        } else {
                            iNextInt = random.nextInt(size - 1);
                            if (iNextInt >= q1Var.O) {
                                iNextInt++;
                            }
                        }
                        q1Var.O = iNextInt;
                        int i28 = q1Var.P;
                        if (i28 == -1) {
                            str = "access$triggerBarAnim";
                            str6 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent";
                            d16 = d19;
                            str3 = "onClick";
                            d17 = -1.0d;
                        } else {
                            str3 = "onClick";
                            double d26 = i28;
                            double d27 = q1.f272953d0;
                            if (d26 > d27) {
                                str = "access$triggerBarAnim";
                                str6 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent";
                                d16 = d19;
                                d17 = 2 * d27;
                            } else {
                                str = "access$triggerBarAnim";
                                str6 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent";
                                d16 = d19;
                                d17 = d27 + d26;
                            }
                        }
                        str4 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startAnim$1$4";
                        com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "triggerBarAnim begin,end = " + d18 + ',' + d16 + " lastBannerOffY " + q1Var.P + " holeY = " + d17, null);
                        if (d16 >= d18) {
                            double d28 = d16 - d18;
                            if (d28 <= d17 || q1Var.P == -1) {
                                i16 = width;
                                int i29 = (int) d18;
                                int iNextInt2 = random.nextInt((((int) d16) - i29) + 1) + i29;
                                f0Var.f292775d = iNextInt2;
                                q1Var.P = iNextInt2;
                                objArr = null;
                                com.tencent.mm.sdk.platformtools.m2.e(q1Var.j(), "triggerBarAnim just random off " + f0Var.f292775d, null);
                            } else {
                                int iNextInt3 = random.nextInt((int) ((d28 - d17) + 1));
                                com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "triggerBarAnim rInt = " + iNextInt3, null);
                                double d29 = (double) iNextInt3;
                                i16 = width;
                                int i36 = (d29 + d18 > ((double) q1Var.P) - (d17 / ((double) 2)) ? (int) (d29 + d17) : iNextInt3) + ((int) d18);
                                f0Var.f292775d = i36;
                                q1Var.P = i36;
                                objArr = null;
                            }
                            com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "triggerBarAnim thisTimeOffY " + f0Var.f292775d, objArr);
                            kotlinx.coroutines.x0 x0VarH = q1Var.h();
                            if (x0VarH != null) {
                                kotlinx.coroutines.l.d(x0VarH, q1Var.f272963t, null, new n1(context, i16, f0Var, q1Var, iNextInt, nVarL, null), 2, null);
                            }
                            str2 = str6;
                            SnsMethodCalculate.markEndTimeMs("triggerBarAnim", str2);
                        } else {
                            str2 = str6;
                            com.tencent.mm.sdk.platformtools.m2.e(q1Var.j(), "endOffY < beginOffY, just return", null);
                            String strJ = q1Var.j();
                            SnsMethodCalculate.markStartTimeMs("reportErrorInfo$default", "com.tencent.mm.plugin.sns.data.SnsAdErrorUtils");
                            pw3.p.a(strJ, "continuous component endOffY small than beginOffY", -1);
                            SnsMethodCalculate.markEndTimeMs("reportErrorInfo$default", "com.tencent.mm.plugin.sns.data.SnsAdErrorUtils");
                            SnsMethodCalculate.markEndTimeMs("triggerBarAnim", str2);
                        }
                    }
                }
                str5 = str;
                SnsMethodCalculate.markEndTimeMs(str5, str2);
                String str7 = str3;
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent$startAnim$1$4", "android/view/View$OnClickListener", str7, "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs(str7, str4);
            }
            SnsMethodCalculate.markEndTimeMs("triggerBarAnim", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
        }
        str3 = "onClick";
        str4 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startAnim$1$4";
        str5 = "access$triggerBarAnim";
        str2 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent";
        SnsMethodCalculate.markEndTimeMs(str5, str2);
        String str72 = str3;
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdContinuousLikeComponent$startAnim$1$4", "android/view/View$OnClickListener", str72, "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs(str72, str4);
    }
}

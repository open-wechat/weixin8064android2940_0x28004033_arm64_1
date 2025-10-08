package w13;

import android.animation.ValueAnimator;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class e implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388351a;

    public e(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI) {
        this.f388351a = luckyMoneyF2FQRCodeUI;
    }

    public void a(ValueAnimator valueAnimator, View view) {
        float f16;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = this.f388351a;
        if (fFloatValue == 0.0f) {
            luckyMoneyF2FQRCodeUI.P = view.getTranslationX();
            luckyMoneyF2FQRCodeUI.Q = view.getTranslationY();
            View viewFindViewById = view.findViewById(R.id.j1z);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$12", "update", "(Landroid/animation/ValueAnimator;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$12", "update", "(Landroid/animation/ValueAnimator;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        float f17 = 1.0f - fFloatValue;
        view.setTranslationX(luckyMoneyF2FQRCodeUI.P * f17);
        view.setTranslationY((luckyMoneyF2FQRCodeUI.Q * f17) - ((luckyMoneyF2FQRCodeUI.A.getHeight() + (luckyMoneyF2FQRCodeUI.Q * 8.0f)) * fFloatValue));
        float f18 = (0.5f * fFloatValue) + 1.0f;
        view.setScaleX(f18);
        view.setScaleY(f18);
        Pair pair = (Pair) ((LinkedList) luckyMoneyF2FQRCodeUI.f136423w).peek();
        if (pair != null && !x8.K0(luckyMoneyF2FQRCodeUI.M) && luckyMoneyF2FQRCodeUI.M.equals(pair.first)) {
            View view2 = luckyMoneyF2FQRCodeUI.F;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(fFloatValue));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$12", "update", "(Landroid/animation/ValueAnimator;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$12", "update", "(Landroid/animation/ValueAnimator;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        m2.j("LuckyMoneyF2FQRCodeUI", "fireworkBottomLayer %f", Float.valueOf(fFloatValue));
        if (fFloatValue >= 0.9f) {
            float f19 = f17 * 10.0f;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(f19));
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$12", "update", "(Landroid/animation/ValueAnimator;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$12", "update", "(Landroid/animation/ValueAnimator;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view3 = luckyMoneyF2FQRCodeUI.f136405m;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Float.valueOf(1.0f - f19));
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$12", "update", "(Landroid/animation/ValueAnimator;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$12", "update", "(Landroid/animation/ValueAnimator;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            luckyMoneyF2FQRCodeUI.f136405m.setScaleX(fFloatValue);
            luckyMoneyF2FQRCodeUI.f136405m.setScaleY(fFloatValue);
            View view4 = luckyMoneyF2FQRCodeUI.f136405m;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$12", "update", "(Landroid/animation/ValueAnimator;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$12", "update", "(Landroid/animation/ValueAnimator;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f16 = 1.0f;
        } else {
            f16 = 1.0f;
        }
        if (fFloatValue == f16) {
            luckyMoneyF2FQRCodeUI.I.a("packet_received.m4a");
            ShuffleView shuffleView = luckyMoneyF2FQRCodeUI.A;
            shuffleView.removeView(shuffleView.getExitView());
            luckyMoneyF2FQRCodeUI.f136406n = (ImageView) luckyMoneyF2FQRCodeUI.f136405m.findViewById(R.id.j67);
            luckyMoneyF2FQRCodeUI.f136407o = (TextView) luckyMoneyF2FQRCodeUI.f136405m.findViewById(R.id.j68);
            luckyMoneyF2FQRCodeUI.f136408p = (TextView) luckyMoneyF2FQRCodeUI.f136405m.findViewById(R.id.j5p);
            Pair pair2 = (Pair) ((LinkedList) luckyMoneyF2FQRCodeUI.f136423w).poll();
            if (pair2 != null) {
                z4.b(luckyMoneyF2FQRCodeUI.f136406n, null, (String) pair2.first);
                z4.E(luckyMoneyF2FQRCodeUI, luckyMoneyF2FQRCodeUI.f136407o, z4.m((String) pair2.first));
                luckyMoneyF2FQRCodeUI.f136408p.setText(r1.o(((Integer) pair2.second).intValue() / 100.0d));
                if (!x8.K0(luckyMoneyF2FQRCodeUI.M) && luckyMoneyF2FQRCodeUI.M.equals(pair2.first)) {
                    fy0.a.a(luckyMoneyF2FQRCodeUI.D, luckyMoneyF2FQRCodeUI.f136427x1).d(800, 100L);
                    fy0.a.a(luckyMoneyF2FQRCodeUI.E, luckyMoneyF2FQRCodeUI.f136430y1).d(800, 100L);
                    luckyMoneyF2FQRCodeUI.I.a("most_lucky.m4a");
                    if (((Integer) pair2.second).intValue() >= 19000) {
                        luckyMoneyF2FQRCodeUI.I.a("whistle.m4a");
                    }
                }
            }
            luckyMoneyF2FQRCodeUI.N.start();
        }
    }
}

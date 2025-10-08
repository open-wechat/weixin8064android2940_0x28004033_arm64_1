package ef4;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class s1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ WeCoinIncomeDetailView f221093d;

    public s1(WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f221093d = weCoinIncomeDetailView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Long l16 = (Long) obj;
        WeCoinIncomeDetailView weCoinIncomeDetailView = this.f221093d;
        df4.s sVar = weCoinIncomeDetailView.f169160t;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        Long l17 = (Long) sVar.f211049f.getValue();
        if (l17 == null) {
            l17 = 0L;
        }
        long jLongValue = l17.longValue();
        df4.s sVar2 = weCoinIncomeDetailView.f169160t;
        if (sVar2 == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        if (sVar2.f211056p && jLongValue <= 0) {
            View view2 = weCoinIncomeDetailView.f169152i;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("newIncomeLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = weCoinIncomeDetailView.C;
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view4 = weCoinIncomeDetailView.A;
            if (view4 != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view5 = weCoinIncomeDetailView.f169152i;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("newIncomeLayout");
                throw null;
            }
            TextView textView = (TextView) view5.findViewById(R.id.qda);
            kotlin.jvm.internal.o.d(textView);
            sj.a(textView);
            df4.s sVar3 = weCoinIncomeDetailView.f169160t;
            if (sVar3 == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            textView.setText(sVar3.f211057q);
            View view6 = weCoinIncomeDetailView.f169152i;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("newIncomeLayout");
                throw null;
            }
            ViewGroup viewGroup = (ViewGroup) view6.findViewById(R.id.qdc);
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.qdd);
            kotlin.jvm.internal.o.d(l16);
            if (l16.longValue() > 0) {
                WeCoinIncomeDetailView.K6(weCoinIncomeDetailView, l16.longValue(), viewGroup, textView2);
                return;
            } else {
                viewGroup.setVisibility(8);
                return;
            }
        }
        View view7 = weCoinIncomeDetailView.f169152i;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("newIncomeLayout");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view7, arrayList4.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view8 = weCoinIncomeDetailView.A;
        if (view8 != null) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view8, arrayList5.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        kotlin.jvm.internal.o.d(l16);
        if (l16.longValue() > 0) {
            WeCoinIncomeDetailView.K6(weCoinIncomeDetailView, l16.longValue(), weCoinIncomeDetailView.C, weCoinIncomeDetailView.D);
        } else {
            View view9 = weCoinIncomeDetailView.C;
            if (view9 != null) {
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(view9, arrayList6.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        df4.s sVar4 = weCoinIncomeDetailView.f169160t;
        if (sVar4 == null) {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
        if (sVar4.f211057q.length() == 0) {
            TextView textView3 = weCoinIncomeDetailView.B;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        } else {
            TextView textView4 = weCoinIncomeDetailView.B;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            TextView textView5 = weCoinIncomeDetailView.B;
            if (textView5 != null) {
                df4.s sVar5 = weCoinIncomeDetailView.f169160t;
                if (sVar5 == null) {
                    kotlin.jvm.internal.o.o("mViewModel");
                    throw null;
                }
                textView5.setText(sVar5.f211057q);
            }
            View view10 = weCoinIncomeDetailView.C;
            if (view10 != null && view10.getVisibility() == 0) {
                TextView textView6 = weCoinIncomeDetailView.B;
                Object layoutParams = textView6 != null ? textView6.getLayoutParams() : null;
                marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = (int) weCoinIncomeDetailView.getContext().getResources().getDimension(R.dimen.dv);
                }
            } else {
                TextView textView7 = weCoinIncomeDetailView.B;
                Object layoutParams2 = textView7 != null ? textView7.getLayoutParams() : null;
                marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = 0;
                }
            }
        }
        View view11 = weCoinIncomeDetailView.C;
        if (view11 != null && view11.getVisibility() == 0) {
            return;
        }
        TextView textView8 = weCoinIncomeDetailView.B;
        if ((textView8 != null && textView8.getVisibility() == 0) || (view = weCoinIncomeDetailView.A) == null) {
            return;
        }
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view, arrayList7.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinIncomeDetailView$bindData$3", "onChanged", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

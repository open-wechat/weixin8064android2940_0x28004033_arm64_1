package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class a00 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ b00 f111201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a00(b00 b00Var) {
        super(2);
        this.f111201d = b00Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        b00 b00Var = this.f111201d;
        if (jLongValue2 != b00Var.f111292n) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveVisitorGameTeamPaymentBottomPage", "updateWecoinBalance: requestId not match, requestId:" + jLongValue2 + ", wecoinBalanceRequestId:" + b00Var.f111292n, null);
        } else {
            if (jLongValue < 0) {
                qb2.dd ddVar = b00Var.f111296r;
                jLongValue = ddVar != null ? ((qb2.e4) ddVar).Q() : -1L;
            }
            if (jLongValue >= 0) {
                com.tencent.mm.plugin.finder.live.plugin.i iVar = b00Var.f111297s;
                zd2.v0 v0Var = iVar != null ? (zd2.v0) iVar.P0(zd2.v0.class) : null;
                if (v0Var != null) {
                    v0Var.t5(jLongValue);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveVisitorGameTeamPaymentBottomPage", "showWeCoinBalance " + jLongValue, null);
                ViewGroup viewGroup = b00Var.f111290i;
                if (viewGroup != null) {
                    viewGroup.setBackgroundResource(R.drawable.a3f);
                }
                View view = b00Var.f111287f;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamPaymentBottomPage", "showWeCoinBalance", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamPaymentBottomPage", "showWeCoinBalance", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                TextView textView = b00Var.f111288g;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = b00Var.f111288g;
                if (textView2 != null) {
                    textView2.setText(String.valueOf(jLongValue));
                }
                View view2 = b00Var.f111289h;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamPaymentBottomPage", "showWeCoinBalance", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamPaymentBottomPage", "showWeCoinBalance", "(J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ProgressBar progressBar = b00Var.f111291m;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

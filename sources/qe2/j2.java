package qe2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import md2.k4;
import org.json.JSONException;
import wq4.or1;
import wq4.tr1;

/* loaded from: classes.dex */
public final class j2 extends c75.r {
    public static final void n(j2 j2Var, c75.s0 s0Var, String str) {
        j2Var.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        o3 o3Var = new o3(s0Var.f20431e, 2, 2);
        Context context = s0Var.f20431e;
        o3Var.w(context.getResources().getString(R.string.f46425vi));
        o3Var.F = new i2(o3Var);
        o3Var.v(1);
        o3Var.q(context.getResources().getString(R.string.f46511xy));
        oj.o0(o3Var.C.getPaint(), 0.8f);
        TextView textView = new TextView(context);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9, null));
        textView.setText(str);
        o3Var.j(textView);
        o3Var.A();
    }

    @Override // c75.r
    public int e() {
        return R.layout.f44997au2;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws JSONException, NumberFormatException {
        sf2.z2 item = (sf2.z2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.ir9);
        tr1 tr1Var = item.f355700d;
        textView.setText(tr1Var.getString(4));
        TextView textView2 = (TextView) holder.n(R.id.is5);
        Object[] objArr = {Integer.valueOf(tr1Var.getInteger(6)), k4.f304092a.K0((or1) tr1Var.getCustom(5))};
        Context context = holder.f20431e;
        textView2.setText(context.getString(R.string.dqe, objArr));
        ((TextView) holder.n(R.id.is6)).setText(qp4.m1.d("yyyy-MM-dd HH:mm", tr1Var.getInteger(2)));
        View viewN = holder.n(R.id.irz);
        int i18 = item.f355701e ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersHeaderConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderLotteryWinnerListHeader;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersHeaderConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderLotteryWinnerListHeader;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView3 = (TextView) holder.n(R.id.qlv);
        textView3.setVisibility(!j45.t.b(context) ? 8 : 0);
        l3.f336213a.f(textView3);
        String str = item.f355703g;
        if (str == null || str.length() == 0) {
            ((TextView) holder.n(R.id.bwy)).setVisibility(8);
            ((WeImageView) holder.n(R.id.bwz)).setVisibility(8);
            return;
        }
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433894v, "");
        ((TextView) holder.n(R.id.bwy)).setOnClickListener(new g2(item, this, holder));
        ((WeImageView) holder.n(R.id.bwz)).setOnClickListener(new h2(this, holder, item));
        ((TextView) holder.n(R.id.bwy)).setVisibility(0);
        ((WeImageView) holder.n(R.id.bwz)).setVisibility(0);
        if (item.f355704h == 1) {
            ((TextView) holder.n(R.id.bwy)).setText(context.getResources().getString(R.string.dqg));
            ((TextView) holder.n(R.id.bwy)).setTextColor(context.getResources().getColor(R.color.UN_BW_0_Alpha_0_5, null));
        } else {
            ((TextView) holder.n(R.id.bwy)).setText(context.getResources().getString(R.string.dqf));
            ((TextView) holder.n(R.id.bwy)).setTextColor(context.getResources().getColor(R.color.f36137vo, null));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}

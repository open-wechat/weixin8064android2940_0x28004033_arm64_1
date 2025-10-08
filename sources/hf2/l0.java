package hf2;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f261160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f261161e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Button f261162f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f261163g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f261164h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f261165i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f261166m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ TextView f261167n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ TextView f261168o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ TextView f261169p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ CheckBox f261170q;

    public l0(y0 y0Var, TextView textView, Button button, View view, TextView textView2, TextView textView3, View view2, TextView textView4, TextView textView5, TextView textView6, CheckBox checkBox) {
        this.f261160d = y0Var;
        this.f261161e = textView;
        this.f261162f = button;
        this.f261163g = view;
        this.f261164h = textView2;
        this.f261165i = textView3;
        this.f261166m = view2;
        this.f261167n = textView4;
        this.f261168o = textView5;
        this.f261169p = textView6;
        this.f261170q = checkBox;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$pay$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y0 y0Var = this.f261160d;
        y0Var.f261244d = false;
        this.f261161e.setVisibility(4);
        this.f261162f.setText(y0Var.getContext().getString(R.string.em_));
        View payMonthlyLayout = this.f261163g;
        kotlin.jvm.internal.o.f(payMonthlyLayout, "$payMonthlyLayout");
        TextView payMonthlyType = this.f261164h;
        kotlin.jvm.internal.o.f(payMonthlyType, "$payMonthlyType");
        TextView payMonthlyPrice = this.f261165i;
        kotlin.jvm.internal.o.f(payMonthlyPrice, "$payMonthlyPrice");
        y0Var.G3(false, payMonthlyLayout, payMonthlyType, payMonthlyPrice);
        View payOneLayout = this.f261166m;
        kotlin.jvm.internal.o.f(payOneLayout, "$payOneLayout");
        TextView payOneType = this.f261167n;
        kotlin.jvm.internal.o.f(payOneType, "$payOneType");
        TextView payOnePrice = this.f261168o;
        kotlin.jvm.internal.o.f(payOnePrice, "$payOnePrice");
        y0Var.G3(true, payOneLayout, payOneType, payOnePrice);
        TextView agreement = this.f261169p;
        kotlin.jvm.internal.o.f(agreement, "$agreement");
        CheckBox checkbox = this.f261170q;
        kotlin.jvm.internal.o.f(checkbox, "$checkbox");
        y0Var.F3(agreement, checkbox, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$pay$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

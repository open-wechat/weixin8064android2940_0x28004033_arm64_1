package hf2;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f261148d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f261149e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Button f261150f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f261151g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f261152h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f261153i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f261154m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ TextView f261155n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ TextView f261156o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ TextView f261157p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ CheckBox f261158q;

    public k0(y0 y0Var, TextView textView, Button button, View view, TextView textView2, TextView textView3, View view2, TextView textView4, TextView textView5, TextView textView6, CheckBox checkBox) {
        this.f261148d = y0Var;
        this.f261149e = textView;
        this.f261150f = button;
        this.f261151g = view;
        this.f261152h = textView2;
        this.f261153i = textView3;
        this.f261154m = view2;
        this.f261155n = textView4;
        this.f261156o = textView5;
        this.f261157p = textView6;
        this.f261158q = checkBox;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$pay$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y0 y0Var = this.f261148d;
        y0Var.f261244d = true;
        this.f261149e.setVisibility(0);
        this.f261150f.setText(y0Var.getContext().getString(R.string.f47790em2));
        View payMonthlyLayout = this.f261151g;
        kotlin.jvm.internal.o.f(payMonthlyLayout, "$payMonthlyLayout");
        TextView payMonthlyType = this.f261152h;
        kotlin.jvm.internal.o.f(payMonthlyType, "$payMonthlyType");
        TextView payMonthlyPrice = this.f261153i;
        kotlin.jvm.internal.o.f(payMonthlyPrice, "$payMonthlyPrice");
        y0Var.G3(true, payMonthlyLayout, payMonthlyType, payMonthlyPrice);
        View payOneLayout = this.f261154m;
        kotlin.jvm.internal.o.f(payOneLayout, "$payOneLayout");
        TextView payOneType = this.f261155n;
        kotlin.jvm.internal.o.f(payOneType, "$payOneType");
        TextView payOnePrice = this.f261156o;
        kotlin.jvm.internal.o.f(payOnePrice, "$payOnePrice");
        y0Var.G3(false, payOneLayout, payOneType, payOnePrice);
        TextView agreement = this.f261157p;
        kotlin.jvm.internal.o.f(agreement, "$agreement");
        CheckBox checkbox = this.f261158q;
        kotlin.jvm.internal.o.f(checkbox, "$checkbox");
        y0Var.F3(agreement, checkbox, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$pay$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

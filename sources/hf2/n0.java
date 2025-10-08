package hf2;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes3.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f261184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f261185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CheckBox f261186f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f261187g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Button f261188h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f261189i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f261190m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ v1 f261191n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f261192o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Integer f261193p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Integer f261194q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f261195r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ di5.l f261196s;

    public n0(int i16, y0 y0Var, CheckBox checkBox, View view, Button button, View view2, View view3, v1 v1Var, String str, Integer num, Integer num2, int i17, di5.l lVar) {
        this.f261184d = i16;
        this.f261185e = y0Var;
        this.f261186f = checkBox;
        this.f261187g = view;
        this.f261188h = button;
        this.f261189i = view2;
        this.f261190m = view3;
        this.f261191n = v1Var;
        this.f261192o = str;
        this.f261193p = num;
        this.f261194q = num2;
        this.f261195r = i17;
        this.f261196s = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$pay$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = this.f261184d;
        y0 y0Var = this.f261185e;
        if (i16 == 1) {
            u7.m(y0Var.getContext(), y0Var.getContext().getResources().getString(R.string.f47787m42));
            ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$pay$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!this.f261186f.isChecked()) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(y0Var.getActivity().getApplicationContext(), R.anim.f34634bg);
            kotlin.jvm.internal.o.f(animationLoadAnimation, "loadAnimation(...)");
            this.f261187g.startAnimation(animationLoadAnimation);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$pay$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f261188h.setClickable(false);
        this.f261189i.setClickable(false);
        this.f261190m.setClickable(false);
        boolean z16 = y0Var.f261244d;
        this.f261191n.o();
        y0Var.f261247g = true;
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new m0(z16, this.f261185e, this.f261192o, this.f261193p, this.f261194q, this.f261195r, this.f261188h, this.f261189i, this.f261190m, this.f261196s, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberPayUIC$pay$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.uc2;
import wq4.wc2;

/* loaded from: classes.dex */
public final class st implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeImageView f127797d;

    /* renamed from: e */
    public final /* synthetic */ List f127798e;

    /* renamed from: f */
    public final /* synthetic */ bu f127799f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f127800g;

    /* renamed from: h */
    public final /* synthetic */ wc2 f127801h;

    /* renamed from: i */
    public final /* synthetic */ uc2 f127802i;

    /* renamed from: m */
    public final /* synthetic */ int f127803m;

    public st(WeImageView weImageView, List list, bu buVar, c75.s0 s0Var, wc2 wc2Var, uc2 uc2Var, int i16) {
        this.f127797d = weImageView;
        this.f127798e = list;
        this.f127799f = buVar;
        this.f127800g = s0Var;
        this.f127801h = wc2Var;
        this.f127802i = uc2Var;
        this.f127803m = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC$refreshScoreLayout$1$starView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeImageView weImageView = this.f127797d;
        int i16 = 0;
        weImageView.setClickable(false);
        weImageView.setFocusable(false);
        Iterator it = this.f127798e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c75.s0 s0Var = this.f127800g;
            if (!zHasNext) {
                uc2 answer = this.f127802i;
                kotlin.jvm.internal.o.f(answer, "$answer");
                this.f127799f.E3(s0Var, this.f127801h, answer, "");
                ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC$refreshScoreLayout$1$starView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            View view2 = (View) next;
            if (i16 <= this.f127803m) {
                WeImageView weImageView2 = view2 instanceof WeImageView ? (WeImageView) view2 : null;
                if (weImageView2 != null) {
                    weImageView2.setIconColor(s0Var.f20431e.getResources().getColor(R.color.Yellow_100));
                }
            }
            i16 = i17;
        }
    }
}

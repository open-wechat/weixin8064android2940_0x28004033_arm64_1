package com.tencent.mm.plugin.finder.view;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class bg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPostTextModifyView f123880d;

    public bg(FinderPostTextModifyView finderPostTextModifyView) {
        this.f123880d = finderPostTextModifyView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPostTextModifyView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderPostTextModifyView finderPostTextModifyView = this.f123880d;
        if (!finderPostTextModifyView.f123612t.isEmpty()) {
            finderPostTextModifyView.k();
        } else {
            finderPostTextModifyView.l();
        }
        ko koVar = finderPostTextModifyView.f123616x;
        if (koVar != null) {
            vi2.u0 u0Var = (vi2.u0) koVar;
            AppCompatActivity activity = u0Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).hideVKB();
            u0Var.E3(u0Var.f382394J);
            u0Var.E3(u0Var.K);
        }
        finderPostTextModifyView.f123604i.setText((CharSequence) null);
        if (finderPostTextModifyView.f123611s == sf2.p6.f355523e) {
            finderPostTextModifyView.f123614v += 0;
        } else {
            finderPostTextModifyView.f123615w += 0;
        }
        ko koVar2 = finderPostTextModifyView.f123616x;
        if (koVar2 != null) {
            ((vi2.u0) koVar2).C3();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPostTextModifyView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

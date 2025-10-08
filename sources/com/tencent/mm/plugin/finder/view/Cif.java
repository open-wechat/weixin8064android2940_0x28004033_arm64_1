package com.tencent.mm.plugin.finder.view;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* renamed from: com.tencent.mm.plugin.finder.view.if, reason: invalid class name */
/* loaded from: classes2.dex */
public final class Cif implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hf f124356d;

    public Cif(hf hfVar) {
        this.f124356d = hfVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPostFooter$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vi2.u0 u0Var = (vi2.u0) this.f124356d;
        u0Var.getClass();
        u0Var.B3("#", "");
        if (u0Var.L3().getVisibility() == 8) {
            AppCompatActivity activity = u0Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).showVKB();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPostFooter$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

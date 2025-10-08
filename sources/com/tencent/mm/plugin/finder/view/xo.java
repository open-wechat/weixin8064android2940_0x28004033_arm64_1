package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class xo implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f125348d;

    /* renamed from: e */
    public final /* synthetic */ ap f125349e;

    public xo(View view, ap apVar) {
        this.f125348d = view;
        this.f125349e = apVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditText editText;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/LiveChargeInputCoinValueBottomPage$getView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f125348d;
        if (view2 != null && (editText = (EditText) view2.findViewById(R.id.c14)) != null) {
            j42.n.b(editText, true);
            editText.clearFocus();
            Context context = view2.getContext();
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity != null) {
                mMActivity.hideVKB(editText);
            }
        }
        view2.postDelayed(new wo(this.f125349e), 300L);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/LiveChargeInputCoinValueBottomPage$getView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

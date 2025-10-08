package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class jm implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f124450d;

    /* renamed from: e */
    public final /* synthetic */ om f124451e;

    public jm(View view, om omVar) {
        this.f124450d = view;
        this.f124451e = omVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MMEditText mMEditText;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/GameTeamInputCoinValueBottomPage$getView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f124450d;
        if (view2 != null && (mMEditText = (MMEditText) view2.findViewById(R.id.c14)) != null) {
            mMEditText.clearFocus();
            Context context = view2.getContext();
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity != null) {
                mMActivity.hideVKB(mMEditText);
            }
        }
        view2.postDelayed(new im(this.f124451e), 300L);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/GameTeamInputCoinValueBottomPage$getView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

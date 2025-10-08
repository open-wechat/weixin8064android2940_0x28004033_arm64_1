package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class hm implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMEditText f124326d;

    /* renamed from: e */
    public final /* synthetic */ om f124327e;

    public hm(MMEditText mMEditText, om omVar) {
        this.f124326d = mMEditText;
        this.f124327e = omVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/GameTeamInputCoinValueBottomPage$getView$1$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.isEnabled()) {
            MMEditText mMEditText = this.f124326d;
            if (mMEditText.getText().toString().length() > 0) {
                ((em) this.f124327e.f124769e).d(Integer.parseInt(mMEditText.getText().toString()));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/GameTeamInputCoinValueBottomPage$getView$1$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

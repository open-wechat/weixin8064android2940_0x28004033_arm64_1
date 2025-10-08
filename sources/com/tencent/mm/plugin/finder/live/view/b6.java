package com.tencent.mm.plugin.finder.live.view;

import android.text.Editable;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c6 f109803d;

    public b6(c6 c6Var, String str) {
        this.f109803d = c6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Editable text;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveExtendReadingEditWidget$refreshTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c6 c6Var = this.f109803d;
        MMEditText mMEditText = c6Var.K;
        if (mMEditText != null) {
            mMEditText.setText("");
        }
        TextView textView = c6Var.L;
        if (textView != null) {
            textView.setVisibility(4);
        }
        MMEditText mMEditText2 = c6Var.K;
        if (mMEditText2 != null) {
            mMEditText2.setSelection((mMEditText2 == null || (text = mMEditText2.getText()) == null) ? 0 : text.length());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveExtendReadingEditWidget$refreshTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class k8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderExtendReadingEditView f124482d;

    public k8(FinderExtendReadingEditView finderExtendReadingEditView, String str) {
        this.f124482d = finderExtendReadingEditView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderExtendReadingEditView$refreshTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderExtendReadingEditView finderExtendReadingEditView = this.f124482d;
        finderExtendReadingEditView.f123254i.setText("");
        finderExtendReadingEditView.f123255m.setVisibility(8);
        finderExtendReadingEditView.f123257o.setVisibility(0);
        MMEditText mMEditText = finderExtendReadingEditView.f123254i;
        mMEditText.setSelection(mMEditText.getText().length());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderExtendReadingEditView$refreshTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class y8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCreateVisitorModeUI f104928d;

    public y8(FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI) {
        this.f104928d = finderLiveCreateVisitorModeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveCreateVisitorModeUI$initLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI = this.f104928d;
        MMEditText mMEditText = finderLiveCreateVisitorModeUI.f103563x;
        if (mMEditText != null) {
            mMEditText.setText("");
        }
        ImageView imageView = finderLiveCreateVisitorModeUI.f103564y;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveCreateVisitorModeUI$initLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

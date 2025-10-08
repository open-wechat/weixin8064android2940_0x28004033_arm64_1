package com.tencent.mm.plugin.finder.view;

import android.widget.PopupWindow;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class p3 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f124781d;

    public p3(FinderCollapsibleTextView finderCollapsibleTextView) {
        this.f124781d = finderCollapsibleTextView;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f124781d.getContentTextView().setBackgroundResource(R.color.a9e);
    }
}

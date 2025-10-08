package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class y5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f125360d;

    public y5(FinderCommentFooter finderCommentFooter) {
        this.f125360d = finderCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderCommentFooter.G1;
        FinderCommentFooter finderCommentFooter = this.f125360d;
        finderCommentFooter.getEditText().requestFocus();
        if (!(finderCommentFooter.getContext() instanceof MMActivity)) {
            InputMethodManager inputMethodManager = (InputMethodManager) finderCommentFooter.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(finderCommentFooter.getEditText(), 0);
                return;
            }
            return;
        }
        Context context = finderCommentFooter.getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            mMActivity.showVKB();
        }
    }
}

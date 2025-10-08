package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextStatusCommentFooter f122655d;

    public v0(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122655d = textStatusCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.storage.y2 y2Var = TextStatusCommentFooter.N;
        TextStatusCommentFooter textStatusCommentFooter = this.f122655d;
        textStatusCommentFooter.getEditText().requestFocus();
        if (!(textStatusCommentFooter.getContext() instanceof MMActivity)) {
            InputMethodManager inputMethodManager = (InputMethodManager) textStatusCommentFooter.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(textStatusCommentFooter.getEditText(), 0);
                return;
            }
            return;
        }
        Context context = textStatusCommentFooter.getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            mMActivity.showVKB();
        }
    }
}

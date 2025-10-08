package cz4;

import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes9.dex */
public final class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f207161d;

    public j2(k2 k2Var) {
        this.f207161d = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FTSEditTextView ftsEditText;
        FTSEditTextView ftsEditText2;
        k2 k2Var = this.f207161d;
        FTSSearchView fTSSearchView = k2Var.f207170d;
        if (fTSSearchView != null && (ftsEditText2 = fTSSearchView.getFtsEditText()) != null) {
            ftsEditText2.m();
        }
        FTSSearchView fTSSearchView2 = k2Var.f207170d;
        if (fTSSearchView2 == null || (ftsEditText = fTSSearchView2.getFtsEditText()) == null) {
            return;
        }
        ftsEditText.s();
    }
}

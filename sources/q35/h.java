package q35;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.search.FTSEditTextView;

/* loaded from: classes.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSEditTextView f332890d;

    public h(FTSEditTextView fTSEditTextView) {
        this.f332890d = fTSEditTextView;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSEditTextView fTSEditTextView = this.f332890d;
        ((InputMethodManager) fTSEditTextView.getContext().getSystemService("input_method")).showSoftInput(fTSEditTextView.f196600g, 0);
    }
}

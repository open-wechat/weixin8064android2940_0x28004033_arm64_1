package q35;

import android.text.method.TextKeyListener;
import android.view.View;
import com.tencent.mm.ui.search.FTSEditTextView;

/* loaded from: classes13.dex */
public class j implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSEditTextView f332892d;

    public j(FTSEditTextView fTSEditTextView) {
        this.f332892d = fTSEditTextView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        FTSEditTextView fTSEditTextView = this.f332892d;
        m mVar = fTSEditTextView.E;
        if (mVar != null) {
            mVar.R1(z16);
        }
        if (z16) {
            fTSEditTextView.f196600g.setEllipsize(null);
            fTSEditTextView.f196600g.setKeyListener(new TextKeyListener(TextKeyListener.Capitalize.NONE, false));
            fTSEditTextView.m();
            fTSEditTextView.r();
        }
        fTSEditTextView.l(z16);
    }
}

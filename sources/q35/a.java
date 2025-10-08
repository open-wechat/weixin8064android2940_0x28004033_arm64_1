package q35;

import android.view.View;
import com.tencent.mm.ui.search.FTSEditTextView;

/* loaded from: classes13.dex */
public class a implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSEditTextView f332880d;

    public a(FTSEditTextView fTSEditTextView) {
        this.f332880d = fTSEditTextView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        FTSEditTextView fTSEditTextView = this.f332880d;
        m mVar = fTSEditTextView.E;
        if (mVar != null) {
            mVar.R1(z16);
        }
        fTSEditTextView.l(z16);
    }
}

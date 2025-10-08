package q35;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.ui.search.FTSEditTextView;

/* loaded from: classes13.dex */
public class d implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSEditTextView f332886d;

    public d(FTSEditTextView fTSEditTextView) {
        this.f332886d = fTSEditTextView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        FTSEditTextView fTSEditTextView;
        m mVar;
        if (3 != i16 || (mVar = (fTSEditTextView = this.f332886d).E) == null) {
            return false;
        }
        mVar.A0();
        return fTSEditTextView.E.G0();
    }
}

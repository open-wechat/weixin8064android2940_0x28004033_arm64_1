package q35;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.ui.search.FTSEditTextView;

/* loaded from: classes13.dex */
public class c implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSEditTextView f332884d;

    public c(FTSEditTextView fTSEditTextView) {
        this.f332884d = fTSEditTextView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        FTSEditTextView fTSEditTextView = this.f332884d;
        String totalQuery = fTSEditTextView.getTotalQuery();
        String str = fTSEditTextView.f196614x;
        if (totalQuery == str || totalQuery.equals(str)) {
            return;
        }
        fTSEditTextView.f196614x = totalQuery;
        if (fTSEditTextView.f196610t) {
            return;
        }
        if (totalQuery.length() > 0) {
            fTSEditTextView.f196599f.setVisibility(0);
        } else {
            fTSEditTextView.f196599f.setVisibility(8);
        }
        FTSEditTextView.a(fTSEditTextView);
    }
}

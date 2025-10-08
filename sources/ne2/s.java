package ne2;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class s implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ w f310788d;

    public s(w wVar) {
        this.f310788d = wVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws NumberFormatException {
        long j16;
        TextView textView;
        String string;
        if (editable == null || (string = editable.toString()) == null) {
            j16 = 0;
        } else {
            try {
                j16 = Long.parseLong(string);
            } catch (NumberFormatException unused) {
            }
        }
        w wVar = this.f310788d;
        if (j16 <= 0) {
            View view = wVar.f111734f;
            textView = view instanceof TextView ? (TextView) view : null;
            if (textView != null) {
                textView.setEnabled(false);
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
                return;
            }
            return;
        }
        View view2 = wVar.f111734f;
        textView = view2 instanceof TextView ? (TextView) view2 : null;
        if (textView != null) {
            textView.setEnabled(true);
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.aaz));
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

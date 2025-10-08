package x62;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.q3;

/* loaded from: classes3.dex */
public class d implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ h f421017d;

    public d(h hVar) {
        this.f421017d = hVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int iC;
        h hVar = this.f421017d;
        hVar.M.removeTextChangedListener(this);
        if (editable != null) {
            String string = editable.toString();
            if (x8.K0(string) || q3.f(string) <= 120 || (iC = q3.c(120, string)) <= 0 || iC >= 120 || iC >= string.length()) {
                hVar.Q.setVisibility(4);
                hVar.B();
            } else {
                hVar.M.setText(string.substring(0, iC + 1));
                EditText editText = hVar.M;
                editText.setSelection(editText.getText().length());
                hVar.Q.setVisibility(0);
                hVar.Q.setText(hVar.M.getContext().getString(R.string.g9u, 60));
                Button button = hVar.N;
                button.setEnabled(false);
                Context context = hVar.P;
                button.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_2));
                button.setBackground(context.getDrawable(R.drawable.jy));
            }
        } else {
            hVar.Q.setVisibility(4);
            hVar.B();
        }
        hVar.M.addTextChangedListener(this);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

package tw4;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.ui.vj;

/* loaded from: classes.dex */
public class b3 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ f3 f367580d;

    public b3(f3 f3Var) {
        this.f367580d = f3Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int iC;
        f3 f3Var = this.f367580d;
        f3Var.M.removeTextChangedListener(this);
        if (editable != null) {
            String string = editable.toString();
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                f3Var.R.setVisibility(4);
                f3Var.B();
            } else {
                int iF = com.tencent.mm.ui.tools.q3.f(string);
                if (iF > 0) {
                    Button button = f3Var.N;
                    button.setEnabled(true);
                    Context context = f3Var.P;
                    button.setTextColor(context.getResources().getColor(R.color.io));
                    button.setBackground(context.getDrawable(R.drawable.jk));
                } else {
                    f3Var.B();
                }
                com.tencent.mm.ui.tools.q3.d(f3Var.Q, string);
                int i16 = f3Var.Q;
                if (iF <= i16 || (iC = com.tencent.mm.ui.tools.q3.c(i16, string)) <= 0 || iC >= f3Var.Q || iC >= string.length()) {
                    f3Var.R.setVisibility(4);
                } else {
                    f3Var.M.setText(string.substring(0, iC + 1));
                    EditText editText = f3Var.M;
                    editText.setSelection(editText.getText().length());
                    f3Var.R.setVisibility(0);
                    vj.a();
                    f3Var.R.setText(f3Var.M.getContext().getString(R.string.g9t, Integer.valueOf(f3Var.Q / 2)));
                }
            }
        } else {
            f3Var.R.setVisibility(4);
            f3Var.B();
        }
        f3Var.M.addTextChangedListener(this);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

package y45;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class h1 implements TextWatcher {

    /* renamed from: d */
    public final EditText f429840d;

    /* renamed from: e */
    public final TextView f429841e;

    /* renamed from: f */
    public final int f429842f;

    /* renamed from: g */
    public boolean f429843g = false;

    public h1(EditText editText, TextView textView, int i16) {
        this.f429840d = editText;
        this.f429841e = textView;
        this.f429842f = i16;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16;
        EditText editText = this.f429840d;
        String string = editable.toString();
        int i17 = 0;
        int i18 = 0;
        String str = "";
        while (true) {
            int length = string.length();
            i16 = this.f429842f;
            if (i17 < length) {
                i18 = x8.z0(string.charAt(i17)) ? i18 + 2 : i18 + 1;
                if (i18 > i16) {
                    break;
                }
                str = str + string.charAt(i17);
                i17++;
            } else {
                break;
            }
        }
        if (i18 > i16) {
            try {
                editText.setText(str);
                if (this.f429843g) {
                    editText.setSelection(0);
                } else {
                    editText.setSelection(editText.getText().toString().length());
                }
                this.f429843g = false;
            } catch (Exception e16) {
                this.f429843g = true;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMEditText", "error " + e16.getMessage(), null);
                editText.setText(str);
                editText.setSelection(0);
            }
        }
        int i19 = i16 - i18;
        int i26 = i19 >= 0 ? i19 : 0;
        TextView textView = this.f429841e;
        if (textView != null) {
            textView.setText("" + (i26 / 2));
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

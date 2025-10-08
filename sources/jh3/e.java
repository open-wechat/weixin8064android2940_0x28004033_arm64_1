package jh3;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes6.dex */
public class e implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public int f280041d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f280042e;

    public e(j jVar) {
        this.f280042e = jVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        String string = charSequence.toString();
        j jVar = this.f280042e;
        int selectionStart = jVar.f280051c.getContentEditText().getSelectionStart();
        String string2 = "";
        if (string != null) {
            StringBuilder sb6 = new StringBuilder(string.replaceAll(" ", ""));
            int length = sb6.length();
            if (length >= 4) {
                sb6.insert(3, ' ');
            }
            if (length >= 8) {
                sb6.insert(8, ' ');
            }
            string2 = sb6.toString();
            int length2 = string2.length();
            int i19 = this.f280041d;
            if (length2 > i19) {
                if ((selectionStart == 4 || selectionStart == 9) && i18 == 1) {
                    selectionStart++;
                } else if ((selectionStart == 4 || selectionStart == 9) && i18 > 1) {
                    selectionStart += i18;
                }
            } else if (length2 < i19 && (selectionStart == 4 || selectionStart == 9)) {
                selectionStart--;
            }
            this.f280041d = length2;
        }
        if (string.equals(string2)) {
            return;
        }
        jVar.f280051c.getContentEditText().setText(string2);
        if (selectionStart < this.f280041d) {
            jVar.f280051c.getContentEditText().setSelection(selectionStart);
        } else {
            jVar.f280051c.getContentEditText().setSelection(this.f280041d);
        }
    }
}

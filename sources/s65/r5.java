package s65;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.view.StickerEditText;

/* loaded from: classes3.dex */
public final class r5 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StickerEditText f352622d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f352623e;

    public r5(StickerEditText stickerEditText, int i16) {
        this.f352622d = stickerEditText;
        this.f352623e = i16;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        StickerEditText stickerEditText = this.f352622d;
        int lineCount = stickerEditText.getLineCount();
        int i16 = this.f352623e;
        if (lineCount > i16) {
            CharSequence text = stickerEditText.getText();
            if (text == null) {
                text = "";
            }
            int i17 = 0;
            for (int i18 = 0; i18 < text.length(); i18++) {
                if (text.charAt(i18) == '\n') {
                    i17++;
                }
            }
            if (i17 >= i16) {
                stickerEditText.getClass();
                int iH = -1;
                for (int i19 = 0; i19 < i16; i19++) {
                    iH = wk5.n0.H(text, '\n', iH + 1, false, 4, null);
                    if (iH == -1) {
                        break;
                    }
                }
                CharSequence charSequenceSubSequence = text.subSequence(0, iH);
                stickerEditText.setText(charSequenceSubSequence);
                stickerEditText.setSelection(charSequenceSubSequence.length());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

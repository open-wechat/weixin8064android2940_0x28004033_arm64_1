package ge3;

import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.emoji.view.EmojiPanelInputComponent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.widget.MMClearEditText;

/* loaded from: classes7.dex */
public final class m implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ u f237799d;

    public m(u uVar) {
        this.f237799d = uVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        Editable text;
        TextPaint paint;
        u uVar = this.f237799d;
        MMClearEditText mMClearEditText = uVar.f237813n;
        if (mMClearEditText != null) {
            mMClearEditText.removeTextChangedListener(uVar.f237815p);
        }
        String strValueOf = String.valueOf(editable);
        MMClearEditText mMClearEditText2 = uVar.f237813n;
        nt1.m mVar = new nt1.m(strValueOf, (mMClearEditText2 == null || (paint = mMClearEditText2.getPaint()) == null) ? 0 : (int) paint.getTextSize());
        o3 o3Var = o3.MODE_CHINESE_AS_2;
        int iA = mVar.a(o3Var);
        m2.j(uVar.f237809g, "afterTextChanged inputCount:" + iA, null);
        String strValueOf2 = String.valueOf(editable);
        int i16 = uVar.f237810h;
        if (iA > i16) {
            strValueOf2 = mVar.b(i16, o3Var);
            TextView textView = uVar.f237814o;
            if (textView != null) {
                textView.setText(uVar.f237808f.getString(R.string.hg7, Integer.valueOf(uVar.f237810h / 2)));
            }
            TextView textView2 = uVar.f237814o;
            if (textView2 != null) {
                textView2.setTextColor(is4.a.d(uVar.f237808f, R.color.a31));
            }
            TextView textView3 = uVar.f237814o;
            if (textView3 != null) {
                textView3.performHapticFeedback(3, 2);
            }
            MMClearEditText mMClearEditText3 = uVar.f237813n;
            if (mMClearEditText3 != null) {
                mMClearEditText3.setText(z05.d.a(uVar.f237808f, strValueOf2));
            }
            MMClearEditText mMClearEditText4 = uVar.f237813n;
            if (mMClearEditText4 != null) {
                mMClearEditText4.setSelection((mMClearEditText4 == null || (text = mMClearEditText4.getText()) == null) ? 0 : text.length());
            }
            if (uVar.f237817r.e()) {
                uVar.f237817r.c(3000L, 3000L);
            }
        } else if (iA < i16) {
            uVar.f237817r.d();
            strValueOf2 = String.valueOf(editable);
            TextView textView4 = uVar.f237814o;
            if (textView4 != null) {
                textView4.setText(uVar.f237808f.getString(R.string.hg8));
            }
            TextView textView5 = uVar.f237814o;
            if (textView5 != null) {
                textView5.setTextColor(is4.a.d(uVar.f237808f, R.color.jj));
            }
        }
        MMClearEditText mMClearEditText5 = uVar.f237813n;
        if (mMClearEditText5 != null) {
            mMClearEditText5.addTextChangedListener(uVar.f237815p);
        }
        View viewFindViewById = uVar.findViewById(R.id.khs);
        if (viewFindViewById != null) {
            viewFindViewById.setEnabled(!kotlin.jvm.internal.o.b(strValueOf2, uVar.f237812m));
        }
        if (iA > 0) {
            EmojiPanelInputComponent emojiPanelInputComponent = uVar.f237811i;
            if (emojiPanelInputComponent != null) {
                emojiPanelInputComponent.setSmileySendButtonEnable(true);
                return;
            }
            return;
        }
        EmojiPanelInputComponent emojiPanelInputComponent2 = uVar.f237811i;
        if (emojiPanelInputComponent2 != null) {
            emojiPanelInputComponent2.setSmileySendButtonEnable(false);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

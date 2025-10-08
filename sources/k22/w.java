package k22;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class w implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ EditText f285838d;

    /* renamed from: e */
    public final /* synthetic */ s0 f285839e;

    /* renamed from: f */
    public final /* synthetic */ b0 f285840f;

    public w(EditText editText, s0 s0Var, b0 b0Var) {
        this.f285838d = editText;
        this.f285839e = s0Var;
        this.f285840f = b0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        EditText editText = this.f285838d;
        Editable text = editText.getText();
        editText.post(new v(editText, text));
        if (text == null || text.length() == 0) {
            Context context = editText.getContext();
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity != null) {
                mMActivity.hideVKB();
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        EditText editText = this.f285838d;
        Editable text = editText.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        boolean z16 = text.length() > 0;
        s0 s0Var = this.f285839e;
        if (z16) {
            WeImageView weImageView = (WeImageView) s0Var.n(R.id.qvy);
            if (weImageView != null) {
                weImageView.setVisibility(0);
            }
        } else {
            WeImageView weImageView2 = (WeImageView) s0Var.n(R.id.qvy);
            if (weImageView2 != null) {
                weImageView2.setVisibility(8);
            }
        }
        s sVar = this.f285840f.f285811e;
        if (sVar != null) {
            String string = charSequence != null ? charSequence.toString() : null;
            Editable text2 = editText.getText();
            kotlin.jvm.internal.o.f(text2, "getText(...)");
            sVar.a(string, text2.length() > 0);
        }
    }
}

package tw4;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMTagPanel;

/* loaded from: classes3.dex */
public class j6 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMTagPanel f367697d;

    public j6(MMTagPanel mMTagPanel) {
        this.f367697d = mMTagPanel;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string = editable.toString();
        MMTagPanel mMTagPanel = this.f367697d;
        t6 t6Var = mMTagPanel.C;
        if (t6Var != null) {
            t6Var.g(string);
        }
        if (mMTagPanel.c(mMTagPanel.F, editable, string, this).length() <= 0) {
            mMTagPanel.F.setBackground(null);
            return;
        }
        mMTagPanel.h();
        if (mMTagPanel.I) {
            return;
        }
        mMTagPanel.F.setBackground(mMTagPanel.getResources().getDrawable(R.drawable.f38679aj2));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

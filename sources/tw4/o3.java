package tw4;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMLimitedClearEditText;

/* loaded from: classes.dex */
public final class o3 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMLimitedClearEditText f367742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f367743e;

    public o3(MMLimitedClearEditText mMLimitedClearEditText, Context context) {
        this.f367742d = mMLimitedClearEditText;
        this.f367743e = context;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int iG = com.tencent.mm.ui.tools.q3.g(String.valueOf(editable));
        MMLimitedClearEditText mMLimitedClearEditText = this.f367742d;
        int textLimitLength = mMLimitedClearEditText.getTextLimitLength() - mMLimitedClearEditText.getLeftLengthToShowRemainTips();
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            mMLimitedClearEditText.getTextLimitLength();
            mMLimitedClearEditText.getLeftLengthToShowRemainTips();
        }
        if (mMLimitedClearEditText.getTextLimitLength() <= 0) {
            return;
        }
        int textLimitLength2 = mMLimitedClearEditText.getTextLimitLength();
        Context context = this.f367743e;
        if (iG > textLimitLength2) {
            mMLimitedClearEditText.f185856g.setText(mMLimitedClearEditText.getResources().getString(R.string.ncp, Integer.valueOf(iG - mMLimitedClearEditText.getTextLimitLength())));
            mMLimitedClearEditText.f185856g.setTextColor(is4.a.d(context, R.color.Red_100));
            mMLimitedClearEditText.f185856g.setVisibility(0);
        } else if (mMLimitedClearEditText.getTextLimitLength() == iG) {
            mMLimitedClearEditText.f185856g.setText(mMLimitedClearEditText.getResources().getString(R.string.ncq));
            mMLimitedClearEditText.f185856g.setTextColor(is4.a.d(context, R.color.FG_2));
            mMLimitedClearEditText.f185856g.setVisibility(0);
        } else if (iG >= textLimitLength) {
            mMLimitedClearEditText.f185856g.setText(mMLimitedClearEditText.getResources().getString(R.string.ncr, Integer.valueOf(mMLimitedClearEditText.getTextLimitLength() - iG)));
            mMLimitedClearEditText.f185856g.setTextColor(is4.a.d(context, R.color.FG_2));
            mMLimitedClearEditText.f185856g.setVisibility(0);
        } else {
            mMLimitedClearEditText.f185856g.setVisibility(8);
        }
        if (mMLimitedClearEditText.f185856g.getVisibility() == 0) {
            TextView textView = mMLimitedClearEditText.f185856g;
            textView.announceForAccessibility(textView.getText());
        }
        MMLimitedClearEditText.a(mMLimitedClearEditText);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        this.f367742d.setEdited(true);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

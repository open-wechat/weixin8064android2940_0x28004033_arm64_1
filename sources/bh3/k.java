package bh3;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;

/* loaded from: classes6.dex */
public class k implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f16035d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ComposeUI f16036e;

    public k(ComposeUI composeUI, ImageView imageView) {
        this.f16036e = composeUI;
        this.f16035d = imageView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        ComposeUI composeUI = this.f16036e;
        boolean z16 = composeUI.H;
        ImageView imageView = this.f16035d;
        if (z16) {
            imageView.setVisibility(composeUI.f145631r.getText().length() > 0 ? 0 : 4);
        } else {
            imageView.setVisibility(4);
        }
    }
}

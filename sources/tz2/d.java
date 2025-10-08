package tz2;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.label.ui.ContactLabelEditUI;
import com.tencent.mm.plugin.label.ui.widget.InputClearablePreference;
import com.tencent.mm.sdk.platformtools.x8;
import oz2.l1;

/* loaded from: classes7.dex */
public class d implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ InputClearablePreference f368267d;

    public d(InputClearablePreference inputClearablePreference) {
        this.f368267d = inputClearablePreference;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        InputClearablePreference inputClearablePreference = this.f368267d;
        if (editable == null) {
            ImageView imageView = inputClearablePreference.S;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        String string = editable.toString();
        inputClearablePreference.T(string);
        boolean z16 = !x8.K0(string);
        ImageView imageView2 = inputClearablePreference.S;
        if (imageView2 != null) {
            if (z16) {
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(8);
            }
        }
        inputClearablePreference.K = string;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        if (charSequence != null) {
            charSequence.toString();
            h hVar = this.f368267d.V;
            if (hVar != null) {
                String string = charSequence.toString();
                ContactLabelEditUI contactLabelEditUI = ((l1) hVar).f323360a;
                contactLabelEditUI.f134745f = string;
                contactLabelEditUI.enableOptionMenu(!x8.K0(string));
                TextView textView = contactLabelEditUI.f134754r.T;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            }
        }
    }
}

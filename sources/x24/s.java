package x24;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.subapp.ui.pluginapp.ContactSearchUI;

/* loaded from: classes7.dex */
public class s implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ ContactSearchUI f419569d;

    public s(ContactSearchUI contactSearchUI) {
        this.f419569d = contactSearchUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.f419569d.enableOptionMenu(editable.length() > 0);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

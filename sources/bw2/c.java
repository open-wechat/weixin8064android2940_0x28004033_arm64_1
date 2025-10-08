package bw2;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes12.dex */
public class c implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ e f18585d;

    public c(e eVar, b bVar) {
        this.f18585d = eVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        this.f18585d.a();
    }
}

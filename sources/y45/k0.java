package y45;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.ui.widget.MMClearEditText;

/* loaded from: classes12.dex */
public final class k0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ MMClearEditText f429867d;

    public k0(MMClearEditText mMClearEditText) {
        this.f429867d = mMClearEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable arg0) {
        kotlin.jvm.internal.o.g(arg0, "arg0");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
        int i19 = MMClearEditText.K;
        this.f429867d.t();
    }
}

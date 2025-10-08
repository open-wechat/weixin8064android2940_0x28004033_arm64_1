package y45;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.accessibility.feature.IAccessibilityService;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes6.dex */
public class c1 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMEditText f429796d;

    public c1(MMEditText mMEditText) {
        this.f429796d = mMEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        int i19 = wt4.e.f417236h1;
        wt4.e eVar = (wt4.e) bv4.n0.c(wt4.e.class);
        if (eVar != null ? eVar.isEvilTraceNow() : false) {
            this.f429796d.post(new Runnable() { // from class: y45.c1$$a
                @Override // java.lang.Runnable
                public final void run() {
                    c1 c1Var = this.f429797d;
                    c1Var.getClass();
                    ((IAccessibilityService) bv4.n0.c(IAccessibilityService.class)).onEvilTextChange();
                    c1Var.f429796d.setText("");
                }
            });
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

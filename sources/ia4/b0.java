package ia4;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public final class b0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ l0 f268935d;

    public b0(l0 l0Var) {
        this.f268935d = l0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        l0 l0Var = this.f268935d;
        if (!l0Var.f268969h && l0Var.P) {
            l0Var.f268969h = true;
            l0Var.f268967f.f165422t = 1;
        }
        Button button = l0Var.f268981v;
        if (button != null) {
            button.setEnabled(true ^ x8.J0(editable));
        }
        ImageView imageView = l0Var.f268973o;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(x8.J0(editable) ? 4 : 0);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

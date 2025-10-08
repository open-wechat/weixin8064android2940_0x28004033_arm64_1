package ke1;

import android.text.Editable;

/* loaded from: classes12.dex */
public class a0 extends Editable.Factory {
    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        return new z(this, charSequence);
    }
}

package k22;

import android.text.Editable;
import android.widget.EditText;

/* loaded from: classes3.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f285836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Editable f285837e;

    public v(EditText editText, Editable editable) {
        this.f285836d = editText;
        this.f285837e = editable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditText editText = this.f285836d;
        editText.requestFocus();
        editText.setSelection(this.f285837e.length());
    }
}

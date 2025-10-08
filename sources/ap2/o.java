package ap2;

import android.view.View;
import android.widget.EditText;

/* loaded from: classes6.dex */
public final class o implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ View f8549d;

    /* renamed from: e */
    public final /* synthetic */ w f8550e;

    /* renamed from: f */
    public final /* synthetic */ EditText f8551f;

    /* renamed from: g */
    public final /* synthetic */ int f8552g;

    public o(View view, w wVar, EditText editText, int i16) {
        this.f8549d = view;
        this.f8550e = wVar;
        this.f8551f = editText;
        this.f8552g = i16;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        boolean zHasFocus = view.hasFocus();
        w wVar = this.f8550e;
        if (!zHasFocus) {
            wVar.getClass();
        } else {
            this.f8549d.post(new n(this.f8551f, wVar, this.f8552g));
        }
    }
}

package ap2;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes6.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f8543d;

    /* renamed from: e */
    public final /* synthetic */ w f8544e;

    /* renamed from: f */
    public final /* synthetic */ EditText f8545f;

    public m(int i16, w wVar, EditText editText) {
        this.f8543d = i16;
        this.f8544e = wVar;
        this.f8545f = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.l lVar;
        w wVar = this.f8544e;
        int size = wVar.f8566e.size() - 2;
        int i16 = this.f8543d;
        if (i16 == size && (lVar = wVar.f8575q) != null) {
            lVar.invoke(Integer.valueOf(i16 + 1));
        }
        EditText editText = this.f8545f;
        Object systemService = editText.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(editText, 2);
    }
}

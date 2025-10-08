package xf4;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* loaded from: classes3.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f423074d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f423075e;

    public j(Context context, EditText editText) {
        this.f423074d = context;
        this.f423075e = editText;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((InputMethodManager) this.f423074d.getSystemService("input_method")).showSoftInput(this.f423075e, 2);
    }
}

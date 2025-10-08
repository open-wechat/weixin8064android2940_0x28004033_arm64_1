package pa2;

import android.widget.EditText;

/* loaded from: classes3.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f326138d;

    public f(j jVar) {
        this.f326138d = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditText editText = this.f326138d.f326146e;
        if (editText != null) {
            editText.requestFocus();
        }
    }
}

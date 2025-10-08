package ap2;

import android.widget.EditText;

/* loaded from: classes6.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f8553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f8554e;

    public p(EditText editText, w wVar) {
        this.f8553d = editText;
        this.f8554e = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8553d.requestFocus();
        this.f8554e.f8572n = false;
    }
}

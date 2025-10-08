package ap2;

import android.widget.EditText;

/* loaded from: classes6.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f8546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f8547e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8548f;

    public n(EditText editText, w wVar, int i16) {
        this.f8546d = editText;
        this.f8547e = wVar;
        this.f8548f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f8548f;
        w wVar = this.f8547e;
        EditText editText = this.f8546d;
        editText.postDelayed(new m(i16, wVar, editText), 300L);
        wVar.getClass();
    }
}

package cl3;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class g implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f24819d;

    public g(di5.a aVar) {
        this.f24819d = aVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 6) {
            return false;
        }
        this.f24819d.invoke();
        return true;
    }
}

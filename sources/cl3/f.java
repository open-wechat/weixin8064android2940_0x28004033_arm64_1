package cl3;

import android.view.View;

/* loaded from: classes.dex */
public final class f implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f24808d;

    public f(di5.a aVar) {
        this.f24808d = aVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        if (z16) {
            return;
        }
        this.f24808d.invoke();
    }
}

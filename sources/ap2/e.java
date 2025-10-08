package ap2;

import android.view.View;

/* loaded from: classes6.dex */
public final class e implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ View f8508d;

    /* renamed from: e */
    public final /* synthetic */ w f8509e;

    public e(View view, w wVar) {
        this.f8508d = view;
        this.f8509e = wVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        w wVar = this.f8509e;
        if (!z16) {
            wVar.getClass();
            return;
        }
        this.f8508d.getLocationInWindow(new int[2]);
        wVar.getClass();
    }
}

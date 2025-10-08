package ne;

import android.view.View;

/* loaded from: classes6.dex */
public final class n1 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f310619d;

    public n1(di5.l lVar) {
        this.f310619d = lVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        this.f310619d.invoke("onSizeChanged");
    }
}

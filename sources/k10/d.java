package k10;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f285546d;

    public d(g gVar) {
        this.f285546d = gVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        g gVar = this.f285546d;
        gVar.K3().h().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int i16 = -((int) ((gVar.K3().h().getHeight() * 0.3f) / 2));
        gVar.K3().h().setPadding(0, i16, 0, i16);
    }
}

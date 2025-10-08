package wa2;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class t implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ w f390184d;

    public t(w wVar) {
        this.f390184d = wVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        w wVar = this.f390184d;
        ViewTreeObserver viewTreeObserver = wVar.f390187a.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        wVar.f390187a.getLeft();
        if (wVar.f390194h) {
            wVar.b().f390154a.setTranslationX(-wVar.f390187a.getWidth());
            wVar.c().f390164a.setTranslationX(-wVar.f390187a.getWidth());
            return true;
        }
        wVar.b().f390154a.setTranslationX(wVar.f390187a.getWidth());
        wVar.c().f390164a.setTranslationX(wVar.f390187a.getWidth());
        return true;
    }
}

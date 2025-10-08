package cb5;

import android.widget.OverScroller;

/* loaded from: classes14.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f21911d;

    public g(h hVar) {
        this.f21911d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f21911d;
        if (hVar.f21925i) {
            OverScroller overScroller = hVar.f21923g;
            if (!overScroller.computeScrollOffset()) {
                hVar.f21925i = false;
                hVar.f21922f.invoke();
            } else {
                hVar.f21921e.invoke(new wa5.c(wa5.d.a(overScroller.getCurrX(), overScroller.getCurrY())));
                hVar.f21917a.postOnAnimation(hVar.f21924h);
            }
        }
    }
}

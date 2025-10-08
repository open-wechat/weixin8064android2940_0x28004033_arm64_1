package w6;

import android.view.ViewTreeObserver;
import coil.size.PixelSize;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;

/* loaded from: classes7.dex */
public final class k implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public boolean f389106d;

    /* renamed from: e */
    public final /* synthetic */ l f389107e;

    /* renamed from: f */
    public final /* synthetic */ ViewTreeObserver f389108f;

    /* renamed from: g */
    public final /* synthetic */ q f389109g;

    public k(l lVar, ViewTreeObserver viewTreeObserver, q qVar) {
        this.f389107e = lVar;
        this.f389108f = viewTreeObserver;
        this.f389109g = qVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        l lVar = this.f389107e;
        PixelSize pixelSizeB = i.b(lVar);
        if (pixelSizeB != null) {
            ViewTreeObserver viewTreeObserver = this.f389108f;
            o.f(viewTreeObserver, "viewTreeObserver");
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            } else {
                ((f) lVar).f389097c.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            if (!this.f389106d) {
                this.f389106d = true;
                ((r) this.f389109g).resumeWith(Result.m311constructorimpl(pixelSizeB));
            }
        }
        return true;
    }
}

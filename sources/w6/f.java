package w6;

import android.view.View;
import android.view.ViewTreeObserver;
import coil.size.PixelSize;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;

/* loaded from: classes7.dex */
public final class f implements l {

    /* renamed from: c, reason: collision with root package name */
    public final View f389097c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f389098d;

    public f(View view, boolean z16) {
        o.g(view, "view");
        this.f389097c = view;
        this.f389098d = z16;
    }

    @Override // w6.h
    public Object a(Continuation continuation) {
        PixelSize pixelSizeB = i.b(this);
        if (pixelSizeB != null) {
            return pixelSizeB;
        }
        r rVar = new r(uh5.f.b(continuation), 1);
        rVar.j();
        ViewTreeObserver viewTreeObserver = this.f389097c.getViewTreeObserver();
        k kVar = new k(this, viewTreeObserver, rVar);
        viewTreeObserver.addOnPreDrawListener(kVar);
        rVar.l(new j(this, viewTreeObserver, kVar));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (o.b(this.f389097c, fVar.f389097c)) {
                if (this.f389098d == fVar.f389098d) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f389097c.hashCode() * 31) + Boolean.hashCode(this.f389098d);
    }

    public String toString() {
        return "RealViewSizeResolver(view=" + this.f389097c + ", subtractPadding=" + this.f389098d + ')';
    }
}

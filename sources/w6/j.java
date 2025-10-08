package w6;

import android.view.ViewTreeObserver;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class j extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f389103d;

    /* renamed from: e */
    public final /* synthetic */ ViewTreeObserver f389104e;

    /* renamed from: f */
    public final /* synthetic */ k f389105f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, ViewTreeObserver viewTreeObserver, k kVar) {
        super(1);
        this.f389103d = lVar;
        this.f389104e = viewTreeObserver;
        this.f389105f = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ViewTreeObserver viewTreeObserver = this.f389104e;
        o.f(viewTreeObserver, "viewTreeObserver");
        boolean zIsAlive = viewTreeObserver.isAlive();
        k kVar = this.f389105f;
        if (zIsAlive) {
            viewTreeObserver.removeOnPreDrawListener(kVar);
        } else {
            ((f) this.f389103d).f389097c.getViewTreeObserver().removeOnPreDrawListener(kVar);
        }
        return f0.f319900a;
    }
}

package wa2;

import android.view.View;
import android.view.animation.AccelerateInterpolator;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w f390182d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f390183e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar, di5.a aVar) {
        super(0);
        this.f390182d = wVar;
        this.f390183e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        w wVar = this.f390182d;
        boolean z16 = wVar.f390194h;
        View view = wVar.f390187a;
        wVar.c().f390164a.animate().translationX(z16 ? -view.getWidth() : view.getWidth()).setInterpolator(new AccelerateInterpolator()).setListener(new r(this.f390183e, wVar)).start();
        return oh5.f0.f319900a;
    }
}

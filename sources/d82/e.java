package d82;

import android.view.WindowManager;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f208987d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(0);
        this.f208987d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f208987d;
        ((WindowManager) ((oh5.n) gVar.f208991x).getValue()).removeView(gVar.f208990w);
        return f0.f319900a;
    }
}

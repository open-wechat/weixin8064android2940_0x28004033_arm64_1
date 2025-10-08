package ji;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes10.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x f280128d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(x xVar) {
        super(0);
        this.f280128d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        HandlerThread ht5 = (HandlerThread) ((oh5.n) this.f280128d.f280133e).getValue();
        kotlin.jvm.internal.o.f(ht5, "ht");
        return new Handler(ht5.getLooper());
    }
}

package ji;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes10.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f280121d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar) {
        super(0);
        this.f280121d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        HandlerThread ht5 = (HandlerThread) ((oh5.n) this.f280121d.f280126e).getValue();
        kotlin.jvm.internal.o.f(ht5, "ht");
        return new Handler(ht5.getLooper());
    }
}

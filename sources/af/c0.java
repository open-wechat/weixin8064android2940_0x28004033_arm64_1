package af;

import android.os.Handler;

/* loaded from: classes8.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e0 f2783d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(e0 e0Var) {
        super(0);
        this.f2783d = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(this.f2783d.f2789b.getLooper());
    }
}

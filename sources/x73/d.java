package x73;

import android.os.Handler;
import android.os.HandlerThread;
import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f421256d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar) {
        super(0);
        this.f421256d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(((HandlerThread) ((oh5.n) this.f421256d.f421261c).getValue()).getLooper());
    }
}

package qo1;

import android.os.Handler;
import android.os.HandlerThread;
import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f338354d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar) {
        super(0);
        this.f338354d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(((HandlerThread) ((oh5.n) this.f338354d.f338359c).getValue()).getLooper());
    }
}

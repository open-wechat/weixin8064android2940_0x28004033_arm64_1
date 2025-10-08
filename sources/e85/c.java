package e85;

import android.os.Handler;
import android.os.HandlerThread;
import kotlin.jvm.internal.q;
import oh5.n;

/* loaded from: classes13.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f219797d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        super(0);
        this.f219797d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(((HandlerThread) ((n) this.f219797d.f219804h).getValue()).getLooper());
    }
}

package e85;

import android.os.Handler;
import android.os.HandlerThread;
import kotlin.jvm.internal.q;
import oh5.n;

/* loaded from: classes10.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f219808d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(0);
        this.f219808d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(((HandlerThread) ((n) this.f219808d.f219812f).getValue()).getLooper());
    }
}

package h95;

import android.os.Handler;
import android.os.HandlerThread;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.n;

/* loaded from: classes10.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f260210d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(0);
        this.f260210d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object value = ((n) this.f260210d.f260214f).getValue();
        o.f(value, "getValue(...)");
        return new Handler(((HandlerThread) value).getLooper());
    }
}

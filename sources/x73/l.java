package x73;

import android.os.Handler;
import android.os.HandlerThread;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class l extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f421278d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar) {
        super(0);
        this.f421278d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object value = ((oh5.n) this.f421278d.f421281e).getValue();
        o.f(value, "getValue(...)");
        return new Handler(((HandlerThread) value).getLooper());
    }
}

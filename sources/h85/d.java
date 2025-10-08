package h85;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.k;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f259928d;

    public d(f fVar) {
        this.f259928d = fVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        if (o.b((a85.j) obj, a85.g.f1602a)) {
            n85.c.f309425a.w("MicroMsg.MediaCodecEncoderWrapper", "need recreate", new Object[0]);
            this.f259928d.f259933f = true;
        }
        return f0.f319900a;
    }
}

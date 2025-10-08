package k95;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f287879d;

    public d(f fVar) {
        this.f287879d = fVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        if (o.b((d95.j) obj, d95.g.f209323a)) {
            m2.s("MicroMsg.MediaCodecEncoderWrapper", "need recreate", null);
            this.f287879d.f287884f = true;
        }
        return f0.f319900a;
    }
}

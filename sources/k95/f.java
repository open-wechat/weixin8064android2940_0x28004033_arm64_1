package k95;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import d95.l;
import d95.q;
import java.io.Closeable;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.k2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class f implements h, Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final x0 f287882d;

    /* renamed from: e, reason: collision with root package name */
    public final q f287883e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f287884f;

    /* renamed from: g, reason: collision with root package name */
    public q2 f287885g;

    public f(x0 coroutineScope, q codec) {
        o.g(coroutineScope, "coroutineScope");
        o.g(codec, "codec");
        this.f287882d = coroutineScope;
        this.f287883e = codec;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j("MicroMsg.MediaCodecEncoderWrapper", "close", null);
        l lVar = (l) this.f287883e;
        m2.j(lVar.f209330c, "stopWorking", null);
        lVar.a();
        q2 q2Var = this.f287885g;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f287885g = null;
    }

    @Override // k95.h
    public boolean getNeedRecreate() {
        return this.f287884f;
    }

    @Override // k95.h
    /* renamed from: getRenderSize */
    public Size getSize() {
        return ((l) this.f287883e).f209337j;
    }

    @Override // k95.h
    public Object getRenderTarget() {
        l lVar = (l) this.f287883e;
        if (o.b(((k2) kotlinx.coroutines.flow.l.b(lVar.f209331d)).getValue(), d95.i.f209325a)) {
            return lVar.f209332e;
        }
        return null;
    }

    @Override // k95.h
    public void setNeedRecreate(boolean z16) {
        this.f287884f = z16;
    }
}

package h85;

import a85.m;
import a85.r;
import android.util.Size;
import java.io.Closeable;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.k2;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class f implements h, Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final x0 f259931d;

    /* renamed from: e, reason: collision with root package name */
    public final r f259932e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f259933f;

    /* renamed from: g, reason: collision with root package name */
    public q2 f259934g;

    public f(x0 coroutineScope, r codec) {
        o.g(coroutineScope, "coroutineScope");
        o.g(codec, "codec");
        this.f259931d = coroutineScope;
        this.f259932e = codec;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        n85.c.f309425a.i("MicroMsg.MediaCodecEncoderWrapper", "close", new Object[0]);
        ((m) this.f259932e).h();
        q2 q2Var = this.f259934g;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f259934g = null;
    }

    @Override // h85.h
    public boolean getNeedRecreate() {
        return this.f259933f;
    }

    @Override // h85.h
    /* renamed from: getRenderSize */
    public Size getSize() {
        return ((m) this.f259932e).f1619j;
    }

    @Override // h85.h
    public Object getRenderTarget() {
        m mVar = (m) this.f259932e;
        if (o.b(((k2) l.b(mVar.f1613d)).getValue(), a85.i.f1604a)) {
            return mVar.f1614e;
        }
        return null;
    }

    @Override // h85.h
    public void setNeedRecreate(boolean z16) {
        this.f259933f = z16;
    }
}

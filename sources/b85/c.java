package b85;

import a85.q;
import android.media.MediaCodec;
import di5.l;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import zk5.w;

/* loaded from: classes13.dex */
public final class c implements q {

    /* renamed from: a, reason: collision with root package name */
    public final int f13079a;

    /* renamed from: b, reason: collision with root package name */
    public final x0 f13080b;

    /* renamed from: c, reason: collision with root package name */
    public final w f13081c;

    /* renamed from: d, reason: collision with root package name */
    public int f13082d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f13083e;

    public c(int i16, x0 decodeScope, w dataChannel) {
        o.g(decodeScope, "decodeScope");
        o.g(dataChannel, "dataChannel");
        this.f13079a = i16;
        this.f13080b = decodeScope;
        this.f13081c = dataChannel;
    }

    @Override // a85.q
    public void a(ByteBuffer buffer, MediaCodec.BufferInfo info) {
        o.g(buffer, "buffer");
        o.g(info, "info");
    }

    @Override // a85.q
    public void b(ByteBuffer buffer, l callback) {
        o.g(buffer, "buffer");
        o.g(callback, "callback");
        kotlinx.coroutines.l.d(this.f13080b, null, null, new b(this, callback, buffer, null), 3, null);
    }
}

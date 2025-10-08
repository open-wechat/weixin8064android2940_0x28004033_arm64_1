package e95;

import android.media.MediaCodec;
import d95.p;
import di5.l;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import zk5.w;

/* loaded from: classes13.dex */
public final class c implements p {

    /* renamed from: a, reason: collision with root package name */
    public final int f219910a;

    /* renamed from: b, reason: collision with root package name */
    public final x0 f219911b;

    /* renamed from: c, reason: collision with root package name */
    public final w f219912c;

    /* renamed from: d, reason: collision with root package name */
    public int f219913d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f219914e;

    public c(int i16, x0 decodeScope, w dataChannel) {
        o.g(decodeScope, "decodeScope");
        o.g(dataChannel, "dataChannel");
        this.f219910a = i16;
        this.f219911b = decodeScope;
        this.f219912c = dataChannel;
    }

    @Override // d95.p
    public void a(ByteBuffer buffer, MediaCodec.BufferInfo info) {
        o.g(buffer, "buffer");
        o.g(info, "info");
    }

    @Override // d95.p
    public void b(ByteBuffer buffer, l callback) {
        o.g(buffer, "buffer");
        o.g(callback, "callback");
        kotlinx.coroutines.l.d(this.f219911b, null, null, new b(this, callback, buffer, null), 3, null);
    }
}

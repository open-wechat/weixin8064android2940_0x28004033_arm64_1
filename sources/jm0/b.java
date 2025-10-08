package jm0;

import android.media.MediaCodec;
import android.os.Looper;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f280955a;

    /* renamed from: b, reason: collision with root package name */
    public Surface f280956b;

    /* renamed from: c, reason: collision with root package name */
    public di5.p f280957c;

    /* renamed from: d, reason: collision with root package name */
    public di5.a f280958d;

    /* renamed from: e, reason: collision with root package name */
    public int f280959e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f280960f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f280961g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f280962h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f280963i;

    public b(hm0.d videoCodecConfig, di5.l lVar) {
        kotlin.jvm.internal.o.g(videoCodecConfig, "videoCodecConfig");
        this.f280955a = "MicroMsg.IMediaCodecTransEncoder";
        this.f280963i = new Object();
    }

    public abstract void a(long j16);

    public abstract void b();

    public final Surface c() {
        Surface surface = this.f280956b;
        if (surface != null) {
            return surface;
        }
        kotlin.jvm.internal.o.o("codecSurface");
        throw null;
    }

    public final void d(ByteBuffer buffer, MediaCodec.BufferInfo bufferInfo) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        m2.j(this.f280955a, "processEncodeBuffer, buffer " + buffer + ", pts: " + bufferInfo.presentationTimeUs + ", size: " + bufferInfo.size + ", isMain: " + kotlin.jvm.internal.o.b(Looper.getMainLooper(), Looper.myLooper()), null);
        di5.p pVar = this.f280957c;
        if (pVar != null) {
            pVar.invoke(buffer, bufferInfo);
        }
        this.f280959e++;
    }

    public abstract void e();
}

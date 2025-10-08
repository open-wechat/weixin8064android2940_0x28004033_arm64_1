package om0;

import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final km0.a f320808a;

    /* renamed from: b, reason: collision with root package name */
    public im0.g f320809b;

    /* renamed from: c, reason: collision with root package name */
    public di5.p f320810c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f320811d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f320812e;

    /* renamed from: f, reason: collision with root package name */
    public final q3 f320813f;

    /* renamed from: g, reason: collision with root package name */
    public final String f320814g;

    /* renamed from: h, reason: collision with root package name */
    public HandlerThread f320815h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.r f320816i;

    /* renamed from: j, reason: collision with root package name */
    public final di5.l f320817j;

    public v(km0.a mediaExtractor, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 2) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(mediaExtractor, "mediaExtractor");
        this.f320808a = mediaExtractor;
        this.f320812e = new Object();
        this.f320814g = "MicroMsg.MediaCodecCheckVideoCropRect";
        Looper looperMyLooper = Looper.myLooper();
        this.f320813f = new q3((looperMyLooper == null || z16) ? Looper.getMainLooper() : looperMyLooper);
        m2.j("MicroMsg.MediaCodecCheckVideoCropRect", "create MediaCodecCheckVideoCropRect", null);
        mediaExtractor.g();
        this.f320816i = new p(this);
        this.f320817j = new r(this);
    }
}

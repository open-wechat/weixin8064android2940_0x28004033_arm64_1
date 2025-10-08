package e95;

import android.media.MediaFormat;
import android.os.Handler;
import d95.n;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a implements n {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f219901a;

    /* renamed from: b, reason: collision with root package name */
    public final String f219902b;

    public a(boolean z16, Handler codecHandler) {
        o.g(codecHandler, "codecHandler");
        this.f219901a = codecHandler;
        this.f219902b = z16 ? "video/hevc" : "video/avc";
    }

    @Override // d95.n
    public d95.a a(boolean z16) {
        String str = this.f219902b;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, 640, 480);
        o.f(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
        return new d95.a(false, str, mediaFormatCreateVideoFormat);
    }

    @Override // d95.n
    public Handler b() {
        return this.f219901a;
    }

    @Override // d95.n
    public int c() {
        return 0;
    }
}

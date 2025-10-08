package b85;

import a85.o;
import android.media.MediaFormat;
import android.os.Handler;

/* loaded from: classes13.dex */
public final class a implements o {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f13070a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13071b;

    public a(boolean z16, Handler codecHandler) {
        kotlin.jvm.internal.o.g(codecHandler, "codecHandler");
        this.f13070a = codecHandler;
        this.f13071b = z16 ? "video/hevc" : "video/avc";
    }

    @Override // a85.o
    public a85.a a(boolean z16) {
        String str = this.f13071b;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, 640, 480);
        kotlin.jvm.internal.o.f(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
        return new a85.a(false, str, mediaFormatCreateVideoFormat);
    }

    @Override // a85.o
    public Handler b() {
        return this.f13070a;
    }

    @Override // a85.o
    public int c() {
        return 0;
    }
}

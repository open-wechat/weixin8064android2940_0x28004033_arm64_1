package k95;

import android.media.ImageReader;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class c implements h, Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final a f287875d;

    /* renamed from: e, reason: collision with root package name */
    public ImageReader f287876e;

    /* renamed from: f, reason: collision with root package name */
    public Size f287877f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f287878g;

    public c(a onVideoDataHandler) {
        o.g(onVideoDataHandler, "onVideoDataHandler");
        this.f287875d = onVideoDataHandler;
        this.f287877f = new Size(0, 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j("MicroMsg.MVR.ImageReaderWrapper", "close", null);
        ImageReader imageReader = this.f287876e;
        if (imageReader != null) {
            imageReader.close();
        }
        this.f287876e = null;
    }

    @Override // k95.h
    public boolean getNeedRecreate() {
        return this.f287878g;
    }

    @Override // k95.h
    /* renamed from: getRenderSize */
    public Size getSize() {
        return this.f287877f;
    }

    @Override // k95.h
    public Object getRenderTarget() {
        ImageReader imageReader = this.f287876e;
        if (imageReader != null) {
            return imageReader.getSurface();
        }
        return null;
    }

    @Override // k95.h
    public void setNeedRecreate(boolean z16) {
        this.f287878g = z16;
    }
}

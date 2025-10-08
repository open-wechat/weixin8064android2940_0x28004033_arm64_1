package h85;

import android.media.ImageReader;
import android.util.Size;
import java.io.Closeable;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class c implements h, Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final a f259924d;

    /* renamed from: e, reason: collision with root package name */
    public ImageReader f259925e;

    /* renamed from: f, reason: collision with root package name */
    public Size f259926f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f259927g;

    public c(a onVideoDataHandler) {
        o.g(onVideoDataHandler, "onVideoDataHandler");
        this.f259924d = onVideoDataHandler;
        this.f259926f = new Size(0, 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        n85.c.f309425a.i("MicroMsg.MVR.ImageReaderWrapper", "close", new Object[0]);
        ImageReader imageReader = this.f259925e;
        if (imageReader != null) {
            imageReader.close();
        }
        this.f259925e = null;
    }

    @Override // h85.h
    public boolean getNeedRecreate() {
        return this.f259927g;
    }

    @Override // h85.h
    /* renamed from: getRenderSize */
    public Size getSize() {
        return this.f259926f;
    }

    @Override // h85.h
    public Object getRenderTarget() {
        ImageReader imageReader = this.f259925e;
        if (imageReader != null) {
            return imageReader.getSurface();
        }
        return null;
    }

    @Override // h85.h
    public void setNeedRecreate(boolean z16) {
        this.f259927g = z16;
    }
}

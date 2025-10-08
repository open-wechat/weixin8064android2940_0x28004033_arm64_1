package fr0;

import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.maas.camerafun.MJVideoFrame;
import com.tencent.maas.camstudio.frame.VideoFrame;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import jr0.a8;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;
import zj0.p0;

/* loaded from: classes13.dex */
public final class b implements d, ImageReader.OnImageAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public p0 f232892d;

    /* renamed from: e, reason: collision with root package name */
    public MJVideoFrame f232893e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f232894f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public volatile ImageReader f232895g;

    /* renamed from: h, reason: collision with root package name */
    public final HandlerThread f232896h;

    /* renamed from: i, reason: collision with root package name */
    public final Handler f232897i;

    /* renamed from: m, reason: collision with root package name */
    public final a8 f232898m;

    public b() {
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("ShootComposing-Use", -2);
        this.f232896h = handlerThreadA;
        this.f232898m = new a8();
        handlerThreadA.start();
        this.f232897i = new Handler(handlerThreadA.getLooper());
    }

    @Override // fr0.d
    public void a(VideoFrame frame) {
        kotlin.jvm.internal.o.g(frame, "frame");
    }

    @Override // fr0.d
    public Object b(Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        this.f232897i.post(new a(this, nVar));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    @Override // fr0.d
    public void c(p0 camManager, am0.j frameSize) {
        kotlin.jvm.internal.o.g(camManager, "camManager");
        kotlin.jvm.internal.o.g(frameSize, "frameSize");
        synchronized (this.f232894f) {
            this.f232892d = camManager;
            if (this.f232896h.getLooper() != null) {
                ImageReader imageReaderNewInstance = ImageReader.newInstance(frameSize.f4312a, frameSize.f4313b, 1, 1);
                kotlin.jvm.internal.o.f(imageReaderNewInstance, "newInstance(...)");
                imageReaderNewInstance.setOnImageAvailableListener(this, this.f232897i);
                this.f232895g = imageReaderNewInstance;
            }
        }
    }

    @Override // fr0.d
    public void d() {
        Object objM311constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf(this.f232896h.quitSafely()));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("ByteBufferVideoFrameSender", "Failed to teardown: " + thM314exceptionOrNullimpl, null);
        }
    }

    @Override // fr0.d
    public Surface getSurface() {
        ImageReader imageReader = this.f232895g;
        if (imageReader != null) {
            return imageReader.getSurface();
        }
        return null;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) {
        synchronized (this.f232894f) {
            if (this.f232895g == null) {
                m2.j("ByteBufferVideoFrameSender", "onImageAvailable: imageReader is null", null);
                return;
            }
            System.currentTimeMillis();
            Image imageAcquireNextImage = imageReader != null ? imageReader.acquireNextImage() : null;
            if (imageAcquireNextImage == null) {
                return;
            }
            try {
                try {
                } finally {
                }
            } catch (Exception e16) {
                m2.n("ByteBufferVideoFrameSender", e16, "onImageAvailable error", new Object[0]);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    imageAcquireNextImage.close();
                    Result.m311constructorimpl(f0.f319900a);
                } catch (Throwable th6) {
                    th = th6;
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m311constructorimpl(ResultKt.createFailure(th));
                    return;
                }
            }
            if (imageAcquireNextImage.getPlanes() == null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    imageAcquireNextImage.close();
                    Result.m311constructorimpl(f0.f319900a);
                } catch (Throwable th7) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m311constructorimpl(ResultKt.createFailure(th7));
                }
                return;
            }
            Image.Plane plane = imageAcquireNextImage.getPlanes()[0];
            ByteBuffer buffer = plane.getBuffer();
            buffer.position(0);
            this.f232898m.a(imageAcquireNextImage.getWidth() * imageAcquireNextImage.getHeight() * plane.getPixelStride());
            int rowStride = plane.getRowStride();
            int pixelStride = plane.getPixelStride();
            a8 a8Var = this.f232898m;
            ArrayList arrayList = a8Var.f282444a;
            int i16 = a8Var.f282445b;
            a8Var.f282445b = i16 + 1;
            Object obj = arrayList.get(i16 % arrayList.size());
            kotlin.jvm.internal.o.f(obj, "get(...)");
            ByteBuffer byteBuffer = (ByteBuffer) obj;
            byteBuffer.clear();
            SightVideoJNI.nativeBufferCopy(buffer, byteBuffer, imageAcquireNextImage.getWidth() * pixelStride, imageAcquireNextImage.getHeight(), rowStride - (imageAcquireNextImage.getWidth() * pixelStride));
            MJVideoFrame mJVideoFrame = new MJVideoFrame(imageAcquireNextImage.getWidth(), imageAcquireNextImage.getHeight(), imageAcquireNextImage.getWidth() * plane.getPixelStride(), imageAcquireNextImage.getPlanes()[0].getPixelStride(), byteBuffer, 0, imageAcquireNextImage.getTimestamp());
            this.f232893e = mJVideoFrame;
            p0 p0Var = this.f232892d;
            if (p0Var != null) {
                p0Var.d0(mJVideoFrame);
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    imageAcquireNextImage.close();
                    Result.m311constructorimpl(f0.f319900a);
                } catch (Throwable th8) {
                    th = th8;
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m311constructorimpl(ResultKt.createFailure(th));
                    return;
                }
            } else {
                Result.Companion companion52 = Result.INSTANCE;
                imageAcquireNextImage.close();
                Result.m311constructorimpl(f0.f319900a);
            }
            return;
        }
    }

    @Override // fr0.d
    public void onPause() {
    }

    @Override // fr0.d
    public void onResume() {
    }

    @Override // fr0.d
    public void release() {
        synchronized (this.f232894f) {
            this.f232892d = null;
            ImageReader imageReader = this.f232895g;
            if (imageReader != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    imageReader.close();
                    Result.m311constructorimpl(f0.f319900a);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
                this.f232895g = null;
            }
        }
    }
}

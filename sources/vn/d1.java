package vn;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes13.dex */
public class d1 {

    /* renamed from: d */
    public static final AtomicInteger f384762d = new AtomicInteger(0);

    /* renamed from: e */
    public static final AtomicInteger f384763e = new AtomicInteger(0);

    /* renamed from: a */
    public final Camera f384764a;

    /* renamed from: b */
    public int f384765b = 1;

    /* renamed from: c */
    public volatile boolean f384766c;

    public d1(Camera camera) {
        this.f384766c = false;
        this.f384764a = camera;
        if (camera == null) {
            m2.o("MicroMsg.MCamera", "init MCamera with null camera!!!", new Object[0]);
            return;
        }
        AtomicInteger atomicInteger = f384762d;
        atomicInteger.incrementAndGet();
        AtomicInteger atomicInteger2 = f384763e;
        m2.o("MicroMsg.MCamera", "init MCamera, initCount:%s, releaseCount:%s, isCameraRelease:%s", atomicInteger, atomicInteger2, Boolean.valueOf(this.f384766c));
        if (atomicInteger.get() - atomicInteger2.get() > 1) {
            m2.j("MicroMsg.MCamera", "MCamera leak, do report, current process:%s", com.tencent.mm.app.z.f51272c);
            un.c cVar = un.c.INSTANCE;
            cVar.b(650L, 61L, 1L);
            if (a3.q()) {
                cVar.b(650L, 62L, 1L);
            } else if (a3.v()) {
                cVar.b(650L, 63L, 1L);
            } else if (a3.m()) {
                cVar.b(650L, 64L, 1L);
            }
            atomicInteger.set(0);
            atomicInteger2.set(0);
        }
        this.f384766c = false;
    }

    public final void a(byte[] bArr) {
        Camera camera = this.f384764a;
        if (camera != null) {
            camera.addCallbackBuffer(bArr);
        }
    }

    public final void b(Camera.AutoFocusCallback autoFocusCallback) {
        Camera camera = this.f384764a;
        if (camera != null) {
            camera.autoFocus(new c1(this, autoFocusCallback));
        }
    }

    public Camera.Parameters c() {
        Camera camera = this.f384764a;
        if (camera != null) {
            return camera.getParameters();
        }
        return null;
    }

    public final void d() {
        if (this.f384764a != null) {
            try {
                this.f384766c = true;
                ie0.a.j(this.f384764a, "com/tencent/mm/compatible/deviceinfo/MCamera", "release", "()V", "android/hardware/Camera", "release", "()V");
            } catch (Exception e16) {
                m2.j("MicroMsg.MCamera", "release camera failed cause sometimes native crash while", e16.fillInStackTrace());
            } finally {
                AtomicInteger atomicInteger = f384763e;
                atomicInteger.incrementAndGet();
                m2.o("MicroMsg.MCamera", "release MCamera, initCount: %s, releaseCount: %s,isCameraRelease %s", f384762d, atomicInteger, Boolean.valueOf(this.f384766c));
            }
        }
    }

    public final void e(int i16) {
        Camera camera = this.f384764a;
        if (camera != null) {
            camera.setDisplayOrientation(i16);
        }
    }

    public void f(Camera.Parameters parameters) {
        Camera camera = this.f384764a;
        if (camera != null) {
            camera.setParameters(parameters);
        }
    }

    public final void g(Camera.PreviewCallback previewCallback) {
        Camera camera = this.f384764a;
        if (camera != null) {
            camera.setPreviewCallback(previewCallback);
        }
    }

    public final void h(Camera.PreviewCallback previewCallback) {
        Camera camera = this.f384764a;
        if (camera != null) {
            camera.setPreviewCallbackWithBuffer(previewCallback);
        }
    }

    public final void i(SurfaceTexture surfaceTexture) {
        Camera camera = this.f384764a;
        if (camera != null) {
            camera.setPreviewTexture(surfaceTexture);
        }
    }

    public void j(String str) {
        Camera camera = this.f384764a;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            parameters.set("wechat-scene", str);
            camera.setParameters(parameters);
        }
    }

    public final void k() {
        Camera camera = this.f384764a;
        if (camera != null) {
            ie0.a.j(camera, "com/tencent/mm/compatible/deviceinfo/MCamera", "startPreview", "()V", "android/hardware/Camera", "startPreview", "()V");
        }
    }

    public final void l() {
        Camera camera = this.f384764a;
        if (camera != null) {
            camera.stopPreview();
        }
    }
}

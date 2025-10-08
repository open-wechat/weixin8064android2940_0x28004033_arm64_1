package lm0;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import java.io.Closeable;
import ql3.f;
import um0.g;
import um0.i;

/* loaded from: classes13.dex */
public final class a implements Closeable {

    /* renamed from: d */
    public volatile boolean f298737d;

    /* renamed from: e */
    public final int f298738e;

    /* renamed from: f */
    public final long f298739f;

    /* renamed from: g */
    public final int f298740g;

    /* renamed from: h */
    public final long f298741h;

    public a(long j16) {
        this.f298738e = -1;
        this.f298739f = 2L;
        this.f298740g = -1;
        this.f298739f = j16;
        m2.j("MicroMsg.GLLeakIDKeyReport", "markGLFBOCreated", null);
        f.INSTANCE.t(1184L, 100L, 1L);
        int iMyTid = Process.myTid();
        this.f298740g = iMyTid;
        long nativeHandle = EGL14.eglGetCurrentContext().getNativeHandle();
        this.f298741h = nativeHandle;
        int iO = i.f374260a.o();
        this.f298738e = iO;
        StringBuilder sb6 = new StringBuilder("create frameBuffer:");
        sb6.append(iO);
        sb6.append(" tid:");
        sb6.append(iMyTid);
        sb6.append(", context: ");
        sb6.append(nativeHandle);
        sb6.append(", stackTrace: ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.GLFrameBufferObject", sb6.toString(), null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f298737d) {
            m2.j("MicroMsg.GLFrameBufferObject", hashCode() + " close already close", null);
            return;
        }
        int iMyTid = Process.myTid();
        if (this.f298740g != iMyTid) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(hashCode());
            sb6.append(" Leaked by different thread!!!  scene\uff1a");
            sb6.append(this.f298739f);
            sb6.append("  created in:");
            sb6.append(this.f298740g);
            sb6.append(" release in:");
            sb6.append(iMyTid);
            sb6.append(", stackTrace:\t");
            boolean z16 = x8.f182599a;
            sb6.append(new c4());
            m2.e("MicroMsg.GLFrameBufferObject", sb6.toString(), null);
            m2.j("MicroMsg.GLLeakIDKeyReport", "markGLFBOLeakedInErrorTid", null);
            f.INSTANCE.t(1184L, 201L, 1L);
            return;
        }
        this.f298737d = true;
        g gVar = i.f374260a;
        int i16 = this.f298738e;
        gVar.getClass();
        GLES20.glDeleteFramebuffers(1, new int[]{i16}, 0);
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        if (eGLContextEglGetCurrentContext.getNativeHandle() == 0) {
            m2.e("MicroMsg.GLFrameBufferObject", "context is destroyed, framebuffer leaked! framebufferId: " + this.f298738e, null);
            String str = z.f182616a;
        }
        if (eGLContextEglGetCurrentContext.getNativeHandle() != this.f298741h) {
            m2.e("MicroMsg.GLFrameBufferObject", "release framebuffer(" + this.f298738e + ") with current context(" + eGLContextEglGetCurrentContext.getNativeHandle() + ") which NOT equals to the origin context (" + this.f298741h + "). something wrong and causes leak!", null);
            String str2 = z.f182616a;
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(hashCode());
        sb7.append(" close framebufferId:");
        sb7.append(this.f298738e);
        sb7.append(" context: ");
        sb7.append(eGLContextEglGetCurrentContext.getNativeHandle());
        sb7.append(", stacks:");
        boolean z17 = x8.f182599a;
        sb7.append(new c4());
        m2.j("MicroMsg.GLFrameBufferObject", sb7.toString(), null);
    }

    public final void finalize() {
        if (this.f298737d) {
            m2.j("MicroMsg.GLFrameBufferObject", hashCode() + " release success!", null);
            return;
        }
        long j16 = this.f298739f;
        m2.j("MicroMsg.GLLeakIDKeyReport", "markGLFBOLeakedScene key:" + j16, null);
        f fVar = f.INSTANCE;
        fVar.t(1184L, ((long) 100) + j16, 1L);
        m2.j("MicroMsg.GLLeakIDKeyReport", "markGLFBOLeaked", null);
        fVar.t(1184L, 101L, 1L);
        m2.e("MicroMsg.GLFrameBufferObject", hashCode() + " Leaked !!!  scene\uff1a" + this.f298739f, null);
    }

    public String toString() {
        return "hashcode:" + hashCode() + " frameBufferId:" + this.f298738e + " memRelease:" + this.f298737d + " scene:" + this.f298739f + " create-tid:" + this.f298740g;
    }
}

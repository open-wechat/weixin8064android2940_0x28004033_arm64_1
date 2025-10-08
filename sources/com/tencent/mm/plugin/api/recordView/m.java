package com.tencent.mm.plugin.api.recordView;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Objects;
import org.webrtc.EglBase;

/* loaded from: classes13.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final HandlerThread f70423a;

    /* renamed from: b, reason: collision with root package name */
    public q3 f70424b;

    /* renamed from: c, reason: collision with root package name */
    public o f70425c;

    /* renamed from: d, reason: collision with root package name */
    public n f70426d;

    /* renamed from: e, reason: collision with root package name */
    public int f70427e;

    /* renamed from: f, reason: collision with root package name */
    public int f70428f;

    /* renamed from: g, reason: collision with root package name */
    public int f70429g;

    /* renamed from: h, reason: collision with root package name */
    public int f70430h;

    /* renamed from: i, reason: collision with root package name */
    public int f70431i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f70432j;

    /* renamed from: k, reason: collision with root package name */
    public final int[] f70433k;

    /* renamed from: l, reason: collision with root package name */
    public EGLDisplay f70434l;

    /* renamed from: m, reason: collision with root package name */
    public EGLSurface f70435m;

    /* renamed from: n, reason: collision with root package name */
    public EGLContext f70436n;

    public m() {
        int i16 = wd5.i.f391268b;
        this.f70423a = wd5.f.a("YUVDateRenderToRBGBufferThread", 5);
        this.f70426d = null;
        this.f70432j = false;
        this.f70433k = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344};
        this.f70434l = null;
        this.f70435m = null;
        this.f70436n = null;
    }

    public final boolean a(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return false;
        }
        m2.o("MicroMsg.YUVDateRenderToRBGBufferThread", str + ": EGL error: 0x" + Integer.toHexString(iEglGetError), new Object[0]);
        return true;
    }

    public void b(EGLContext eGLContext) {
        Objects.toString(eGLContext);
        if (this.f70432j || eGLContext == null) {
            return;
        }
        this.f70432j = true;
        HandlerThread handlerThread = this.f70423a;
        handlerThread.start();
        this.f70424b = new q3(handlerThread.getLooper());
        j jVar = new j(this, eGLContext);
        if (handlerThread.isAlive()) {
            this.f70424b.post(jVar);
        }
    }
}

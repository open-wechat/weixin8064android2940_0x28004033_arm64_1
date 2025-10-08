package com.tencent.mm.plugin.api.recordView;

import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public class g {

    /* renamed from: h, reason: collision with root package name */
    public static final float[] f70403h = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: i, reason: collision with root package name */
    public static final float[] f70404i = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: j, reason: collision with root package name */
    public static final Object f70405j = new Object();

    /* renamed from: a, reason: collision with root package name */
    public int f70406a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f70407b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f70408c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f70409d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f70410e = -1;

    /* renamed from: f, reason: collision with root package name */
    public FloatBuffer f70411f;

    /* renamed from: g, reason: collision with root package name */
    public FloatBuffer f70412g;

    public void a(int i16, int i17) {
        m2.j("MicroMsg.MMSightRecordTextureViewRenderer", "onSurfaceChanged, surfaceWidth: %s, height: %s this %s", Integer.valueOf(i16), Integer.valueOf(i17), this);
        if (i16 == this.f70406a && i17 == this.f70407b) {
            return;
        }
        m2.j("MicroMsg.MMSightRecordTextureViewRenderer", "onSurfaceChanged change viewpoint", null);
        GLES20.glViewport(0, 0, i16, i17);
        this.f70406a = i16;
        this.f70407b = i17;
    }
}

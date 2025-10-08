package com.tencent.liteav.videobase.b;

import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.liteav.videobase.frame.d;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public final class b extends com.tencent.liteav.videobase.a.a {

    /* renamed from: i, reason: collision with root package name */
    private int f28168i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f28169j = -1;

    /* renamed from: k, reason: collision with root package name */
    private int f28170k = -1;

    @Override // com.tencent.liteav.videobase.a.a
    public final void a(int i16, d dVar, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        super.a(this.f28170k, dVar, floatBuffer, floatBuffer2);
    }

    @Override // com.tencent.liteav.videobase.a.a
    public final void d() {
        super.d();
        OpenGlUtils.deleteTexture(this.f28170k);
        this.f28170k = -1;
    }

    public final void a(Buffer buffer, int i16, int i17) {
        if (this.f28168i != i16 || this.f28169j != i17) {
            this.f28168i = i16;
            this.f28169j = i17;
            OpenGlUtils.deleteTexture(this.f28170k);
            this.f28170k = -1;
        }
        this.f28170k = OpenGlUtils.loadTexture(NativeBitmapStruct.GLFormat.GL_RGBA, buffer, i16, i17, this.f28170k);
    }
}

package com.tencent.liteav.videobase.frame;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.utils.OpenGlUtils;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private int f28293a = -1;

    public final void a() {
        if (this.f28293a == -1) {
            this.f28293a = OpenGlUtils.generateFrameBufferId();
        }
    }

    public final void b() {
        OpenGlUtils.bindFramebuffer(36160, this.f28293a);
    }

    public final void c() {
        int i16 = this.f28293a;
        if (i16 == -1) {
            LiteavLog.d("GLFrameBuffer", "FrameBuffer is invalid");
        } else {
            OpenGlUtils.detachTextureFromFrameBuffer(i16);
        }
    }

    public final void d() {
        int i16 = this.f28293a;
        if (i16 != -1) {
            OpenGlUtils.deleteFrameBuffer(i16);
            this.f28293a = -1;
        }
    }

    public final void a(int i16) {
        int i17 = this.f28293a;
        if (i17 == -1) {
            LiteavLog.d("GLFrameBuffer", "FrameBuffer is invalid");
        } else {
            OpenGlUtils.attachTextureToFrameBuffer(i16, i17);
        }
    }
}

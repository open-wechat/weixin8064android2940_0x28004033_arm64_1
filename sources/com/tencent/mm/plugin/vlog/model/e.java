package com.tencent.mm.plugin.vlog.model;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.xeffect.effect.EffectManager;
import com.tencent.mm.xeffect.effect.VLogEffectJNI;

/* loaded from: classes13.dex */
public final class e implements q65.f {

    /* renamed from: a, reason: collision with root package name */
    public final di5.l f165508a;

    /* renamed from: b, reason: collision with root package name */
    public final EffectManager f165509b;

    /* renamed from: c, reason: collision with root package name */
    public final ra5.a f165510c;

    /* renamed from: d, reason: collision with root package name */
    public int f165511d;

    /* renamed from: e, reason: collision with root package name */
    public int f165512e;

    /* renamed from: f, reason: collision with root package name */
    public int f165513f;

    public e(di5.l blendBitmapProvider, EffectManager effectManager) {
        kotlin.jvm.internal.o.g(blendBitmapProvider, "blendBitmapProvider");
        this.f165508a = blendBitmapProvider;
        this.f165509b = effectManager;
        ra5.y yVarG = effectManager != null ? effectManager.g(ra5.k.BlendEffect) : null;
        this.f165510c = yVarG instanceof ra5.a ? (ra5.a) yVarG : null;
    }

    @Override // q65.f
    public void a(long j16) {
        qa5.f fVar;
        EffectManager effectManager;
        Bitmap bitmap = (Bitmap) this.f165508a.invoke(Long.valueOf(j16));
        boolean z16 = false;
        if (bitmap != null) {
            this.f165512e = bitmap.getWidth();
            this.f165513f = bitmap.getHeight();
            if (this.f165511d == 0) {
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                GLES20.glBindTexture(3553, iArr[0]);
                GLES20.glBindTexture(3553, 0);
                this.f165511d = iArr[0];
            }
            GLES20.glBindTexture(3553, this.f165511d);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 10497.0f);
            GLES20.glTexParameterf(3553, 10243, 10497.0f);
            GLES20.glBindTexture(3553, 0);
            fVar = new qa5.f(this.f165511d, this.f165512e, this.f165513f, false, 0);
        } else {
            fVar = null;
        }
        if (fVar != null) {
            ra5.a aVar = this.f165510c;
            if (aVar != null && aVar.f343884a == 0) {
                z16 = true;
            }
            if (z16 && (effectManager = this.f165509b) != null) {
                effectManager.c(aVar);
            }
            if (aVar != null) {
                int i16 = fVar.f334101a;
                int i17 = fVar.f334102b;
                int i18 = fVar.f334103c;
                ra5.x xVar = aVar.f343848d;
                xVar.getClass();
                VLogEffectJNI.INSTANCE.setEffectTexture$renderlib_release(xVar.f343883a.f343886c, i16, i17, i18);
            }
            if (aVar != null) {
                ra5.x xVar2 = aVar.f343848d;
                xVar2.getClass();
                VLogEffectJNI.INSTANCE.nSetEffectIsPreMultiplied(xVar2.f343883a.f343886c, true);
            }
        }
    }

    @Override // q65.f
    public void b() {
        int i16 = this.f165511d;
        if (i16 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i16}, 0);
            this.f165511d = 0;
        }
    }
}

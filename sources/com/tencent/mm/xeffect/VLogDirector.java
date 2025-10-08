package com.tencent.mm.xeffect;

import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.GLES31;
import com.tencent.mm.xeffect.effect.EffectManager;
import java.util.Iterator;
import java.util.List;
import qa5.f;
import qa5.k;

/* loaded from: classes13.dex */
public class VLogDirector {

    /* renamed from: a */
    public long f201419a;

    /* renamed from: b */
    public long f201420b;

    /* renamed from: c */
    public int f201421c;

    /* renamed from: d */
    public int f201422d;

    /* renamed from: e */
    public long f201423e = 0;

    static {
        k.a("xlabeffect");
        k.a("pag");
    }

    private static native int nAddInputTexture(long j16, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, int i38, int i39, long j17, long j18, long j19, boolean z16, boolean z17);

    private static native void nDestroy(long j16);

    private static native long nInit();

    private static native int nRender(long j16, int i16, int i17, int i18, long j17);

    private static native void nSetEffectManager(long j16, long j17);

    private static native int nSetOutputTexCropRet(long j16, int i16, int i17, int i18, int i19);

    private static native int nSetRenderArea(long j16, int i16, int i17, int i18, int i19);

    public final void a() {
        if (Thread.currentThread().getId() != this.f201420b) {
            XEffectLog.f201425a.e("VLogDirector", "Thread error", new Object[0]);
        }
    }

    public void b() {
        a();
        long j16 = this.f201419a;
        if (j16 != 0) {
            nDestroy(j16);
            this.f201419a = 0L;
            this.f201423e = 0L;
        }
    }

    public void c() {
        this.f201420b = Thread.currentThread().getId();
        boolean z16 = k.f334117a;
        if (k.f334117a) {
            this.f201419a = nInit();
        } else {
            this.f201419a = 0L;
        }
    }

    public void d(List list, int i16, long j16) {
        a();
        if (this.f201419a != 0) {
            Iterator it = list.iterator();
            while (true) {
                boolean z16 = true;
                if (!it.hasNext()) {
                    break;
                }
                f fVar = (f) it.next();
                if (fVar == null) {
                    XEffectLog.f201425a.e("VLogDirector", "input is null", new Object[0]);
                    z16 = false;
                }
                if (z16) {
                    LayoutInfo layoutInfo = fVar.f334109i;
                    layoutInfo.nUpdate(layoutInfo.f201414a, layoutInfo.f201415b, layoutInfo.f201416c, layoutInfo.f201417d, 0.0f, layoutInfo.f201418e);
                    LayoutInfo layoutInfo2 = fVar.f334110j;
                    layoutInfo2.nUpdate(layoutInfo2.f201414a, layoutInfo2.f201415b, layoutInfo2.f201416c, layoutInfo2.f201417d, 0.0f, layoutInfo2.f201418e);
                    InputAnimation inputAnimation = fVar.f334111k;
                    inputAnimation.nUpdate(inputAnimation.f201411a, inputAnimation.f201412b, inputAnimation.f201413c, 0);
                    long j17 = this.f201419a;
                    int i17 = fVar.f334101a;
                    int i18 = fVar.f334102b;
                    int i19 = fVar.f334103c;
                    int i26 = fVar.f334104d;
                    Rect rect = fVar.f334108h;
                    int i27 = rect.left;
                    int i28 = rect.top;
                    int i29 = rect.right;
                    int i36 = rect.bottom;
                    Rect rect2 = fVar.f334107g;
                    nAddInputTexture(j17, i17, i18, i19, i26, i27, i28, i29, i36, rect2.left, rect2.top, rect2.right, rect2.bottom, fVar.f334109i.f201414a, fVar.f334110j.f201414a, fVar.f334111k.f201411a, fVar.f334105e, fVar.f334106f);
                }
            }
            if (this.f201421c <= 0 || this.f201422d <= 0) {
                int[] iArr = new int[2];
                GLES20.glBindTexture(3553, i16);
                GLES31.glGetTexLevelParameteriv(3553, 0, 4096, iArr, 0);
                GLES31.glGetTexLevelParameteriv(3553, 0, 4097, iArr, 1);
                this.f201421c = iArr[0];
                this.f201422d = iArr[1];
            }
            XEffectLog.f201425a.d("VLogDirector", "render output size, width:%d, height:%d", Integer.valueOf(this.f201421c), Integer.valueOf(this.f201422d));
            nRender(this.f201419a, i16, this.f201421c, this.f201422d, j16);
        }
    }

    public void e(EffectManager effectManager) {
        if (effectManager != null) {
            long j16 = effectManager.f201427a;
            if (j16 == 0 || j16 == this.f201423e) {
                return;
            }
            nSetEffectManager(this.f201419a, j16);
            this.f201423e = j16;
        }
    }

    public void f(int i16, int i17, int i18, int i19) {
        a();
        long j16 = this.f201419a;
        if (j16 != 0) {
            nSetOutputTexCropRet(j16, i16, i17, i18, i19);
        }
    }

    public void g(int i16, int i17, int i18, int i19) {
        a();
        long j16 = this.f201419a;
        if (j16 != 0) {
            nSetRenderArea(j16, i16, i17, i18, i19);
        }
    }
}

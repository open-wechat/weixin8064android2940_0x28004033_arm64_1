package ri0;

import android.opengl.GLES20;
import android.opengl.GLES31;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.xeffect.IWeJsonMessageCallback;
import com.tencent.mm.xeffect.WeEffectRender;
import java.util.LinkedHashMap;
import wm4.e2;
import wm4.k4;
import wm4.o4;

/* loaded from: classes13.dex */
public final class a2 implements sm0.a {

    /* renamed from: a, reason: collision with root package name */
    public lc0.y f346111a;

    /* renamed from: b, reason: collision with root package name */
    public lm0.c f346112b;

    /* renamed from: c, reason: collision with root package name */
    public e2 f346113c;

    /* renamed from: d, reason: collision with root package name */
    public IWeJsonMessageCallback f346114d;

    /* renamed from: e, reason: collision with root package name */
    public xd5.a f346115e;

    public a2() {
        m2.j("FinderLivePkGiftOnlyProcess", "#init " + hashCode(), null);
    }

    public static final void c(a2 a2Var) {
        lc0.y yVar = a2Var.f346111a;
        if (yVar != null) {
            ((k4) yVar).F(null);
        }
        lc0.y yVar2 = a2Var.f346111a;
        if (yVar2 != null) {
            ((k4) yVar2).o();
        }
        lm0.c cVar = a2Var.f346112b;
        if (cVar != null) {
            cVar.close();
        }
        a2Var.f346111a = null;
        a2Var.f346112b = null;
        a2Var.f346114d = null;
    }

    public final void a(e2 e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        m2.j("FinderLivePkGiftOnlyProcess", "#attachEffect " + hashCode() + " subEffect=" + e16.hashCode(), null);
        this.f346113c = e16;
        lc0.y yVar = this.f346111a;
        if (yVar != null) {
            e16.a(yVar);
        }
    }

    public void b() {
        Looper looper;
        Thread threadCurrentThread = Thread.currentThread();
        xd5.a aVar = this.f346115e;
        boolean zB = kotlin.jvm.internal.o.b(threadCurrentThread, (aVar == null || (looper = aVar.getLooper()) == null) ? null : looper.getThread());
        m2.j("FinderLivePkGiftOnlyProcess", "#release " + hashCode() + " isThreadSame=" + zB, null);
        if (zB) {
            c(this);
            return;
        }
        xd5.a aVar2 = this.f346115e;
        if (aVar2 != null) {
            aVar2.post(new y1(this));
        }
    }

    public lm0.c d(int i16, int i17, int i18, int i19, int i26, boolean z16, boolean z17) {
        boolean z18;
        int i27;
        f();
        if (this.f346112b == null) {
            this.f346112b = lm0.b.b(true, 18L);
        }
        lc0.y yVar = this.f346111a;
        lm0.c cVar = this.f346112b;
        if (yVar == null || cVar == null) {
            return null;
        }
        k4 k4Var = (k4) yVar;
        k4Var.K(i19, i26);
        if (z17) {
            k4Var.f393824i |= 1;
        } else {
            k4Var.f393824i &= -2;
        }
        lc0.y.a(yVar, i16, z16, 0, false, 12, null);
        cVar.a(i19, i26, 32856, null, 9729, 10497);
        int[] iArr = new int[2];
        GLES20.glBindTexture(3553, i16);
        GLES31.glGetTexLevelParameteriv(3553, 0, 4096, iArr, 0);
        GLES31.glGetTexLevelParameteriv(3553, 0, 4097, iArr, 1);
        if (iArr[0] != i17 || iArr[1] != i18) {
            m2.e("FinderLivePkGiftOnlyProcess", "input texture size not match, inputWidth=" + i17 + ", inputHeight=" + i18 + ", inputTextureSize[0]=" + iArr[0] + ", inputTextureSize[1]=" + iArr[1], null);
        }
        boolean z19 = k4Var.f393820e;
        if (z19) {
            int i28 = cVar.f298746e;
            int i29 = cVar.f298751m;
            int i36 = cVar.f298752n;
            if (i16 != 0 && i17 != 0 && i18 != 0 && i28 != 0 && i29 != 0 && i36 != 0) {
                if (k4Var.f393821f == 0) {
                    k4Var.l(i16, i28, false, 0, z17);
                } else {
                    int iK = k4Var.k(0);
                    k4Var.j();
                    o4 o4Var = k4Var.G;
                    o4Var.getClass();
                    boolean z26 = x8.f182599a;
                    o4Var.f393885i = SystemClock.elapsedRealtime();
                    if (z19) {
                        i27 = 0;
                        z18 = false;
                    } else {
                        z18 = z17;
                        i27 = iK;
                    }
                    WeEffectRender.nRenderToTexture2(k4Var.f393821f, i28, i29, i36, 32856, i16, i17, i18, 32856, false, z16, i27, z18);
                    o4Var.a();
                }
            }
        } else {
            if (z16) {
                m2.s("FinderLivePkGiftOnlyProcess", "upsideDown on non-rci mode is not supported", null);
            }
            lc0.y.c(yVar, i16, cVar.f298746e, 0L, 0, false, false, z17, 8, null);
        }
        return cVar;
    }

    public void e(xd5.a aVar) {
        StringBuilder sb6 = new StringBuilder("#setGlHandler ");
        sb6.append(hashCode());
        sb6.append(" handler=");
        sb6.append(aVar != null ? aVar.hashCode() : 0);
        m2.j("FinderLivePkGiftOnlyProcess", sb6.toString(), null);
        this.f346115e = aVar;
        if (aVar == null || this.f346111a != null || this.f346113c == null || aVar == null) {
            return;
        }
        aVar.post(new z1(this));
    }

    public final void f() {
        if (this.f346111a == null) {
            lc0.a0 a0Var = (lc0.a0) bv4.n0.c(lc0.a0.class);
            lc0.u uVar = lc0.u.f297413h;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("FaceAlignmentCombined", "1");
            linkedHashMap.put("Face3DLandmark", "0");
            lc0.y yVarAa = ((kc0.k) a0Var).aa(1, uVar, linkedHashMap, ci0.a.f23895a.a());
            this.f346111a = yVarAa;
            e2 e2Var = this.f346113c;
            if (e2Var != null) {
                e2Var.a(yVarAa);
            }
            lc0.y yVar = this.f346111a;
            if (yVar != null) {
                ((k4) yVar).F(this.f346114d);
            }
        }
    }
}

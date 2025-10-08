package ei0;

import android.graphics.Bitmap;
import android.opengl.EGLContext;
import com.tencent.mm.sdk.platformtools.m2;
import v52.g5;

/* loaded from: classes3.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fi0.h f221444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f221445e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f221446f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f221447g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(fi0.h hVar, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.g0 g0Var, v0 v0Var) {
        super(1);
        this.f221444d = hVar;
        this.f221445e = h0Var;
        this.f221446f = g0Var;
        this.f221447g = v0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        lm0.c cVar = (lm0.c) obj;
        if (fi0.s.f229505b != null) {
            fi0.h hVar = this.f221444d;
            boolean zBooleanValue = ((Boolean) hVar.f229454m.invoke()).booleanValue();
            kotlin.jvm.internal.h0 h0Var = this.f221445e;
            v0 v0Var = this.f221447g;
            if (zBooleanValue) {
                Bitmap bitmap = hVar.f229446e;
                long j16 = hVar.f229447f;
                if (bitmap != null) {
                    Object obj2 = h0Var.f292782d;
                    Boolean bool = Boolean.TRUE;
                    boolean zB = kotlin.jvm.internal.o.b(obj2, bool);
                    kotlin.jvm.internal.g0 g0Var = this.f221446f;
                    if (!zB || g0Var.f292780d != j16) {
                        v0Var.I0(bitmap, 1);
                        v0Var.a0(true);
                        h0Var.f292782d = bool;
                        g0Var.f292780d = j16;
                        m2.j("MicroMsg.LiveCore", "#startScreenCastPreview set isLastFramePause true", null);
                    }
                }
            } else {
                Object obj3 = h0Var.f292782d;
                Boolean bool2 = Boolean.FALSE;
                if (!kotlin.jvm.internal.o.b(obj3, bool2)) {
                    v0Var.a0(false);
                    h0Var.f292782d = bool2;
                    m2.j("MicroMsg.LiveCore", "#startScreenCastPreview set isLastFramePause false", null);
                }
                if (cVar != null) {
                    EGLContext eGLContext = v0Var.f221501s.getEGLContext();
                    if (eGLContext != null) {
                        int i16 = cVar.f298746e;
                        int i17 = cVar.f298751m;
                        int i18 = cVar.f298752n;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j17 = v0Var.f221513x1;
                        if (jCurrentTimeMillis >= j17) {
                            if (jCurrentTimeMillis - j17 < 33) {
                                v0Var.f221513x1 = j17 + 33;
                            } else {
                                v0Var.f221513x1 = jCurrentTimeMillis + 16;
                            }
                            v0Var.p0(eGLContext, i16, i17, i18, 0L, false);
                        }
                    } else {
                        if (v0Var.f221511x) {
                            sh0.g gVar = qh0.g.f336980b;
                            if (gVar != null) {
                                ((g5) gVar).aa("startScreenCastPreview_1", false);
                            }
                            v0Var.f221511x = false;
                        }
                        m2.e("MicroMsg.LiveCore", "#startScreenCastPreview glContext is null!", null);
                    }
                } else {
                    m2.e("MicroMsg.LiveCore", "#startScreenCastPreview glTextureObject is null!", null);
                }
            }
        } else {
            m2.e("MicroMsg.LiveCore", "#startScreenCastPreview runningRecorder->isScreenCastRunning == false", null);
        }
        return oh5.f0.f319900a;
    }
}

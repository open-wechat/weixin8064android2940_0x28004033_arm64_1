package u64;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xeffect.effect.EffectManager;
import com.tencent.mm.xeffect.effect.VLogEffectJNI;

/* loaded from: classes13.dex */
public interface b {
    static void a(b bVar, float f16, int i16, Object obj) {
        ra5.j jVar;
        ra5.j jVar2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setGradientBlurEffect");
        }
        if ((i16 & 1) != 0) {
            f16 = -1.0f;
        }
        h0 h0Var = (h0) bVar;
        if (h0Var.f370318m == null) {
            h0Var.f370318m = new EffectManager();
        }
        EffectManager effectManager = h0Var.f370318m;
        if (effectManager != null) {
            effectManager.f();
        }
        EffectManager effectManager2 = h0Var.f370318m;
        ra5.y yVarG = effectManager2 != null ? effectManager2.g(ra5.k.GradientBlurEffect) : null;
        kotlin.jvm.internal.o.e(yVarG, "null cannot be cast to non-null type com.tencent.mm.xeffect.effect.GradientBlurEffect");
        ra5.m mVar = (ra5.m) yVarG;
        h0Var.f370328w = mVar;
        mVar.d(20.0f);
        ra5.m mVar2 = h0Var.f370328w;
        if (mVar2 != null) {
            mVar2.b(0L, h0Var.A);
        }
        ra5.m mVar3 = h0Var.f370328w;
        if (mVar3 != null) {
            long j16 = mVar3.f343886c;
            if (j16 != 0) {
                VLogEffectJNI.INSTANCE.nSetGradientBlurEffectCenterCropBlur(j16, false);
            }
        }
        EffectManager effectManager3 = h0Var.f370318m;
        if (effectManager3 != null) {
            effectManager3.c(h0Var.f370328w);
        }
        h0Var.C = f16;
        h0Var.B = true;
        StringBuilder sb6 = new StringBuilder("setGradientBlurEffect, timeRange:[");
        ra5.m mVar4 = h0Var.f370328w;
        sb6.append((mVar4 == null || (jVar2 = mVar4.f343885b) == null) ? null : Long.valueOf(jVar2.f343856a));
        sb6.append(", ");
        ra5.m mVar5 = h0Var.f370328w;
        sb6.append((mVar5 == null || (jVar = mVar5.f343885b) == null) ? null : Long.valueOf(jVar.f343857b));
        sb6.append(", contentOffsetPercent:");
        sb6.append(f16);
        sb6.append(']');
        m2.j(h0Var.f370306a, sb6.toString(), null);
    }
}

package r93;

import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;

/* loaded from: classes9.dex */
public final class f0 {
    public f0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(int i16, int i17) {
        float f16;
        MultiTaskUIC.T = j93.e.P;
        MultiTaskUIC.F = i16;
        MultiTaskUIC.G = i17;
        MultiTaskUIC.D = Math.min(MultiTaskUIC.F, MultiTaskUIC.G);
        MultiTaskUIC.E = Math.max(MultiTaskUIC.F, MultiTaskUIC.G);
        MultiTaskUIC.W = lk.a(a3.f181960a, 59) / MultiTaskUIC.D;
        MultiTaskUIC.H = lk.a(a3.f181960a, 12);
        MultiTaskUIC.I = lk.a(a3.f181960a, 14);
        MultiTaskUIC.f141772J = lk.a(a3.f181960a, 20);
        MultiTaskUIC.V = lk.a(a3.f181960a, 44);
        MultiTaskUIC.U = lk.a(a3.f181960a, 32) - MultiTaskUIC.H;
        int iB = fi5.d.b(((MultiTaskUIC.D - MultiTaskUIC.T) - (MultiTaskUIC.I * 2)) / 2.0f);
        MultiTaskUIC.K = iB;
        int i18 = iB - MultiTaskUIC.H;
        MultiTaskUIC.P = i18;
        float f17 = MultiTaskUIC.Z;
        MultiTaskUIC.Q = fi5.d.b(i18 * f17);
        float fA = r8 + MultiTaskUIC.H + MultiTaskUIC.U + (MultiTaskUIC.V * MultiTaskUIC.X) + lk.a(a3.f181960a, 16);
        int i19 = MultiTaskUIC.K;
        if (i19 != 0) {
            f16 = fA / i19;
        } else {
            m2.e("MicroMsg.MultiTask.MultiTaskUIC", "initMultiTaskViewParams itemWidth is 0", null);
            f16 = MultiTaskUIC.Y;
        }
        MultiTaskUIC.Y = f16;
        MultiTaskUIC.L = fi5.d.b(fA);
        int iB2 = fi5.d.b(MultiTaskUIC.K * 1.5f);
        MultiTaskUIC.M = iB2;
        MultiTaskUIC.N = fi5.d.b(iB2 * MultiTaskUIC.Y);
        int i26 = MultiTaskUIC.M - MultiTaskUIC.H;
        MultiTaskUIC.R = i26;
        MultiTaskUIC.S = fi5.d.b(i26 * f17);
        fi5.d.a(((MultiTaskUIC.E - MultiTaskUIC.N) - (MultiTaskUIC.H * 6)) / 2.0d);
        fi5.d.a((((MultiTaskUIC.D - MultiTaskUIC.T) - MultiTaskUIC.M) / 2.0d) - MultiTaskUIC.I);
        fi5.d.a(((MultiTaskUIC.E - MultiTaskUIC.L) - (MultiTaskUIC.H * 8)) / 2.0d);
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "initMultiTaskViewParams width:" + MultiTaskUIC.K + " height:" + MultiTaskUIC.L + " oneItemContentWidth:" + MultiTaskUIC.M + " oneItemContentHeight:" + MultiTaskUIC.N, null);
    }
}

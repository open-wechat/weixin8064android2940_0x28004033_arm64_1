package ra5;

import com.tencent.mm.xeffect.XEffectLog;
import com.tencent.mm.xeffect.effect.EffectManager;

/* loaded from: classes13.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public static final y a(g gVar, long j16, k kVar) {
        gVar.getClass();
        g gVar2 = EffectManager.f201426c;
        XEffectLog.f201425a.i("EffectManager", "create effect ptr:" + j16 + ", type:" + kVar, new Object[0]);
        switch (kVar.ordinal()) {
            case 5:
                return new s(j16);
            case 6:
                return new c(j16);
            case 7:
                return new d(j16);
            case 8:
                return new u(j16);
            case 9:
                return new n(j16);
            case 10:
                return new z(j16);
            case 11:
                return new p(j16);
            case 12:
                return new m(j16);
            case 13:
                return new l(j16);
            case 14:
                return new b(j16);
            case 15:
                return new w(j16);
            case 16:
                return new a(j16);
            case 17:
                return new t(j16);
            default:
                return null;
        }
    }
}

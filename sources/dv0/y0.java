package dv0;

import com.tencent.mm.plugin.appbrand.jsapi.i6;
import com.tencent.mm.plugin.appbrand.jsapi.mc;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import tq4.nh;
import wq4.b20;
import wq4.c20;
import wq4.qk4;

/* loaded from: classes11.dex */
public class y0 implements d4 {

    /* renamed from: d */
    public int f216459d = 0;

    /* renamed from: e */
    public long f216460e = 0;

    /* renamed from: f */
    public int f216461f = 0;

    /* renamed from: g */
    public final /* synthetic */ nh f216462g;

    /* renamed from: h */
    public final /* synthetic */ a1 f216463h;

    public y0(a1 a1Var, nh nhVar) {
        this.f216463h = a1Var;
        this.f216462g = nhVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        c20 c20Var;
        LinkedList linkedList;
        int i16;
        int i17;
        com.tencent.mm.plugin.zero.b1 b1Var = new com.tencent.mm.plugin.zero.b1();
        boolean zA = rg0.j1.a();
        a1 a1Var = this.f216463h;
        if (!zA) {
            com.tencent.mm.sdk.platformtools.m2.e(a1Var.f216240d, "syncRespHandler acc is not ready STOP :%s", a1Var.f216257x);
            a1Var.f216257x = null;
            return false;
        }
        if (a1Var.f216255v) {
            b1Var.c(a1Var);
            a1Var.f216257x = null;
            return false;
        }
        nh nhVar = a1Var.f216257x;
        String str = a1Var.f216240d;
        if (nhVar == null || (c20Var = nhVar.f366640a.f408359e) == null || (linkedList = c20Var.f396095e) == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "syncRespHandler CmdList is null! Stop Processing :%s", nhVar);
            b1Var.c(a1Var);
            a1Var.f216257x = null;
            return false;
        }
        b1Var.b(a1Var);
        this.f216461f++;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (int i18 = 0; i18 < 5; i18 = i17 + 1) {
            if (this.f216459d < linkedList.size()) {
                linkedList.size();
                int i19 = ((b20) linkedList.get(this.f216459d)).f395256d;
                int i26 = ((b20) linkedList.get(this.f216459d)).f395257e.f405658d;
                b20 cmd = (b20) linkedList.get(this.f216459d);
                nl.h hVar = nl.h.f312545a;
                qk4 resp = this.f216462g.f366640a;
                kotlin.jvm.internal.o.g(cmd, "cmd");
                kotlin.jvm.internal.o.g(resp, "resp");
                i16 = 5;
                i17 = i18;
                if (!b1Var.d(this.f216463h, this.f216459d, linkedList.size(), cmd, false, com.tencent.mm.booter.w1.e(), 4)) {
                    com.tencent.mm.sdk.platformtools.m2.s(str, "DoCmd Failed index:%d", Integer.valueOf(this.f216459d));
                }
                this.f216459d++;
            } else {
                i16 = 5;
                i17 = i18;
            }
            if (this.f216459d >= linkedList.size()) {
                this.f216460e += System.currentTimeMillis() - jCurrentTimeMillis;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - a1Var.f216258y;
                com.tencent.mm.sdk.platformtools.m2.j(str, "syncRespHandler process DONE idx:%d size:%d time[%d,%d] count:%d %s", Integer.valueOf(this.f216459d), Integer.valueOf(linkedList.size()), Long.valueOf(jCurrentTimeMillis2), Long.valueOf(this.f216460e), Integer.valueOf(this.f216461f), a1Var.f216257x);
                a1Var.L(a1Var.f216257x);
                b1Var.a(a1Var);
                Integer[] numArr = new Integer[i16];
                numArr[0] = 240;
                numArr[1] = 239;
                numArr[2] = 238;
                numArr[3] = 237;
                numArr[4] = Integer.valueOf(i6.CTRL_INDEX);
                int iQ1 = x8.q1((Integer) ql3.f.w((int) this.f216460e, new int[]{100, 300, 1000, 3000}, numArr));
                ql3.f fVar = ql3.f.INSTANCE;
                fVar.idkeyStat(99L, iQ1, 1L, false);
                Integer[] numArr2 = new Integer[7];
                numArr2[0] = Integer.valueOf(mc.CTRL_INDEX);
                numArr2[1] = 248;
                numArr2[2] = 247;
                numArr2[3] = 246;
                numArr2[4] = 245;
                numArr2[i16] = 244;
                numArr2[6] = 243;
                fVar.idkeyStat(99L, x8.q1((Integer) ql3.f.w(linkedList.size(), new int[]{0, 1, 2, 3, 5, 10}, numArr2)), 1L, false);
                fVar.idkeyStat(99L, vs4.c.f385905a ? 241L : 242L, 1L, false);
                fVar.idkeyStat(99L, a1Var.f216251r, 1L, false);
                fVar.idkeyStat(99L, 0L, 1L, false);
                Object[] objArr = new Object[8];
                objArr[0] = Integer.valueOf(linkedList.size());
                objArr[1] = Long.valueOf(jCurrentTimeMillis2);
                objArr[2] = Integer.valueOf(a1Var.f216251r);
                objArr[3] = Integer.valueOf(a1Var.f216257x.f366640a.f408360f);
                objArr[4] = Long.valueOf(this.f216460e);
                objArr[i16] = Integer.valueOf(this.f216461f);
                objArr[6] = a1Var.f216256w;
                objArr[7] = Integer.valueOf(vs4.c.f385905a ? 1 : 2);
                fVar.c(12063, objArr);
                a1Var.f216257x = null;
                return false;
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis > 500) {
                this.f216460e += System.currentTimeMillis() - jCurrentTimeMillis;
                return true;
            }
        }
        this.f216460e += System.currentTimeMillis() - jCurrentTimeMillis;
        return true;
    }
}

package oy1;

import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import rd5.t0;
import rg0.j1;
import wq4.c63;
import wq4.d63;

/* loaded from: classes8.dex */
public class m extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f323101d;

    /* renamed from: e, reason: collision with root package name */
    public final int f323102e;

    public m(int i16) {
        this.f323102e = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.LinkedList K(boolean r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oy1.m.K(boolean):java.util.LinkedList");
    }

    public final void L(int i16) {
        int iI1 = (int) x8.i1();
        if (iI1 > i16) {
            j1.u().d().x(y2.USERINFO_GET_EXPT_LAST_TIME_SEC_INT, Integer.valueOf(iI1));
        } else {
            j1.u().d().x(y2.USERINFO_GET_EXPT_LAST_TIME_SEC_INT, Integer.valueOf(i16));
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f323101d = u0Var;
        try {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new c63();
            lVar.f66575b = new d63();
            lVar.f66576c = "/cgi-bin/mmexptappsvr-bin/getexptconfig";
            lVar.f66577d = 2738;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            o oVarA = lVar.a();
            c63 c63Var = (c63) oVarA.f66620a.f66594a;
            c63Var.f396193e = this.f323102e;
            c63Var.f396192d = ((Integer) j1.u().d().m(y2.USERINFO_GET_EXPT_LAST_TIME_SEC_INT, 0)).intValue();
            e eVarHb = e.Hb();
            boolean z17 = eVarHb.f323090h;
            eVarHb.f323090h = false;
            c63Var.f396194f = K(z17);
            long jJb = e.Hb().Jb();
            g0.INSTANCE.idkeyStat(863L, 0L, 1L, false);
            Object[] objArr = new Object[6];
            objArr[0] = Integer.valueOf(c63Var.f396193e);
            objArr[1] = Integer.valueOf(c63Var.f396192d);
            LinkedList linkedList = c63Var.f396194f;
            objArr[2] = Integer.valueOf(linkedList != null ? linkedList.size() : 0);
            objArr[3] = Long.valueOf(jJb);
            objArr[4] = Boolean.valueOf(z17);
            objArr[5] = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
            m2.j("MicroMsg.NetSceneGetExpt", "get expt config scene[%d] lastGetSvrSec[%d] localExptList[%d] exptKeyCount[%d] needFixAllExpt[%b] cost[%d]", objArr);
            return dispatch(sVar, oVarA, this);
        } catch (Exception e16) {
            m2.n("MicroMsg.NetSceneGetExpt", e16, "get expt error", new Object[0]);
            return -1;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2738;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetExpt", "get expt on gy end. errType[%d] erroCode[%d] errMsg[%s]", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            d63 d63Var = (d63) ((o) v0Var).f66621b.f66604a;
            ((t0) t0.f344539d).h(new l(this, d63Var), "netscene_getexpt");
        } else {
            g0.INSTANCE.idkeyStat(863L, 2L, 1L, false);
            m2.s("MicroMsg.NetSceneGetExpt", "get expt error", null);
            L((int) x8.i1());
        }
        this.f323101d.onSceneEnd(i17, i18, str, this);
    }
}

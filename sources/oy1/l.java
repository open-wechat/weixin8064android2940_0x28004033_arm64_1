package oy1;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;
import wq4.d63;
import wq4.li0;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d63 f323099d;

    /* renamed from: e */
    public final /* synthetic */ m f323100e;

    public l(m mVar, d63 d63Var) {
        this.f323100e = mVar;
        this.f323099d = d63Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        m mVar = this.f323100e;
        mVar.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        d63 d63Var = this.f323099d;
        if (d63Var == null || d63Var.getBaseResponse() == null) {
            return;
        }
        if (d63Var.getBaseResponse().f403044d != 0) {
            m2.s("MicroMsg.NetSceneGetExpt", "get expt error. resp baseResp [%d] [%s]", Integer.valueOf(d63Var.getBaseResponse().f403044d), d63Var.getBaseResponse().f403045e);
            g0.INSTANCE.idkeyStat(863L, 2L, 1L, false);
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = d63Var.f397171g;
        if (linkedList2 != null && !linkedList2.isEmpty()) {
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                li0 li0Var = (li0) it.next();
                qy1.c cVar = new qy1.c();
                cVar.y0(li0Var.f404082g);
                cVar.field_exptCheckSum = li0Var.f404084i;
                cVar.field_bucketSrc = li0Var.f404085m;
                cVar.field_paramHashVal = li0Var.f404086n;
                int i16 = cVar.field_exptId;
                int i17 = li0Var.f404079d;
                if (i16 != i17 || cVar.field_groupId != li0Var.f404080e || cVar.field_exptSeq != li0Var.f404081f) {
                    m2.s("MicroMsg.NetSceneGetExpt", "expt item proto[%d %d %d] is different expt content[%d %d %d]", Integer.valueOf(i17), Integer.valueOf(li0Var.f404080e), Integer.valueOf(li0Var.f404081f), Integer.valueOf(cVar.field_exptId), Integer.valueOf(cVar.field_groupId), Integer.valueOf(cVar.field_exptSeq));
                    g0.INSTANCE.idkeyStat(863L, 6L, 1L, false);
                }
                linkedList.add(cVar);
            }
        }
        e eVarHb = e.Hb();
        int i18 = d63Var.f397172h;
        LinkedList linkedList3 = d63Var.f397170f;
        eVarHb.Nc(i18, linkedList3, linkedList, d63Var.f397173i);
        mVar.L(d63Var.f397168d);
        j1.u().d().x(y2.USERINFO_GET_EXPT_INTERVAL_SEC_INT, Integer.valueOf(d63Var.f397169e));
        g0.INSTANCE.idkeyStat(863L, 1L, 1L, false);
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(d63Var.f397168d);
        objArr[1] = Integer.valueOf(d63Var.f397169e);
        objArr[2] = Integer.valueOf(d63Var.f397172h);
        objArr[3] = Integer.valueOf(linkedList3 != null ? linkedList3.size() : 0);
        objArr[4] = Integer.valueOf(linkedList.size());
        objArr[5] = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
        m2.j("MicroMsg.NetSceneGetExpt", "update expt svrTime:%d interval:%d exptFlag:%d  deleteCount:[svr:%d] replaceCount:[svr:%d] cost[%d]", objArr);
    }
}

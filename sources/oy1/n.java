package oy1;

import android.os.Build;
import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.ExptAppReportStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import rg0.j1;
import vn.w0;
import wq4.a63;
import wq4.b63;
import wq4.hi0;
import wq4.sa0;

/* loaded from: classes8.dex */
public class n extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f323103d;

    /* renamed from: e, reason: collision with root package name */
    public final int f323104e;

    /* renamed from: f, reason: collision with root package name */
    public int f323105f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f323106g;

    public n(int i16) {
        this.f323104e = 0;
        this.f323105f = 1;
        this.f323104e = i16;
        this.f323105f = i16 == 3 ? 0 : 1;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkedList linkedList = new LinkedList();
        List listA = qy1.b.f().a();
        StringBuilder sb6 = new StringBuilder(4096);
        ArrayList arrayList = (ArrayList) listA;
        if (arrayList.size() > 0) {
            ExptAppReportStruct exptAppReportStruct = new ExptAppReportStruct();
            Iterator it = arrayList.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                qy1.a aVar = (qy1.a) it.next();
                if (aVar != null) {
                    hi0 hi0Var = new hi0();
                    int i18 = aVar.f340896d;
                    hi0Var.f400805d = i18;
                    hi0Var.f400806e = aVar.f340897e;
                    int i19 = aVar.f340898f;
                    hi0Var.f400807f = i19;
                    hi0Var.f400810i = aVar.f340905p;
                    exptAppReportStruct.f53353d = i18;
                    exptAppReportStruct.f53354e = i19;
                    exptAppReportStruct.f53356g = aVar.f340899g;
                    exptAppReportStruct.f53355f = 1;
                    exptAppReportStruct.l();
                    linkedList.add(hi0Var);
                    if (i17 >= 100) {
                        m2.j("MicroMsg.NetSceneGetExptApp", "req local expt app List [%s]", sb6);
                        sb6.setLength(0);
                        i17 = 0;
                    }
                    sb6.append("{Id: " + aVar.f340896d + " group: " + aVar.f340897e + " seq: " + aVar.f340898f + "}");
                    sb6.append(";");
                    i17++;
                }
            }
        }
        m2.j("MicroMsg.NetSceneGetExptApp", "req local expt app List [%s] cost[%d]", sb6, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        this.f323106g = linkedList;
    }

    public final sa0 K() {
        sa0 sa0Var = new sa0();
        sa0Var.f409746d = Build.MANUFACTURER;
        sa0Var.f409747e = w0.m();
        String str = Build.VERSION.SDK_INT + "";
        sa0Var.f409748f = str;
        String str2 = Build.CPU_ABI;
        sa0Var.f409749g = str2;
        m2.j("MicroMsg.NetSceneGetExptApp", "create Device type manufacturer[%s] model[%s] os_api[%s] cpu[%s]", sa0Var.f409746d, sa0Var.f409747e, str, str2);
        return sa0Var;
    }

    public final void L(int i16) {
        int iI1 = (int) x8.i1();
        if (iI1 > i16) {
            j1.u().d().x(y2.USERINFO_GET_EXPT_APP_LAST_TIME_SEC_INT, Integer.valueOf(iI1));
        } else {
            j1.u().d().x(y2.USERINFO_GET_EXPT_APP_LAST_TIME_SEC_INT, Integer.valueOf(i16));
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f323103d = u0Var;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new a63();
            lVar.f66575b = new b63();
            lVar.f66576c = "/cgi-bin/mmfddataappsvr/getexptappconfig";
            lVar.f66577d = 1110;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            o oVarA = lVar.a();
            a63 a63Var = (a63) oVarA.f66620a.f66594a;
            a63Var.f394485e = this.f323104e;
            a63Var.f394484d = ((Integer) j1.u().d().m(y2.USERINFO_GET_EXPT_APP_LAST_TIME_SEC_INT, 0)).intValue();
            a63Var.f394486f = K();
            a63Var.f394489i = (String) j1.u().d().m(y2.USERINFO_GET_EXPT_APP_GLOBAL_SEQ_STRING, "");
            if (!j1.u().d().o(y2.USERINFO_NEXT_GET_EXPT_APP_IS_INCREMENT_BOOLEAN, true)) {
                this.f323105f = 0;
            }
            a63Var.f394488h = this.f323105f;
            int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_GET_EXPT_APP_NEED_LOCAL_LIST_INT, 1)).intValue();
            LinkedList linkedList = this.f323106g;
            if (iIntValue == 1 || a63Var.f394488h == 0) {
                a63Var.f394487g = linkedList;
            }
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(863L, 155L, 1L, false);
            if (this.f323105f == 0) {
                fVar.idkeyStat(863L, 166L, 1L, false);
            } else {
                fVar.idkeyStat(863L, 167L, 1L, false);
            }
            Object[] objArr = new Object[8];
            objArr[0] = Integer.valueOf(a63Var.f394485e);
            objArr[1] = Integer.valueOf(a63Var.f394484d);
            objArr[2] = Integer.valueOf(a63Var.f394488h);
            objArr[3] = a63Var.f394489i;
            objArr[4] = Integer.valueOf(iIntValue);
            objArr[5] = Integer.valueOf(linkedList != null ? linkedList.size() : 0);
            LinkedList linkedList2 = a63Var.f394487g;
            objArr[6] = Integer.valueOf(linkedList2 != null ? linkedList2.size() : 0);
            objArr[7] = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
            m2.j("MicroMsg.NetSceneGetExptApp", "get expt app scene[%d] lastGetSvrSec[%d] IsIncrement[%d] GlobalSequence[%s] nextReqNeedLocalList[%d] localExptList[%d %d] cost[%d]", objArr);
            return dispatch(sVar, oVarA, this);
        } catch (Exception e16) {
            m2.n("MicroMsg.NetSceneGetExptApp", e16, "", new Object[0]);
            return -1;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1110;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws JSONException {
        if (i17 == 0 && i18 == 0) {
            b63 b63Var = (b63) ((o) v0Var).f66621b.f66604a;
            if (b63Var != null && b63Var.BaseResponse.f403044d == 0) {
                ArrayList arrayList = new ArrayList();
                LinkedList linkedList = b63Var.f395335h;
                if (linkedList != null && linkedList.size() > 0) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        hi0 hi0Var = (hi0) it.next();
                        qy1.a aVar = new qy1.a();
                        aVar.a(hi0Var.f400808g);
                        arrayList.add(aVar);
                    }
                }
                e eVarHb = e.Hb();
                int i19 = b63Var.f395333f;
                LinkedList linkedList2 = b63Var.f395334g;
                eVarHb.Vc(i19, linkedList2, arrayList);
                L(b63Var.f395331d);
                int i26 = b63Var.f395332e;
                j1.u().d().x(y2.USERINFO_GET_EXPT_APP_INTERVAL_SEC_INT, Integer.valueOf(i26));
                int i27 = b63Var.f395336i;
                j1.u().d().x(y2.USERINFO_GET_EXPT_APP_NEED_LOCAL_LIST_INT, Integer.valueOf(i27));
                String str2 = b63Var.f395337m;
                j1.u().d().x(y2.USERINFO_GET_EXPT_APP_GLOBAL_SEQ_STRING, str2);
                Object[] objArr = new Object[5];
                objArr[0] = Integer.valueOf(i26);
                objArr[1] = Integer.valueOf(i27);
                objArr[2] = str2;
                objArr[3] = Integer.valueOf(arrayList.size());
                objArr[4] = Integer.valueOf(linkedList2 != null ? linkedList2.size() : 0);
                m2.j("MicroMsg.NetSceneGetExptApp", "updateExpt interval[%d] nextReqNeedLocalList[%d] globalSeq[%s] updateList[%d] deleteList[%d]", objArr);
                i = 1;
            }
            if (i != 0) {
                ql3.f.INSTANCE.idkeyStat(863L, 156L, 1L, false);
                if (this.f323105f == 0) {
                    e.Hb().ic(true);
                }
            } else {
                ql3.f.INSTANCE.idkeyStat(863L, 157L, 1L, false);
            }
        } else {
            m2.s("MicroMsg.NetSceneGetExptApp", "get expt error", null);
            L((int) x8.i1());
            ql3.f.INSTANCE.idkeyStat(863L, 157L, 1L, false);
        }
        this.f323103d.onSceneEnd(i17, i18, str, this);
    }
}

package com.tencent.mm.plugin.datareport.cgi;

import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.he5;
import wq4.ie5;
import wq4.je5;
import wq4.me5;

/* loaded from: classes12.dex */
public class p extends n1 implements l0 {

    /* renamed from: d */
    public u0 f91292d;

    /* renamed from: e */
    public final a f91293e;

    /* renamed from: f */
    public final q f91294f;

    /* renamed from: g */
    public final LinkedList f91295g;

    /* renamed from: h */
    public int f91296h = 0;

    /* renamed from: i */
    public long f91297i = 0;

    public p(a aVar, q qVar) {
        this.f91293e = aVar;
        this.f91294f = qVar;
        qVar.getClass();
        LinkedList linkedList = new LinkedList();
        ConcurrentLinkedQueue concurrentLinkedQueue = qVar.f91302d;
        if (concurrentLinkedQueue != null) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                linkedList.add((he5) it.next());
            }
        }
        this.f91295g = linkedList;
    }

    public final String K() throws JSONException {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        Iterator it = this.f91295g.iterator();
        while (it.hasNext()) {
            he5 he5Var = (he5) it.next();
            stringBuffer.append(q.c(he5Var));
            stringBuffer.append("||");
            JSONObject jSONObject = new JSONObject();
            String str = he5Var.f400754h;
            try {
                oy0.f.b(jSONObject, "item_type", Integer.valueOf(he5Var.f400750d.f399008d));
                oy0.f.b(jSONObject, oa.b.ITEM_ID, he5Var.f400750d.f399009e);
                oy0.f.b(jSONObject, "sdk_session_id", he5Var.f400750d.f399013i);
                jSONObject.put("curPageJson", new JSONObject(he5Var.f400750d.f399010f));
                jSONObject.put("refPageJson", new JSONObject(he5Var.f400750d.f399012h));
                jSONObject.put("sourcePageJson", new JSONObject(he5Var.f400750d.f399011g));
                oy0.f.b(jSONObject, "event_id", he5Var.f400751e);
                oy0.f.f323081a.d(jSONObject, "event_time", he5Var.f400752f, false);
                jSONObject.toString();
            } catch (JSONException | Exception unused) {
            }
        }
        m2.j("MicroMsg.SDKCGIReport.NetSceneCliReportData", "simpleInfo %s", stringBuffer.toString());
        return stringBuffer2.toString();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        q qVar = this.f91294f;
        a aVar = this.f91293e;
        this.f91296h++;
        this.f91292d = u0Var;
        try {
            boolean z16 = x8.f182599a;
            this.f91297i = SystemClock.elapsedRealtime();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new ie5();
            lVar.f66575b = new je5();
            lVar.f66576c = aVar.f91269c;
            lVar.f66577d = aVar.f91268b;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            ie5 ie5Var = (ie5) oVarA.f66620a.f66594a;
            ie5Var.f401515e = "3.1.1";
            ie5Var.f401514d = aVar.f91267a;
            LinkedList linkedList = this.f91295g;
            ie5Var.f401519i = linkedList;
            me5 me5Var = new me5();
            ie5Var.f401516f = me5Var;
            me5Var.f404871d = System.currentTimeMillis();
            ie5Var.f401516f.f404872e = kc.c();
            ie5Var.f401520m = qVar.f91309k;
            long j16 = ie5Var.f401516f.f404871d;
            SystemClock.elapsedRealtime();
            ie5Var.f401518h = zr1.a.d();
            xq1.g.m(ie5Var.computeSize(), qVar.f91300b);
            K();
            ql3.f.INSTANCE.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, 0);
            Object[] objArr = new Object[5];
            objArr[0] = Integer.valueOf(hashCode());
            objArr[1] = aVar;
            objArr[2] = Integer.valueOf(linkedList != null ? linkedList.size() : 0);
            objArr[3] = Integer.valueOf(ie5Var.computeSize());
            objArr[4] = Long.valueOf(SystemClock.elapsedRealtime() - this.f91297i);
            m2.j("MicroMsg.SDKCGIReport.NetSceneCliReportData", "NetSceneCliReportData doscene [%d] info[%s] dataList[%d] req[%d] cost[%d]", objArr);
            return dispatch(sVar, oVarA, this);
        } catch (Exception e16) {
            m2.e("MicroMsg.SDKCGIReport.NetSceneCliReportData", "do scene error[%s]", e16.toString());
            return -1;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return this.f91293e.f91268b;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        long j16 = this.f91297i;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        int iQ1 = x8.q1((Integer) ql3.f.u((int) (jElapsedRealtime / 1000), new int[]{1, 2, 3, 4}, 6, 10));
        m2.j("MicroMsg.SDKCGIReport.NetSceneCliReportData", "on gy end [%d]. errType[%d] erroCode[%d] errMsg[%s] cost[%d] res[%d]", Integer.valueOf(hashCode()), Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(jElapsedRealtime), Integer.valueOf(iQ1));
        if (i17 == 0 && i18 == 0) {
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, 1);
            fVar.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, iQ1);
            je5 je5Var = (je5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            if (je5Var != null) {
                long j17 = je5Var.f402316d;
                q qVar = this.f91294f;
                qVar.f91305g = j17;
                qVar.f91306h = je5Var.f402317e;
                long j18 = qVar.f91309k;
                long j19 = je5Var.f402319g;
                if (j18 != j19) {
                    qVar.f91309k = j19;
                    qVar.f91308j.addAll(je5Var.f402318f);
                }
            }
        } else {
            ql3.f.INSTANCE.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, 2);
        }
        this.f91292d.onSceneEnd(i17, i18, str, this);
    }
}

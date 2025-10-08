package com.tencent.mm.plugin.datareport.cgi;

import android.os.SystemClock;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.autogen.events.GetCollectMapItemEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import dl.nf;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.he5;

/* loaded from: classes12.dex */
public class r {

    /* renamed from: h, reason: collision with root package name */
    public static r f91310h;

    /* renamed from: a, reason: collision with root package name */
    public final g f91311a;

    /* renamed from: b, reason: collision with root package name */
    public final b f91312b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f91313c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f91314d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f91315e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f91316f;

    /* renamed from: g, reason: collision with root package name */
    public final u0 f91317g;

    public r() {
        final b0 b0Var = b0.f50648d;
        IListener<ExptChangeEvent> iListener = new IListener<ExptChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.datareport.cgi.ReportDataLogic$1
            {
                this.__eventId = -31521245;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                b bVar = this.f91265d.f91312b;
                if (bVar == null) {
                    return false;
                }
                bVar.a("expt_change");
                return false;
            }
        };
        IListener<GetCollectMapItemEvent> iListener2 = new IListener<GetCollectMapItemEvent>(b0Var) { // from class: com.tencent.mm.plugin.datareport.cgi.ReportDataLogic$2
            {
                this.__eventId = 1171851919;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                GetCollectMapItemEvent getCollectMapItemEvent = (GetCollectMapItemEvent) iEvent;
                if (getCollectMapItemEvent != null) {
                    nf nfVar = getCollectMapItemEvent.f51732h;
                    g gVar = this.f91266d.f91311a;
                    getCollectMapItemEvent.f51731g.getClass();
                    getCollectMapItemEvent.f51731g.getClass();
                    getCollectMapItemEvent.f51731g.getClass();
                    gVar.getClass();
                    boolean z16 = x8.f182599a;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    StringBuffer stringBuffer = new StringBuffer();
                    LinkedList linkedList = new LinkedList();
                    synchronized (gVar.f91279b) {
                        try {
                            LinkedList linkedList2 = (LinkedList) gVar.f91281d.get("0_null_null");
                            if (!x8.L0(linkedList2)) {
                                Iterator it = linkedList2.iterator();
                                while (it.hasNext()) {
                                    q qVar = (q) it.next();
                                    if (qVar != null) {
                                        ConcurrentLinkedQueue concurrentLinkedQueue = qVar.f91302d;
                                        if (!(concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty())) {
                                            Iterator it5 = qVar.f91302d.iterator();
                                            while (it5.hasNext()) {
                                                he5 he5Var = (he5) it5.next();
                                                linkedList.add(he5Var.f400753g);
                                                try {
                                                    String strOptString = new JSONObject(he5Var.f400753g).optString("feedid", "");
                                                    if (!x8.K0(strOptString)) {
                                                        stringBuffer.append(strOptString);
                                                        stringBuffer.append(",");
                                                    }
                                                } catch (JSONException unused) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            m2.j("MicroMsg.SDKCGIReport.CollectLogic", "checkToReturnCollectMapItem result[%d] cost[%d] businessId[%d] itemId[%s] eventId[%s] feedid list[%s]", Integer.valueOf(linkedList.size()), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), 0, null, null, stringBuffer);
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                    nfVar.getClass();
                }
                return false;
            }
        };
        this.f91317g = new s(this);
        this.f91311a = new g();
        this.f91312b = new b();
        this.f91315e = new LinkedList();
        this.f91316f = new HashSet();
        this.f91313c = new HashSet();
        iListener.alive();
        iListener2.alive();
        System.currentTimeMillis();
        kc.c();
        SystemClock.elapsedRealtime();
    }

    public final void a(n1 n1Var) {
        if (n1Var == null || !(n1Var instanceof p)) {
            return;
        }
        p pVar = (p) n1Var;
        Integer numValueOf = Integer.valueOf(pVar.hashCode());
        Integer numValueOf2 = Integer.valueOf(pVar.f91296h);
        a aVar = pVar.f91293e;
        m2.s("MicroMsg.SDKCGIReport.ReportDataLogic", "send fail hashcode[%d] doScene[%d] try[%d]", numValueOf, numValueOf2, Integer.valueOf(aVar.f91270d));
        int i16 = pVar.f91296h;
        int i17 = aVar.f91270d;
        HashSet hashSet = this.f91316f;
        if (i16 > i17) {
            hashSet.remove(n1Var);
            ql3.f.INSTANCE.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, 3);
        } else {
            if (j1.d().h(pVar, 0)) {
                return;
            }
            hashSet.remove(n1Var);
        }
    }
}

package kq1;

import android.content.Context;
import android.net.ConnectivityManager;
import bv4.n0;
import bv4.w;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.y0;
import oh5.f0;
import org.json.JSONException;
import rd5.t0;
import rg0.j1;
import xq1.b0;
import yy0.k0;
import yy0.l0;
import zk5.x0;

@cv4.b
/* loaded from: classes12.dex */
public class q extends w implements p {
    @Override // bv4.w
    public void onAccountInitialized(Context context) throws JSONException, NumberFormatException {
        k0 k0VarA;
        boolean z16;
        boolean z17;
        m2.j("Amoeba.PluginDataReport", "PluginDataReport onAccountInitialized [%d]", Integer.valueOf(hashCode()));
        vr1.d dVarA = vr1.d.a();
        vr1.b bVar = dVarA.f385636b;
        if (bVar != null) {
            bVar.f385631b = null;
            k0 k0Var = bVar.f385630a;
            if (k0Var != null) {
                k0Var.A(bVar.hashCode());
            }
            bVar.f385630a = null;
            dVarA.f385636b = null;
        }
        vr1.b bVar2 = new vr1.b();
        dVarA.f385636b = bVar2;
        bVar2.f385631b = null;
        k0 k0Var2 = bVar2.f385630a;
        if (k0Var2 != null) {
            k0Var2.A(bVar2.hashCode());
        }
        bVar2.f385630a = null;
        try {
            k0VarA = l0.a(bVar2.hashCode(), j1.u().h() + "newuba.db", vr1.b.f385629d, true);
        } catch (Exception e16) {
            m2.e("Amoeba.NewUserBehaviourCacheWCDB", "[createDataBase] throw Exception : " + e16.getMessage(), null);
            k0VarA = null;
        }
        if (k0VarA == null) {
            m2.e("Amoeba.NewUserBehaviourCacheWCDB", "[reset] dataDB is null", null);
        } else {
            bVar2.f385630a = k0VarA;
            bVar2.f385631b = new vr1.c(bVar2, k0VarA, "NewUserBehaviourCache", new String[0]);
        }
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_smc_max_log_item_size, 15) > 0) {
            dVarA.f385635a = (r3 * 1024) - 50;
        }
        vq1.i iVar = vq1.i.f385456d;
        kotlin.jvm.internal.o.g(context, "context");
        if (a3.q()) {
            iVar.a(context);
            ((t0) t0.f344539d).k(vq1.f.f385453d, 1000L, "MicroMsg.CgiReportService");
            xq1.c cVar = xq1.c.f426899a;
            if (xq1.c.f426900b != null) {
                cVar.a();
            }
            xq1.c.f426901c.put(428459010, xq1.b.f426883a);
            cVar.c();
            lr1.g.f299316i.k(iVar);
            vq1.a.f385429a.c(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
            vq1.a.f385430b = Integer.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_data_report_sdk_cgi_history_msg_config, 1));
            ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_data_report_sdk_cgi_history_msg_order_config, 1);
            vq1.a.f385431c = Integer.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_data_report_sdk_cgi_send_task_config, 5));
            String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_data_report_sdk_cgi_collect_event_config, "", true);
            if (!kotlin.jvm.internal.o.b(strFa, "")) {
                kotlin.jvm.internal.o.d(strFa);
                m2.j("MicroMsg.CgiReportConfig", "collectInfoMap = ".concat(strFa), null);
                List listB0 = wk5.n0.b0(strFa, new String[]{"|"}, false, 0, 6, null);
                ArrayList arrayList = new ArrayList(ph5.d0.q(listB0, 10));
                Iterator it = listB0.iterator();
                while (it.hasNext()) {
                    List listB02 = wk5.n0.b0((String) it.next(), new String[]{"@"}, false, 0, 6, null);
                    if (listB02.size() == 3) {
                        String str = (String) listB02.get(0);
                        try {
                            Integer.parseInt(str);
                            z17 = true;
                        } catch (Exception unused) {
                            z17 = false;
                        }
                        if (z17) {
                            int i16 = Integer.parseInt(str);
                            Map map = vq1.a.f385432d;
                            Map linkedHashMap = (Map) ((LinkedHashMap) map).get(Integer.valueOf(i16));
                            if (linkedHashMap == null) {
                                linkedHashMap = new LinkedHashMap();
                                map.put(Integer.valueOf(i16), linkedHashMap);
                            }
                            List arrayList2 = (List) linkedHashMap.get(listB02.get(1));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                linkedHashMap.put(listB02.get(1), arrayList2);
                            }
                            if (!arrayList2.contains(listB02.get(2))) {
                                arrayList2.add(listB02.get(2));
                            }
                        }
                    }
                    arrayList.add(f0.f319900a);
                }
            }
            String strFa2 = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_data_report_sdk_cgi_history_msg_biz_id_config, "", true);
            if (!kotlin.jvm.internal.o.b(strFa2, "")) {
                kotlin.jvm.internal.o.d(strFa2);
                if (vq1.a.f385433e == null) {
                    vq1.a.f385433e = new ArrayList();
                }
                for (String str2 : wk5.n0.b0(strFa2, new String[]{"|"}, false, 0, 6, null)) {
                    try {
                        Integer.parseInt(str2);
                        z16 = true;
                    } catch (Exception unused2) {
                        z16 = false;
                    }
                    if (z16) {
                        List list = vq1.a.f385433e;
                        kotlin.jvm.internal.o.d(list);
                        ((ArrayList) list).add(Integer.valueOf(Integer.parseInt(str2)));
                    }
                }
            }
            vq1.a aVar = vq1.a.f385429a;
            List listT0 = ph5.n0.T0(((LinkedHashMap) vq1.i.f385459g).keySet());
            if (vq1.a.f385433e == null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(listT0);
                vq1.a.f385433e = arrayList3;
            }
            Integer num = vq1.a.f385430b;
            if ((num != null ? num.intValue() : 1) == 1) {
                ((t0) t0.f344539d).k(vq1.g.f385454d, 60000L, "MicroMsg.CgiReportService");
            }
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        m2.j("Amoeba.PluginDataReport", "PluginDataReport onAccountRelease [%d]", Integer.valueOf(hashCode()));
        vr1.d dVarA = vr1.d.a();
        vr1.b bVar = dVarA.f385636b;
        if (bVar != null) {
            bVar.f385631b = null;
            k0 k0Var = bVar.f385630a;
            if (k0Var != null) {
                k0Var.A(bVar.hashCode());
            }
            bVar.f385630a = null;
            dVarA.f385636b = null;
        }
        vq1.i iVar = vq1.i.f385456d;
        kotlin.jvm.internal.o.g(context, "context");
        if (a3.q()) {
            vq1.k.f385462a.getClass();
            Map map = vq1.j.f385461b;
            synchronized (map) {
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    ((Number) entry.getKey()).intValue();
                    b0 b0Var = ((vq1.s) entry.getValue()).f385482i;
                    y0.d(b0Var.f426897n, "CgiStorageHelper send destroyed", null, 2, null);
                    y0.d(b0Var.f426898o, "CgiStorageHelper receive destroyed", null, 2, null);
                    x0.a(b0Var.f426894k, null, 1, null);
                    kotlinx.coroutines.l.f(null, new xq1.q(b0Var, null), 1, null);
                }
            }
            xq1.c.f426899a.a();
            lr1.g gVar = lr1.g.f299316i;
            List list = lr1.g.f299320p;
            synchronized (list) {
                ((ArrayList) list).remove(iVar);
            }
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                try {
                    ConnectivityManager.NetworkCallback networkCallback = vq1.i.f385458f;
                    if (networkCallback != null) {
                        connectivityManager.unregisterNetworkCallback(networkCallback);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        j1.p().a();
        String str = ((vg0.c) j1.p().a()).f381488a;
    }
}

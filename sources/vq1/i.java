package vq1;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.autogen.events.GetCollectMapItemEvent;
import com.tencent.mm.autogen.mmdata.rpt.SDKClientReportDataStruct;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.rtmp.TXLiveConstants;
import dl.mf;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import vq1.a;
import vq1.j;
import vq1.k;
import wk5.i0;
import wq4.fe5;
import wq4.he5;
import wq4.me5;
import wq4.y14;

/* loaded from: classes12.dex */
public final class i implements lr1.a {

    /* renamed from: d */
    public static final i f385456d;

    /* renamed from: e */
    public static boolean f385457e;

    /* renamed from: f */
    public static ConnectivityManager.NetworkCallback f385458f;

    /* renamed from: g */
    public static final Map f385459g;

    static {
        int i16;
        int i17;
        i iVar = new i();
        f385456d = iVar;
        final b0 b0Var = b0.f50648d;
        IListener<GetCollectMapItemEvent> iListener = new IListener<GetCollectMapItemEvent>(b0Var) { // from class: com.tencent.mm.plugin.datareport.cgi.newreport.CgiReportService$getCollectMapItemIListener$1
            {
                this.__eventId = 1171851919;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                GetCollectMapItemEvent event = (GetCollectMapItemEvent) iEvent;
                o.g(event, "event");
                mf mfVar = event.f51731g;
                if (mfVar == null) {
                    return false;
                }
                j jVar = k.f385462a;
                mfVar.getClass();
                o.f(null, "itemId");
                throw null;
            }
        };
        IListener<ExptChangeEvent> iListener2 = new IListener<ExptChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.datareport.cgi.newreport.CgiReportService$exptIListener$1
            {
                this.__eventId = -31521245;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException, NumberFormatException {
                ExptChangeEvent event = (ExptChangeEvent) iEvent;
                o.g(event, "event");
                a.f385429a.c("expt_change");
                return false;
            }
        };
        f385459g = new LinkedHashMap();
        iListener.alive();
        iListener2.alive();
        try {
            Field[] declaredFields = qq1.b.class.getDeclaredFields();
            kotlin.jvm.internal.o.f(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                Object obj = field.get(qq1.b.class);
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                mq1.a aVar = (mq1.a) field.getAnnotation(mq1.a.class);
                if (aVar != null) {
                    if (num != null) {
                        List listS0 = ph5.z.s0(aVar.clientLogId());
                        if (listS0.isEmpty()) {
                            f385457e = true;
                        } else {
                            Map map = f385459g;
                            ArrayList arrayList = new ArrayList();
                            Iterator it = listS0.iterator();
                            while (it.hasNext()) {
                                int iIntValue = ((Number) it.next()).intValue();
                                if (iIntValue > 0) {
                                    arrayList.add(Integer.valueOf(iIntValue));
                                }
                            }
                            map.put(num, arrayList);
                        }
                        int iCmdId = aVar.cmdId();
                        String cgiPath = aVar.cgiPath();
                        int iRetryCnt = aVar.retryCnt();
                        if (iCmdId <= 0 || kotlin.jvm.internal.o.b(cgiPath, "")) {
                            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                            f385457e = true;
                        } else {
                            a aVar2 = a.f385429a;
                            int iIntValue2 = num.intValue();
                            kotlin.jvm.internal.o.g(cgiPath, "cgiPath");
                            if (iIntValue2 > 0) {
                                a.f385437i.put(Integer.valueOf(iIntValue2), new com.tencent.mm.plugin.datareport.cgi.a(iIntValue2, iCmdId, cgiPath, iRetryCnt));
                            }
                        }
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("init report route bizId = ");
                        sb6.append(num);
                        sb6.append(", cmdId = ");
                        sb6.append(iCmdId);
                        sb6.append(" cgiPath = ");
                        sb6.append(cgiPath);
                        sb6.append(" retryCnt = ");
                        sb6.append(iRetryCnt);
                        sb6.append(" clientLogId = ");
                        String string = Arrays.toString(aVar.clientLogId());
                        kotlin.jvm.internal.o.f(string, "toString(...)");
                        sb6.append(string);
                        sb6.append(" serverLogId = ");
                        String string2 = Arrays.toString(aVar.serverLogId());
                        kotlin.jvm.internal.o.f(string2, "toString(...)");
                        sb6.append(string2);
                        m2.j("MicroMsg.CgiReportService", sb6.toString(), null);
                    } else {
                        f385457e = true;
                    }
                }
            }
            i16 = TXLiveConstants.PLAY_EVT_PLAY_LOADING;
            i17 = 105;
        } catch (Exception unused) {
            m2.e("MicroMsg.CgiReportService", "get kv log config err", null);
            iVar.b();
            ql3.f fVar = ql3.f.INSTANCE;
            i16 = TXLiveConstants.PLAY_EVT_PLAY_LOADING;
            i17 = 105;
            fVar.s(TXLiveConstants.PLAY_EVT_PLAY_LOADING, 105);
        }
        if (f385457e) {
            ql3.f.INSTANCE.s(i16, i17);
            iVar.b();
        }
    }

    @Override // lr1.a
    public void C5(long j16, boolean z16, Activity activity) {
        if (a3.q()) {
            k.f385462a.b(true);
            a(null);
            ((t0) t0.f344539d).k(f.f385453d, 1000L, "MicroMsg.CgiReportService");
            ((t0) t0.f344539d).h(h.f385455d, "MicroMsg.CgiReportService");
        }
    }

    @Override // lr1.a
    public void I3(long j16, boolean z16, Activity activity) {
        if (a3.q()) {
            k.f385462a.b(false);
        }
    }

    public final void a(Context context) {
        if (f385458f == null) {
            if (context == null) {
                context = a3.f181960a;
            }
            Object systemService = context != null ? context.getSystemService("connectivity") : null;
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                try {
                    e eVar = new e(connectivityManager);
                    f385458f = eVar;
                    connectivityManager.requestNetwork(new NetworkRequest.Builder().build(), eVar);
                } catch (Exception e16) {
                    m2.e("MicroMsg.MMKvUtils", "check on line err " + e16, null);
                    try {
                        ConnectivityManager.NetworkCallback networkCallback = f385458f;
                        if (networkCallback != null) {
                            connectivityManager.unregisterNetworkCallback(networkCallback);
                        }
                    } catch (Exception unused) {
                    }
                    f385458f = null;
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(29309);
        Map map = f385459g;
        map.put(1, arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(29309);
        map.put(2, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(29205);
        map.put(3, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(29572);
        map.put(4, arrayList4);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(29771);
        map.put(5, arrayList5);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(29771);
        map.put(9, arrayList6);
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(30149);
        map.put(6, arrayList7);
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(30481);
        map.put(7, arrayList8);
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(30482);
        map.put(8, arrayList9);
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(31502);
        map.put(10, arrayList10);
    }

    public final void c(int i16, he5 he5Var) {
        Map map = f385459g;
        if (!map.containsKey(Integer.valueOf(i16))) {
            m2.e("MicroMsg.CgiReportService", "cur businessId = " + i16, null);
            return;
        }
        SDKClientReportDataStruct sDKClientReportDataStruct = new SDKClientReportDataStruct();
        sDKClientReportDataStruct.f57196d = i16;
        sDKClientReportDataStruct.f57197e = sDKClientReportDataStruct.b("Version", "3.1.1", true);
        sDKClientReportDataStruct.f57198f = zr1.a.e(a3.f181960a);
        sDKClientReportDataStruct.f57199g = zr1.a.d();
        fe5 fe5Var = he5Var.f400750d;
        sDKClientReportDataStruct.f57200h = fe5Var.f399008d;
        sDKClientReportDataStruct.f57201i = sDKClientReportDataStruct.b("ReportSDKItemID", fe5Var.f399009e, true);
        sDKClientReportDataStruct.f57202j = sDKClientReportDataStruct.b("SDKSessionID", he5Var.f400750d.f399013i, true);
        String curr_page_json = he5Var.f400750d.f399010f;
        kotlin.jvm.internal.o.f(curr_page_json, "curr_page_json");
        sDKClientReportDataStruct.f57203k = sDKClientReportDataStruct.b("CurPageJson", i0.s(curr_page_json, ',', ';', false, 4, null), true);
        String ref_page_json = he5Var.f400750d.f399012h;
        kotlin.jvm.internal.o.f(ref_page_json, "ref_page_json");
        sDKClientReportDataStruct.f57204l = sDKClientReportDataStruct.b("RefPageJson", i0.s(ref_page_json, ',', ';', false, 4, null), true);
        String source_page_json = he5Var.f400750d.f399011g;
        kotlin.jvm.internal.o.f(source_page_json, "source_page_json");
        sDKClientReportDataStruct.f57205m = sDKClientReportDataStruct.b("SourcePageJson", i0.s(source_page_json, ',', ';', false, 4, null), true);
        sDKClientReportDataStruct.f57206n = sDKClientReportDataStruct.b("EventID", he5Var.f400751e, true);
        me5 me5Var = he5Var.f400752f;
        sDKClientReportDataStruct.f57208p = me5Var.f404871d;
        sDKClientReportDataStruct.f57207o = me5Var.f404872e;
        String data_json = he5Var.f400753g;
        kotlin.jvm.internal.o.f(data_json, "data_json");
        sDKClientReportDataStruct.f57209q = sDKClientReportDataStruct.b("EventDataJson", i0.s(data_json, ',', ';', false, 4, null), true);
        List list = (List) ((LinkedHashMap) map).get(Integer.valueOf(i16));
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                sDKClientReportDataStruct.n();
                ql3.f.INSTANCE.p(iIntValue, sDKClientReportDataStruct.m(), false, false, true);
            }
        }
    }

    public final void d(int i16, List reportInfoList, boolean z16) {
        Iterator it;
        String str;
        kotlin.jvm.internal.o.g(reportInfoList, "reportInfoList");
        ArrayList arrayList = new ArrayList();
        Iterator it5 = reportInfoList.iterator();
        while (it5.hasNext()) {
            b bVar = (b) it5.next();
            sq1.d dVar = bVar.f385441a;
            if (com.tencent.mm.plugin.datareport.cgi.h.f91283b == null) {
                com.tencent.mm.plugin.datareport.cgi.h.f91283b = new com.tencent.mm.plugin.datareport.cgi.h();
            }
            com.tencent.mm.plugin.datareport.cgi.h hVar = com.tencent.mm.plugin.datareport.cgi.h.f91283b;
            int i17 = dVar.f357941b;
            String str2 = bVar.f385443c;
            String str3 = bVar.f385448h;
            hVar.getClass();
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(i17);
            boolean z17 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            objArr[1] = str2;
            if (str3 == null) {
                str3 = "";
            }
            objArr[2] = str3;
            String str4 = (String) hVar.f91284a.get(String.format("%d:%s:%s", objArr));
            if (x8.K0(str4) ? true : qy1.d.g().l(str4, false, true, false)) {
                int i18 = dVar.f357941b;
                y14 y14Var = new y14();
                y14Var.f414828d = dVar.f357943d;
                i iVar = f385456d;
                int i19 = bVar.f385442b;
                String str5 = bVar.f385443c;
                String str6 = bVar.f385444d;
                String str7 = bVar.f385445e;
                String str8 = bVar.f385446f;
                String str9 = bVar.f385447g;
                String str10 = bVar.f385448h;
                long j16 = bVar.f385449i;
                String str11 = bVar.f385450j;
                it = it5;
                he5 he5Var = new he5();
                fe5 fe5Var = new fe5();
                he5Var.f400750d = fe5Var;
                fe5Var.f399008d = i19;
                if (str5 == null) {
                    str5 = "";
                }
                fe5Var.f399009e = str5;
                if (str6 == null) {
                    str6 = "";
                }
                fe5Var.f399010f = str6;
                if (str7 == null) {
                    str7 = "";
                }
                fe5Var.f399011g = str7;
                if (str8 == null) {
                    str8 = "";
                }
                fe5Var.f399012h = str8;
                if (str9 == null) {
                    str9 = "";
                }
                fe5Var.f399013i = str9;
                me5 me5Var = new me5();
                he5Var.f400752f = me5Var;
                me5Var.f404871d = j16;
                me5Var.f404872e = kc.c();
                he5Var.f400751e = str10;
                if (str11 == null) {
                    str11 = "";
                }
                he5Var.f400753g = str11;
                if (x8.K0(he5Var.f400750d.f399011g)) {
                    fe5 fe5Var2 = he5Var.f400750d;
                    fe5Var2.f399011g = fe5Var2.f399012h;
                }
                if (a3.q()) {
                    iVar.c(dVar.f357941b, he5Var);
                }
                try {
                    String strOptString = new JSONObject(he5Var.f400753g).optString("feedid", "null");
                    fe5 fe5Var3 = he5Var.f400750d;
                    String str12 = String.format("%s_[%s]_[%s]_[%s]", Arrays.copyOf(new Object[]{fe5Var3.f399009e, he5Var.f400751e, strOptString, fe5Var3.f399013i}, 4));
                    kotlin.jvm.internal.o.f(str12, "format(...)");
                    str = str12;
                } catch (NullPointerException | JSONException | Exception unused) {
                    str = "";
                }
                m2.j("MicroMsg.CgiReportService", "createItemData : ".concat(str), null);
                y14Var.f414829e = he5Var;
                y14Var.f414830f = "default";
                y14Var.f414831g = System.currentTimeMillis();
                if (!a3.q()) {
                    String str13 = z9.f182649a;
                    Bundle bundle = new Bundle();
                    bundle.putInt("other_process_add_msg_id", i18);
                    bundle.putByteArray("other_process_add_msg", y14Var.toByteArray());
                    d0.d(str13, bundle, c.class, null);
                } else if (z16) {
                    arrayList.add(y14Var);
                } else {
                    s sVarA = k.f385462a.a(i18);
                    if (sVarA != null) {
                        sVarA.e(y14Var);
                    }
                }
            } else {
                it = it5;
            }
            it5 = it;
        }
        if (z16) {
            j jVar = k.f385462a;
            jVar.getClass();
            s sVarA2 = jVar.a(i16);
            if (sVarA2 != null) {
                m2.j(sVarA2.f385475b, "LiteAppCustomReportCgiEvent size = " + arrayList.size(), null);
                q3 q3VarI = sVarA2.i();
                Message messageObtainMessage = sVarA2.i().obtainMessage();
                messageObtainMessage.what = 1008;
                messageObtainMessage.obj = arrayList;
                q3VarI.sendMessage(messageObtainMessage);
            }
        }
    }
}

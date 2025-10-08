package com.tencent.mm.feature.openmsg.uic;

import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceGetNetworkDeviceInfoEvent;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import dl.a6;
import dl.d6;
import dl.e6;
import dl.z5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wq4.q44;

/* loaded from: classes6.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f63401d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(n0 n0Var) {
        super(1);
        this.f63401d = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList arrayList;
        m4 m4Var;
        v60.a state = (v60.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        m2.j("MicroMsg.OpenMsgDeviceUIC", "init msgId:" + state.f379219g + " talker:" + state.f379221i, null);
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof s60.c)) {
            s60.c cVar = (s60.c) dVar;
            i8 i8Var = cVar.f352132b;
            final n0 n0Var = this.f63401d;
            n0Var.f63415e = i8Var;
            String str = state.f379221i;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            n0Var.f63416f = str;
            ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
            long j16 = state.f379219g;
            d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
            d6Var.f212577a = j16;
            d6Var.f212578b = state.f379221i;
            d6Var.f212580d = -1;
            exDeviceHaveBindNetworkDeviceEvent.e();
            StringBuilder sb6 = new StringBuilder("haveDeviceEvent result.isOk:");
            e6 e6Var = exDeviceHaveBindNetworkDeviceEvent.f51490h;
            sb6.append(e6Var.f212685a);
            m2.j("MicroMsg.OpenMsgDeviceUIC", sb6.toString(), null);
            if (e6Var.f212685a) {
                hl.a aVarK3 = n0Var.K3();
                if (aVarK3.f262456d == null) {
                    aVarK3.f262456d = (TextView) aVarK3.f262453a.findViewById(R.id.sr7);
                }
                aVarK3.f262456d.setVisibility(0);
                hl.a aVarK32 = n0Var.K3();
                if (aVarK32.f262457e == null) {
                    aVarK32.f262457e = (NestedScrollView) aVarK32.f262453a.findViewById(R.id.sr6);
                }
                aVarK32.f262457e.setVisibility(0);
                ArrayList arrayList2 = new ArrayList();
                WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.feature.openmsg.uic.OpenMsgDeviceUIC$onCreate$1$1$deviceAdapter$1
                    @Override // c75.s
                    public c75.r getItemConvert(int type) throws Throwable {
                        r60.e eVar;
                        if (type != 1) {
                            if (type == 2) {
                                return new f0(n0Var);
                            }
                            if (type == 3) {
                                return new i0(n0Var);
                            }
                            throw new Throwable("not support");
                        }
                        n0 n0Var2 = n0Var;
                        r60.j jVar = n0Var2.f63417g;
                        if (jVar != null) {
                            if (jVar.f342743c == null) {
                                jVar.f342743c = new r60.h(jVar);
                            }
                            eVar = jVar.f342743c;
                            kotlin.jvm.internal.o.d(eVar);
                        } else {
                            eVar = null;
                        }
                        return new d0(n0Var2, eVar);
                    }
                }, arrayList2, false);
                hl.a aVarK33 = n0Var.K3();
                if (aVarK33.f262459g == null) {
                    aVarK33.f262459g = (WxRecyclerView) aVarK33.f262453a.findViewById(R.id.sr5);
                }
                aVarK33.f262459g.setAdapter(wxRecyclerAdapter);
                hl.a aVarK34 = n0Var.K3();
                if (aVarK34.f262459g == null) {
                    aVarK34.f262459g = (WxRecyclerView) aVarK34.f262453a.findViewById(R.id.sr5);
                }
                aVarK34.f262459g.setLayoutManager(new LinearLayoutManager(n0Var.getContext(), 0, false));
                ExDeviceGetNetworkDeviceInfoEvent exDeviceGetNetworkDeviceInfoEvent = new ExDeviceGetNetworkDeviceInfoEvent();
                long j17 = state.f379219g;
                z5 z5Var = exDeviceGetNetworkDeviceInfoEvent.f51485g;
                z5Var.f214704a = j17;
                z5Var.f214708e = state.f379221i;
                exDeviceGetNetworkDeviceInfoEvent.e();
                a6 a6Var = exDeviceGetNetworkDeviceInfoEvent.f51486h;
                if (a6Var.f212284c) {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    List list = a6Var.f212282a;
                    if (list != null) {
                        ArrayList arrayList6 = (ArrayList) list;
                        int size = arrayList6.size();
                        for (int i16 = 0; i16 < size; i16++) {
                            NetworkDeviceInfo networkDeviceInfo = new NetworkDeviceInfo();
                            Object obj2 = arrayList6.get(i16);
                            kotlin.jvm.internal.o.d(obj2);
                            networkDeviceInfo.f62744e = (String) ((Map) obj2).get("deviceType");
                            Object obj3 = arrayList6.get(i16);
                            kotlin.jvm.internal.o.d(obj3);
                            networkDeviceInfo.f62743d = (String) ((Map) obj3).get("deviceID");
                            Object obj4 = arrayList6.get(i16);
                            kotlin.jvm.internal.o.d(obj4);
                            networkDeviceInfo.f62745f = (String) ((Map) obj4).get("displayName");
                            Object obj5 = arrayList6.get(i16);
                            kotlin.jvm.internal.o.d(obj5);
                            networkDeviceInfo.f62746g = (String) ((Map) obj5).get("iconUrl");
                            Object obj6 = arrayList6.get(i16);
                            kotlin.jvm.internal.o.d(obj6);
                            networkDeviceInfo.f62747h = (String) ((Map) obj6).get("ability");
                            Object obj7 = arrayList6.get(i16);
                            kotlin.jvm.internal.o.d(obj7);
                            networkDeviceInfo.f62748i = (String) ((Map) obj7).get("abilityInf");
                            networkDeviceInfo.f62749m = "send_data_idle";
                            if (n0.I3(n0Var, cVar.f352132b, networkDeviceInfo)) {
                                arrayList5.add(networkDeviceInfo);
                            }
                        }
                    }
                    String string = a3.f181960a.getString(R.string.o1y);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    if (a6Var.f212283b != null) {
                        m2.j("MicroMsg.OpenMsgDeviceUIC", "iotDeviceInfo size =" + ((ArrayList) a6Var.f212283b).size(), null);
                        List list2 = a6Var.f212283b;
                        kotlin.jvm.internal.o.e(list2, "null cannot be cast to non-null type kotlin.collections.List<com.tencent.mm.protocal.protobuf.MMIotDeviceInfo>");
                        Iterator it = ((ArrayList) list2).iterator();
                        while (it.hasNext()) {
                            q44 q44Var = (q44) it.next();
                            NetworkDeviceInfo networkDeviceInfo2 = new NetworkDeviceInfo();
                            networkDeviceInfo2.f62743d = q44Var.f407998e;
                            networkDeviceInfo2.f62752p = q44Var.f407997d;
                            networkDeviceInfo2.f62745f = q44Var.f407999f;
                            networkDeviceInfo2.f62746g = q44Var.f408000g;
                            networkDeviceInfo2.f62753q = q44Var.f408001h;
                            networkDeviceInfo2.f62751o = true;
                            if (n0.I3(n0Var, cVar.f352132b, networkDeviceInfo2)) {
                                int i17 = networkDeviceInfo2.f62752p;
                                if (i17 == 1) {
                                    arrayList3.add(networkDeviceInfo2);
                                } else if (i17 == 2) {
                                    networkDeviceInfo2.f62745f += ' ' + string;
                                    arrayList4.add(networkDeviceInfo2);
                                }
                            }
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        NetworkDeviceInfo networkDeviceInfo3 = new NetworkDeviceInfo();
                        networkDeviceInfo3.f62751o = true;
                        networkDeviceInfo3.f62743d = n0.f63413i;
                        networkDeviceInfo3.f62745f = n0Var.getString(R.string.c47);
                        arrayList3.add(networkDeviceInfo3);
                    }
                    Iterator it5 = arrayList3.iterator();
                    int i18 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            arrayList = arrayList4;
                            break;
                        }
                        NetworkDeviceInfo networkDeviceInfo4 = (NetworkDeviceInfo) it5.next();
                        kotlin.jvm.internal.o.d(networkDeviceInfo4);
                        arrayList = arrayList4;
                        arrayList2.add(new e0(n0Var, networkDeviceInfo4, false, 2, null));
                        i18++;
                        if (i18 >= 6) {
                            break;
                        }
                        arrayList4 = arrayList;
                    }
                    if (arrayList3.size() > 6) {
                        arrayList2.add(new j0(n0Var, false, 1, null));
                    }
                    if (arrayList3.size() > 0 && arrayList.size() > 0) {
                        arrayList2.add(new g0(n0Var));
                    }
                    Iterator it6 = arrayList.iterator();
                    int i19 = 0;
                    while (it6.hasNext()) {
                        NetworkDeviceInfo networkDeviceInfo5 = (NetworkDeviceInfo) it6.next();
                        kotlin.jvm.internal.o.d(networkDeviceInfo5);
                        arrayList2.add(new e0(n0Var, networkDeviceInfo5, false, 2, null));
                        i19++;
                        if (i19 >= 6) {
                            break;
                        }
                    }
                    if (n0Var.f63417g == null && (m4Var = (m4) bv4.n0.c(m4.class)) != null) {
                        n0Var.f63417g = new r60.j(((ra1.p) m4Var).ya(state.f379225p, state.f379223n, null, state.f379224o), arrayList2.size());
                    }
                    if (arrayList.size() > 6) {
                        arrayList2.add(new j0(n0Var, false, 1, null));
                    }
                    wxRecyclerAdapter.notifyDataSetChanged();
                }
            } else {
                hl.a aVarK35 = n0Var.K3();
                if (aVarK35.f262456d == null) {
                    aVarK35.f262456d = (TextView) aVarK35.f262453a.findViewById(R.id.sr7);
                }
                aVarK35.f262456d.setVisibility(8);
                hl.a aVarK36 = n0Var.K3();
                if (aVarK36.f262457e == null) {
                    aVarK36.f262457e = (NestedScrollView) aVarK36.f262453a.findViewById(R.id.sr6);
                }
                aVarK36.f262457e.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}

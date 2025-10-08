package u60;

import android.content.Context;
import android.content.Intent;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceGetNetworkDeviceInfoEvent;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.nb;
import dl.a6;
import dl.d6;
import dl.e6;
import dl.z5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import sn0.g0;
import wq4.q44;

@cv4.b
/* loaded from: classes6.dex */
public final class i extends w implements jz.m {

    /* renamed from: d, reason: collision with root package name */
    public final String f370193d = "MicroMsg.GetOpenDeviceInfoService";

    public ArrayList aa(long j16, String str) {
        ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
        d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
        d6Var.f212577a = j16;
        d6Var.f212578b = str;
        d6Var.f212580d = -1;
        exDeviceHaveBindNetworkDeviceEvent.e();
        i8 i8VarK = g0.U0.k(str, j16);
        StringBuilder sb6 = new StringBuilder("haveDeviceEvent result.isOk:");
        e6 e6Var = exDeviceHaveBindNetworkDeviceEvent.f51490h;
        sb6.append(e6Var.f212685a);
        String string = sb6.toString();
        String str2 = this.f370193d;
        m2.j(str2, string, null);
        if (e6Var.f212685a) {
            ExDeviceGetNetworkDeviceInfoEvent exDeviceGetNetworkDeviceInfoEvent = new ExDeviceGetNetworkDeviceInfoEvent();
            z5 z5Var = exDeviceGetNetworkDeviceInfoEvent.f51485g;
            z5Var.f214704a = j16;
            z5Var.f214708e = str;
            exDeviceGetNetworkDeviceInfoEvent.e();
            a6 a6Var = exDeviceGetNetworkDeviceInfoEvent.f51486h;
            if (a6Var.f212284c) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                List list = a6Var.f212282a;
                if (list != null) {
                    kotlin.jvm.internal.o.e(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>?>");
                    ArrayList arrayList4 = (ArrayList) list;
                    int size = arrayList4.size();
                    for (int i16 = 0; i16 < size; i16++) {
                        NetworkDeviceInfo networkDeviceInfo = new NetworkDeviceInfo();
                        Object obj = arrayList4.get(i16);
                        kotlin.jvm.internal.o.d(obj);
                        networkDeviceInfo.f62744e = (String) ((Map) obj).get("deviceType");
                        Object obj2 = arrayList4.get(i16);
                        kotlin.jvm.internal.o.d(obj2);
                        networkDeviceInfo.f62743d = (String) ((Map) obj2).get("deviceID");
                        Object obj3 = arrayList4.get(i16);
                        kotlin.jvm.internal.o.d(obj3);
                        networkDeviceInfo.f62745f = (String) ((Map) obj3).get("displayName");
                        Object obj4 = arrayList4.get(i16);
                        kotlin.jvm.internal.o.d(obj4);
                        networkDeviceInfo.f62746g = (String) ((Map) obj4).get("iconUrl");
                        Object obj5 = arrayList4.get(i16);
                        kotlin.jvm.internal.o.d(obj5);
                        networkDeviceInfo.f62747h = (String) ((Map) obj5).get("ability");
                        Object obj6 = arrayList4.get(i16);
                        kotlin.jvm.internal.o.d(obj6);
                        networkDeviceInfo.f62748i = (String) ((Map) obj6).get("abilityInf");
                        networkDeviceInfo.f62749m = "send_data_idle";
                        if (da(i8VarK, networkDeviceInfo)) {
                            arrayList3.add(networkDeviceInfo);
                        }
                    }
                }
                String string2 = a3.f181960a.getString(R.string.o1y);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                if (a6Var.f212283b != null) {
                    m2.j(str2, "iotDeviceInfo size =" + ((ArrayList) a6Var.f212283b).size(), null);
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
                        if (da(i8VarK, networkDeviceInfo2)) {
                            int i17 = networkDeviceInfo2.f62752p;
                            if (i17 == 1) {
                                arrayList.add(networkDeviceInfo2);
                            } else if (i17 == 2) {
                                networkDeviceInfo2.f62745f += ' ' + string2;
                                arrayList2.add(networkDeviceInfo2);
                            }
                        }
                    }
                }
                arrayList.addAll(arrayList2);
                arrayList.addAll(arrayList3);
                return arrayList;
            }
        }
        m2.j(str2, "get no device", null);
        return new ArrayList();
    }

    public final boolean da(i8 i8Var, NetworkDeviceInfo networkDeviceInfo) {
        LinkedList linkedList;
        if (i8Var == null) {
            return false;
        }
        String str = networkDeviceInfo.f62747h;
        boolean z16 = networkDeviceInfo.f62751o;
        if ((z16 || str != null) && !(z16 && ((linkedList = networkDeviceInfo.f62753q) == null || linkedList.isEmpty()))) {
            return nb.f189799a.b(i8Var.getType(), i8Var, i8Var.j(), networkDeviceInfo);
        }
        return false;
    }

    public void fa(Context context, long j16, String str, NetworkDeviceInfo networkDeviceInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        if (networkDeviceInfo == null) {
            m2.s(this.f370193d, "deviceInfo is null, " + j16 + ", " + str, null);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.ui.chatting.ChattingSendDataToDeviceForOpenMsgUI");
        intent.putExtra("Retr_Msg_Id", j16);
        intent.putExtra("Retr_MsgTalker", str);
        intent.addFlags(268435456);
        intent.putExtra("NetworkDeviceInfo", networkDeviceInfo);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/openmsg/service/GetOpenDeviceInfoService", "openDevice", "(Landroid/content/Context;JLjava/lang/String;Lcom/tencent/mm/feature/exdevice/NetworkDeviceInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/openmsg/service/GetOpenDeviceInfoService", "openDevice", "(Landroid/content/Context;JLjava/lang/String;Lcom/tencent/mm/feature/exdevice/NetworkDeviceInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}

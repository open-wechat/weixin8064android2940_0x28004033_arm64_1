package px2;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes6.dex */
public final class i2 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j2 f331728a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(Looper looper, j2 j2Var) {
        super(looper);
        this.f331728a = j2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = msg.what;
        j2 j2Var = this.f331728a;
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            m2.j("HandOff.StatusManager", "handle retry message", null);
            j2Var.g();
            return;
        }
        m2.j("HandOff.StatusManager", "handle commit message", null);
        j2Var.getClass();
        try {
            String strK = vn.w0.k();
            String strC = w4.c(a3.f181960a);
            Collection collection = j2Var.f331743s;
            j2Var.f331743s = null;
            ConcurrentLinkedQueue concurrentLinkedQueue = j2Var.f331732e;
            if (collection != null) {
                nx2.k kVar = new nx2.k(4, collection, 0L, 4, null);
                kotlin.jvm.internal.o.d(strC);
                String strA = kVar.a(strK, strC, 1000);
                if (strA.length() > 0) {
                    concurrentLinkedQueue.add(strA);
                    j2Var.f();
                }
            }
            String string = "";
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry entry : ((LinkedHashMap) j2Var.f331741q).entrySet()) {
                String str = (String) entry.getKey();
                boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
                Map map = j2Var.f331739o;
                Map map2 = j2Var.f331738n;
                if (zBooleanValue) {
                    boolean zContainsKey = map2.containsKey(str);
                    Map map3 = j2Var.f331742r;
                    if (zContainsKey) {
                        Object obj = ((LinkedHashMap) map2).get(str);
                        kotlin.jvm.internal.o.d(obj);
                        Object obj2 = ((LinkedHashMap) map3).get(str);
                        kotlin.jvm.internal.o.d(obj2);
                        ((HandOff) obj).setId((String) obj2);
                        arrayList2.add(obj);
                    } else if (map.containsKey(str)) {
                        Object obj3 = ((LinkedHashMap) map).get(str);
                        kotlin.jvm.internal.o.d(obj3);
                        Object obj4 = ((LinkedHashMap) map3).get(str);
                        kotlin.jvm.internal.o.d(obj4);
                        ((HandOff) obj3).setId((String) obj4);
                        arrayList2.add(obj3);
                    } else {
                        Map map4 = j2Var.f331740p;
                        if (map4.containsKey(str)) {
                            Object obj5 = ((LinkedHashMap) map4).get(str);
                            kotlin.jvm.internal.o.d(obj5);
                            Object obj6 = ((LinkedHashMap) map3).get(str);
                            kotlin.jvm.internal.o.d(obj6);
                            ((HandOff) obj5).setId((String) obj6);
                            arrayList3.add(obj5);
                        }
                    }
                } else if (map2.containsKey(str)) {
                    Object obj7 = ((LinkedHashMap) map2).get(str);
                    kotlin.jvm.internal.o.d(obj7);
                    arrayList.add(obj7);
                } else if (map.containsKey(str)) {
                    Object obj8 = ((LinkedHashMap) map).get(str);
                    kotlin.jvm.internal.o.d(obj8);
                    arrayList.add(obj8);
                }
            }
            if (!arrayList3.isEmpty()) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append("");
                nx2.k kVar2 = new nx2.k(2, arrayList3, 0L, 4, null);
                kotlin.jvm.internal.o.d(strC);
                sb6.append(kVar2.a(strK, strC, 1000));
                string = sb6.toString();
            }
            if (!arrayList2.isEmpty()) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(string);
                nx2.k kVar3 = new nx2.k(3, arrayList2, 0L, 4, null);
                kotlin.jvm.internal.o.d(strC);
                sb7.append(kVar3.a(strK, strC, 1000));
                string = sb7.toString();
            }
            if (!arrayList.isEmpty()) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(string);
                nx2.k kVar4 = new nx2.k(1, arrayList, 0L, 4, null);
                kotlin.jvm.internal.o.d(strC);
                sb8.append(kVar4.a(strK, strC, 1000));
                string = sb8.toString();
            }
            if (string.length() > 0) {
                concurrentLinkedQueue.add(string);
                j2Var.f();
            }
            j2Var.c();
        } catch (Exception e16) {
            m2.e("HandOff.StatusManager", "commit fail:", e16);
        }
    }
}

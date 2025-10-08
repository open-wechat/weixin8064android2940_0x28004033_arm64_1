package fk2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import org.json.JSONException;
import t42.j7;
import wq4.u06;
import wq4.xo5;
import wq4.zc2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f230704d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(a4 a4Var) {
        super(0);
        this.f230704d = a4Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        h hVar;
        xo5 xo5VarJ3;
        FinderObject feedObject;
        zd2 object_extend;
        zc2 zc2Var;
        LinkedList linkedList = new LinkedList();
        a4 a4Var = this.f230704d;
        Iterator it = a4Var.A.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            hVar = a4Var.f230207w;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            u06 u06VarM0 = a4Var.M0((d4) entry.getValue(), false);
            d4 d4Var = a4Var.f230208x;
            if (!(d4Var != null && ((Number) entry.getKey()).longValue() == d4Var.f230251a)) {
                linkedList.add(u06VarM0);
            }
            hVar.d(18054, (d4) entry.getValue());
        }
        a4Var.A = new HashMap();
        a4Var.N0();
        d4 d4Var2 = a4Var.f230208x;
        if (d4Var2 != null) {
            a4Var.J0(d4Var2, d4Var2.f230279o, true, kc.c());
            d4Var2.J(a4Var.f230522o);
            FinderItem finderItem = d4Var2.f230255c;
            if ((finderItem == null || (feedObject = finderItem.getFeedObject()) == null || (object_extend = feedObject.getObject_extend()) == null || (zc2Var = (zc2) object_extend.getCustom(4)) == null || !zc2Var.getBoolean(12)) ? false : true) {
                MMFragmentActivity activity = a4Var.f230517g;
                kotlin.jvm.internal.o.g(activity, "activity");
                j7 j7Var = (j7) d05.z.f207384a.a(activity).e(j7.class);
                long j16 = d4Var2.f230251a;
                if (j7Var == null || (xo5VarJ3 = j7Var.J3(j16)) == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSingleFeedFlowReporter", "get native ad extra info failed, feedId: " + j16 + " cache not found", null);
                } else {
                    xo5VarJ3.set(11, ph5.n0.e0(d4Var2.Q, ";", null, null, 0, null, null, 62, null));
                    d4Var2.f230278n0 = xo5VarJ3;
                }
            }
            u06 u06VarD = d4.f230249p0.d(d4Var2, a4Var.f230518h);
            linkedList.add(u06VarD);
            a4Var.K0(d4Var2, u06VarD, false);
        }
        a4Var.f230208x = null;
        j3.f230384c = null;
        if (!linkedList.isEmpty()) {
            a4Var.f230205u.addAll(linkedList);
            a4Var.A0();
        }
        a4Var.f230210z = new HashSet();
        if (!hVar.b(0)) {
            StringBuilder sb6 = new StringBuilder();
            ConcurrentHashMap concurrentHashMap = hVar.f230345b;
            for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                int iIntValue = ((Number) entry2.getKey()).intValue();
                int size = ((List) entry2.getValue()).size();
                Iterable iterable = (Iterable) entry2.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (((g) obj).f230328b) {
                        arrayList.add(obj);
                    }
                }
                int size2 = arrayList.size();
                int i16 = size - size2;
                String str = "logId:" + iIntValue + " -- allocateCount:" + size + " releasedCount:" + size2 + " unReleaseCount:" + i16;
                if (i16 > 0) {
                    Iterable iterable2 = (Iterable) entry2.getValue();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : iterable2) {
                        if (!((g) obj2).f230328b) {
                            arrayList2.add(obj2);
                        }
                    }
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        com.tencent.mm.sdk.platformtools.m2.s("FeedReportWatcher", "not released logId:" + iIntValue + " -- " + ((g) it5.next()).f230329c, null);
                    }
                }
                sb6.append(str + '\n');
            }
            com.tencent.mm.sdk.platformtools.m2.j("FeedReportWatcher", hVar.a(hVar) + " calc result:\n" + ((Object) sb6), null);
            concurrentHashMap.clear();
        }
        return oh5.f0.f319900a;
    }
}

package fk2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.u06;

/* loaded from: classes2.dex */
public class r4 extends o0 {

    /* renamed from: u, reason: collision with root package name */
    public final HashMap f230590u;

    /* renamed from: v, reason: collision with root package name */
    public HashMap f230591v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(MMFragmentActivity activity, al2 contextObj) {
        super(activity, contextObj);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f230590u = new HashMap();
        this.f230591v = new HashMap();
    }

    public t4 B0(h42.x event, h42.q data) {
        FinderItem feedObject;
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        sf2.j5 j5Var = data.f258958a;
        long itemId = j5Var.getItemId();
        long j16 = event.f258917b;
        if (j5Var instanceof BaseFinderFeed) {
            kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
            feedObject = ((BaseFinderFeed) j5Var).getFeedObject();
        } else {
            feedObject = null;
        }
        return new t4(itemId, j16, feedObject);
    }

    public JSONObject C0(t4 record) {
        kotlin.jvm.internal.o.g(record, "record");
        return record.f230649g;
    }

    public void D0(String invokeSource) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        ah0.v.N("FinderReporterThread", new q4(this, invokeSource));
    }

    public final u06 E0(t4 t4Var, boolean z16) {
        if (t4Var.f230650h == 0) {
            t4Var.f230650h = kc.c();
        }
        u06 u06VarA = t4.f230642i.a(t4Var, z16);
        if (t4Var.f230645c != null) {
            o0.f230513q.d(this.f230518h, t4Var, C0(t4Var), false);
        }
        return u06VarA;
    }

    @Override // fk2.o0, h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return event instanceof h42.x;
    }

    @Override // fk2.o0, h42.d
    public void n0(h42.a event) throws JSONException {
        List<h42.q> list;
        kotlin.jvm.internal.o.g(event, "event");
        if (event instanceof h42.x) {
            h42.x xVar = (h42.x) event;
            if (xVar.f258986e == xVar.f258988g && xVar.f258989h == xVar.f258987f) {
                return;
            }
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            hashSet.addAll(this.f230591v.keySet());
            List<h42.q> list2 = xVar.f258991j;
            if (list2 != null) {
                for (h42.q qVar : list2) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTwoFeedFlowReporter", "visibleItemToInvisible visibleFeedList commentScene:" + this.f230518h.getInteger(5) + " feedId:" + ah0.v.t(qVar.f258958a.getItemId()), null);
                    sf2.j5 j5Var = qVar.f258958a;
                    hashSet.add(Long.valueOf(j5Var.getItemId()));
                    hashSet2.add(Long.valueOf(j5Var.getItemId()));
                }
            }
            List list3 = xVar.f258990i;
            if (list3 != null) {
                ArrayList<h42.q> arrayList = new ArrayList();
                for (Object obj : list3) {
                    if (!hashSet.contains(Long.valueOf(((h42.q) obj).f258958a.getItemId()))) {
                        arrayList.add(obj);
                    }
                }
                for (h42.q qVar2 : arrayList) {
                    t4 t4VarB0 = B0(xVar, qVar2);
                    t4VarB0.f230647e = qVar2.f258959b;
                    t4VarB0.f230648f = qVar2.f258960c;
                    E0(t4VarB0, true);
                }
            }
            for (Map.Entry entry : this.f230591v.entrySet()) {
                if (!hashSet2.contains(entry.getKey())) {
                    E0((t4) entry.getValue(), false);
                }
            }
            HashMap map = new HashMap();
            if (this.f230523p && (list = xVar.f258991j) != null) {
                for (h42.q qVar3 : list) {
                    t4 t4Var = (t4) this.f230591v.get(Long.valueOf(qVar3.f258958a.getItemId()));
                    sf2.j5 j5Var2 = qVar3.f258958a;
                    if (t4Var != null) {
                        map.put(Long.valueOf(j5Var2.getItemId()), t4Var);
                    } else {
                        t4 t4VarB02 = B0(xVar, qVar3);
                        if (j5Var2 instanceof BaseFinderFeed) {
                            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var2;
                            if (baseFinderFeed.getUdfKv().length() > 0) {
                                t4VarB02.f230649g = baseFinderFeed.getUdfKv();
                            }
                        }
                        t4VarB02.f230647e = qVar3.f258959b;
                        t4VarB02.f230648f = qVar3.f258960c;
                        map.put(Long.valueOf(j5Var2.getItemId()), t4VarB02);
                        if (t4VarB02.f230645c != null) {
                            o0.f230513q.d(this.f230518h, t4VarB02, C0(t4VarB02), true);
                        }
                    }
                }
            }
            this.f230591v = map;
        }
    }

    @Override // fk2.o0, h42.d
    public void o0() {
        D0("onRelease");
        super.o0();
    }

    @Override // fk2.o0
    public void x0() {
        this.f230523p = false;
        this.f230590u.putAll(this.f230591v);
        D0("onInvisible");
    }
}

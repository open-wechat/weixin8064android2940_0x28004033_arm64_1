package fk2;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileAllLayoutUIC;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.u06;

/* loaded from: classes2.dex */
public class m2 extends o0 {

    /* renamed from: u, reason: collision with root package name */
    public final HashMap f230472u;

    /* renamed from: v, reason: collision with root package name */
    public HashMap f230473v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(MMFragmentActivity activity, al2 contextObj) {
        super(activity, contextObj);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f230523p = false;
        this.f230472u = new HashMap();
        this.f230473v = new HashMap();
    }

    public final u06 B0(t4 t4Var, boolean z16) {
        if (t4Var.f230650h == 0) {
            t4Var.f230650h = kc.c();
        }
        u06 u06VarA = t4.f230642i.a(t4Var, z16);
        o0.f230513q.d(this.f230518h, t4Var, t4Var.f230649g, false);
        return u06VarA;
    }

    @Override // fk2.o0, h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return event instanceof h42.x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v8 */
    @Override // fk2.o0, h42.d
    public void n0(h42.a event) throws JSONException {
        ?? r76;
        List<h42.q> list;
        FinderItem feedObject;
        FinderItem feedObject2;
        kotlin.jvm.internal.o.g(event, "event");
        if (event instanceof h42.x) {
            h42.x xVar = (h42.x) event;
            if (xVar.f258986e == xVar.f258988g && xVar.f258989h == xVar.f258987f) {
                return;
            }
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            hashSet.addAll(this.f230473v.keySet());
            List<h42.q> list2 = xVar.f258991j;
            if (list2 != null) {
                for (h42.q qVar : list2) {
                    hashSet.add(Long.valueOf(qVar.f258958a.getItemId()));
                    hashSet2.add(Long.valueOf(qVar.f258958a.getItemId()));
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
                    long itemId = qVar2.f258958a.getItemId();
                    long j16 = event.f258917b;
                    sf2.j5 j5Var = qVar2.f258958a;
                    if (j5Var instanceof BaseFinderFeed) {
                        kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                        feedObject2 = ((BaseFinderFeed) j5Var).getFeedObject();
                    } else {
                        feedObject2 = null;
                    }
                    t4 t4Var = new t4(itemId, j16, feedObject2);
                    t4Var.f230647e = j5Var instanceof BaseFinderFeed ? ((BaseFinderFeed) j5Var).getFeedObject().getProfileTabIndex() : qVar2.f258959b;
                    t4Var.f230648f = qVar2.f258960c;
                    B0(t4Var, true);
                }
            }
            Iterator it = this.f230473v.entrySet().iterator();
            while (true) {
                r76 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet2.contains(entry.getKey())) {
                    B0((t4) entry.getValue(), false);
                }
            }
            HashMap map = new HashMap();
            if (this.f230523p && (list = xVar.f258991j) != null) {
                for (h42.q qVar3 : list) {
                    t4 t4Var2 = (t4) this.f230473v.get(Long.valueOf(qVar3.f258958a.getItemId()));
                    sf2.j5 j5Var2 = qVar3.f258958a;
                    if (t4Var2 != null) {
                        map.put(Long.valueOf(j5Var2.getItemId()), t4Var2);
                    } else {
                        long itemId2 = j5Var2.getItemId();
                        long j17 = event.f258917b;
                        if (j5Var2 instanceof BaseFinderFeed) {
                            kotlin.jvm.internal.o.e(j5Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                            feedObject = ((BaseFinderFeed) j5Var2).getFeedObject();
                        } else {
                            feedObject = null;
                        }
                        t4 t4Var3 = new t4(itemId2, j17, feedObject);
                        boolean z16 = j5Var2 instanceof BaseFinderFeed;
                        int profileTabIndex = z16 ? ((BaseFinderFeed) j5Var2).getFeedObject().getProfileTabIndex() : qVar3.f258959b;
                        if (z16) {
                            MMFragmentActivity activity = this.f230517g;
                            kotlin.jvm.internal.o.g(activity, "activity");
                            int i16 = (activity.getIntent().getIntExtra("key_click_avatar_type", r76) == 1 || activity.getIntent().getIntExtra("key_enter_profile_type", r76) == 11) ? 1 : activity.getIntent().getBooleanExtra("key_is_from_slide", r76) ? 2 : 3;
                            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var2;
                            JSONObject jSONObjectJ1 = baseFinderFeed.J1();
                            com.tencent.mm.plugin.finder.profile.uic.k0 k0Var = FinderProfileAllLayoutUIC.f116492v;
                            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                            kotlin.jvm.internal.o.f(context, "getContext(...)");
                            jSONObjectJ1.put("tab_seat", k0Var.a(context, baseFinderFeed.getFeedObject().getProfileTabScene()));
                            jSONObjectJ1.put("enter_profile_method", i16);
                            t4Var3.f230649g = jSONObjectJ1;
                        }
                        t4Var3.f230647e = profileTabIndex;
                        t4Var3.f230648f = qVar3.f258960c;
                        map.put(Long.valueOf(j5Var2.getItemId()), t4Var3);
                        o0.f230513q.d(this.f230518h, t4Var3, t4Var3.f230649g, true);
                    }
                    r76 = 0;
                }
            }
            this.f230473v = map;
        }
    }

    @Override // fk2.o0, h42.d
    public void o0() {
        ah0.v.N("FinderReporterThread", new l2(this, "onRelease"));
        super.o0();
    }

    @Override // fk2.o0
    public void x0() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileAllFeedFlowReporter", "onInvisible visible=" + this.f230523p, null);
        if (this.f230523p) {
            this.f230523p = false;
            this.f230472u.putAll(this.f230473v);
            ah0.v.N("FinderReporterThread", new l2(this, "onInvisible"));
        }
    }

    @Override // fk2.o0
    public void z0() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileAllFeedFlowReporter", "onVisible visible=" + this.f230523p, null);
        if (this.f230523p) {
            return;
        }
        this.f230523p = true;
    }
}

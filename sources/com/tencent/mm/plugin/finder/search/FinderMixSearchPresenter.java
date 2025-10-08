package com.tencent.mm.plugin.finder.search;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.autogen.events.FeedContactChangeEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.search.ui.FinderMixSearchFeedFragment;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.shadow.dynamic.host.FailedException;
import com.tencent.tavkit.component.TAVPlayer;
import dz0.na;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.al2;
import wq4.bj1;
import wq4.jp1;
import wq4.mx3;
import wq4.ox0;
import wq4.zg0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/search/FinderMixSearchPresenter;", "Lcom/tencent/mm/plugin/finder/search/j3;", "com/tencent/mm/plugin/finder/search/v2", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMixSearchPresenter implements j3 {

    /* renamed from: d */
    public final String f118126d;

    /* renamed from: e */
    public String f118127e;

    /* renamed from: f */
    public final MMActivity f118128f;

    /* renamed from: g */
    public String f118129g;

    /* renamed from: h */
    public int f118130h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f118131i;

    /* renamed from: m */
    public final ArrayList f118132m;

    /* renamed from: n */
    public final Map f118133n;

    /* renamed from: o */
    public int f118134o;

    /* renamed from: p */
    public final HashMap f118135p;

    /* renamed from: q */
    public String f118136q;

    /* renamed from: r */
    public final int f118137r;

    /* renamed from: s */
    public int f118138s;

    /* renamed from: t */
    public final HashMap f118139t;

    /* renamed from: u */
    public String f118140u;

    /* renamed from: v */
    public k3 f118141v;

    /* renamed from: w */
    public final FinderMixSearchPresenter$contactChangelistener$1 f118142w;

    public FinderMixSearchPresenter(MMActivity context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f118126d = "Finder.FinderMixSearchPresenter";
        this.f118127e = "";
        this.f118132m = new ArrayList();
        this.f118133n = new LinkedHashMap();
        this.f118134o = 1;
        this.f118135p = new HashMap();
        this.f118136q = "";
        this.f118139t = new HashMap();
        this.f118140u = "";
        this.f118142w = new IListener<FeedContactChangeEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.finder.search.FinderMixSearchPresenter$contactChangelistener$1
            public FinderMixSearchPresenter$contactChangelistener$1(com.tencent.mm.app.b0 b0Var) {
                super(b0Var);
                this.__eventId = 797560056;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedContactChangeEvent event = (FeedContactChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.T(0L, new w2(event, this.f118143d));
                return false;
            }
        };
        this.f118128f = context;
        this.f118137r = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.lang.String r55, int r56, int r57, java.util.List r58, int r59) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.search.FinderMixSearchPresenter.c(java.lang.String, int, int, java.util.List, int):void");
    }

    public boolean e() {
        Collection collectionValues = ((LinkedHashMap) this.f118133n).values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((pk2.a) it.next()).f327985c.size() > 0) {
                return true;
            }
        }
        return false;
    }

    public void f(BaseFinderFeed feed, Intent intent, List feedList) {
        MMActivity mMActivity;
        int i16;
        Class cls;
        bj1 bj1Var;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(feedList, "feedList");
        ox0 ox0Var = new ox0();
        ox0Var.set(6, this.f118127e);
        ox0Var.set(0, this.f118129g);
        ox0Var.set(1, Integer.valueOf(this.f118130h));
        ox0Var.set(2, 1);
        ox0Var.set(4, this.f118131i);
        ArrayList arrayList = new ArrayList(ph5.d0.q(feedList, 10));
        Iterator it = feedList.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(ox0Var.getList(3).add(((BaseFinderFeed) it.next()).getFeedObject().getFeedObject())));
        }
        Iterator it5 = ox0Var.getList(3).iterator();
        int i17 = 0;
        while (true) {
            boolean zHasNext = it5.hasNext();
            MMActivity context = this.f118128f;
            if (!zHasNext) {
                mMActivity = context;
                i16 = 5;
                cls = jz.class;
                break;
            }
            int i18 = i17 + 1;
            FinderObject finderObject = (FinderObject) it5.next();
            if (feed.getFeedObject().getFeedObject().getId() == finderObject.getId()) {
                ox0Var.set(5, Integer.valueOf(i17));
                int i19 = this.f118134o;
                String strSa = ((fk2.f3) bv4.n0.c(fk2.f3.class)).sa(finderObject.getId());
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                fk2.f3 f3Var = (fk2.f3) mVarC;
                String str = this.f118127e;
                String str2 = this.f118129g;
                String str3 = ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d;
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
                mMActivity = context;
                cls = jz.class;
                fk2.f3.mc(f3Var, str, str2, 3, 3, strSa, i17, 4, 1, str3, 2, i19, jzVar != null ? jzVar.J3() : null, null, 0, 12288, null);
                i16 = 5;
            } else {
                i17 = i18;
            }
        }
        if (x8.D0(feed.getFeedObject().getFeedObject().getUsername(), np2.c.e(mMActivity))) {
            bv4.m mVarC2 = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            na naVar = (na) mVarC2;
            MMActivity mMActivity2 = this.f118128f;
            long id6 = feed.getFeedObject().getFeedObject().getId();
            String objectNonceId = feed.getFeedObject().getFeedObject().getObjectNonceId();
            String str4 = objectNonceId == null ? "" : objectNonceId;
            jp1 liveInfo = feed.getFeedObject().getFeedObject().getLiveInfo();
            if (liveInfo == null) {
                liveInfo = new jp1();
            }
            na.n4(naVar, mMActivity2, id6, str4, liveInfo, null, null, null, null, feed.c0(), null, null, 1776, null);
            return;
        }
        MMActivity activity = mMActivity;
        kotlin.jvm.internal.o.g(activity, "activity");
        int i26 = ((jz) d05.z.f207384a.a(activity).a(cls)).f126830m;
        nz.q qVar = (nz.q) bv4.n0.c(nz.q.class);
        yc2.m1 m1Var = yc2.m1.f434097d;
        ((mz.m) qVar).getClass();
        ex1.a.f("temp_4");
        jp1 liveInfo2 = feed.getFeedObject().getFeedObject().getLiveInfo();
        intent.putExtra("KEY_ENTER_LIVE_PARAM_VR_LIVE_TYPE", liveInfo2 != null ? liveInfo2.getInteger(42) : 0);
        jp1 liveInfo3 = feed.getFeedObject().getFeedObject().getLiveInfo();
        if (liveInfo3 != null && (bj1Var = (bj1) liveInfo3.getCustom(45)) != null) {
            intent.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_INFO", bj1Var.toByteArray());
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(feed.getFeedObject().getFeedObject());
        zg0 zg0Var = new zg0();
        zg0Var.set(0, "");
        zg0Var.set(1, "");
        zg0Var.set(2, Boolean.FALSE);
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(i16, 1);
        mx3 mx3Var = new mx3();
        mx3Var.set(1, Integer.valueOf(i26));
        mx3Var.set(i16, feed.getFeedObject().getFeedObject());
        zg0Var.set(6, mx3Var);
        ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ma(this.f118128f, intent, arrayList2, 0, zg0Var, null);
    }

    public final void i(List list, int i16, di5.l lVar) {
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(FinderItem.Companion.a((FinderObject) it.next(), 16));
            if (!baseFinderFeedP.getFeedObject().getMediaList().isEmpty()) {
                lVar.invoke(baseFinderFeedP);
            }
            if (baseFinderFeedP instanceof sf2.f1) {
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((fk2.f3) mVarC).pe(baseFinderFeedP.getItemId(), i16, baseFinderFeedP.c0(), (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? null : null);
            }
            arrayList.add(oh5.f0.f319900a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:394:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x090e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(int r51, int r52, zo.p0 r53, wq4.dm2 r54) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2461
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.search.FinderMixSearchPresenter.k(int, int, zo.p0, wq4.dm2):void");
    }

    public void n(BaseFinderFeed finderFeedObj, List feedList, int i16, View view) throws JSONException {
        MMActivity mMActivity;
        kotlin.jvm.internal.o.g(finderFeedObj, "finderFeedObj");
        kotlin.jvm.internal.o.g(feedList, "feedList");
        kotlin.jvm.internal.o.g(view, "view");
        ox0 ox0Var = new ox0();
        ox0Var.set(6, this.f118127e);
        int i17 = 0;
        ox0Var.set(0, this.f118129g);
        ox0Var.set(1, Integer.valueOf(this.f118130h));
        ox0Var.set(2, 1);
        ox0Var.set(4, this.f118131i);
        ArrayList arrayList = new ArrayList(ph5.d0.q(feedList, 10));
        Iterator it = feedList.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(ox0Var.getList(3).add(((BaseFinderFeed) it.next()).getFeedObject().getFeedObject())));
        }
        Iterator it5 = ox0Var.getList(3).iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            MMActivity context = this.f118128f;
            if (!zHasNext) {
                mMActivity = context;
                break;
            }
            int i18 = i17 + 1;
            FinderObject finderObject = (FinderObject) it5.next();
            if (finderFeedObj.getFeedObject().getFeedObject().getId() == finderObject.getId()) {
                ox0Var.set(5, Integer.valueOf(i17));
                int i19 = this.f118134o;
                String strSa = ((fk2.f3) bv4.n0.c(fk2.f3.class)).sa(finderObject.getId());
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                String str = this.f118127e;
                String str2 = this.f118129g;
                String str3 = ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d;
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
                f3Var.lc(str, str2, 0, 2, strSa, i17, 1, 1, str3, 2, i19, jzVar != null ? jzVar.J3() : null);
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                fk2.f3 f3Var2 = (fk2.f3) mVarC;
                String str4 = this.f118127e;
                String str5 = this.f118129g;
                String str6 = ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d;
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar2 = (jz) d05.z.f207384a.a(context).a(jz.class);
                fk2.f3.mc(f3Var2, str4, str5, 0, 2, strSa, i17, 1, 1, str6, 2, i19, jzVar2 != null ? jzVar2.J3() : null, null, i16, 4096, null);
                mMActivity = context;
            } else {
                i17 = i18;
            }
        }
        Intent intent = new Intent();
        String str7 = this.f118129g;
        if (str7 == null) {
            str7 = "";
        }
        intent.putExtra("KEY_SEARCH_WRORD", str7);
        jz.f126821y1.c(mMActivity, intent);
        z22.x.e(intent, view, 0L, false, false, null, 30, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Jb(mMActivity, ox0Var, intent);
    }

    public oh5.l o(int i16) {
        oh5.l lVar;
        String str;
        pk2.a aVar = (pk2.a) ((LinkedHashMap) this.f118133n).get(Integer.valueOf(i16));
        MMActivity activity = this.f118128f;
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        HashMap map = this.f118139t;
        if (i16 == -1 && this.f118138s == 1) {
            String str2 = this.f118129g;
            if (str2 != null) {
                zo.p0 p0Var = new zo.p0(str2, this.f118130h, this.f118127e, this.f118131i, this.f118137r, al2VarJ3, null, null, null, null, true, 0, FailedException.ERROR_CODE_RELOAD_LOADER_EXCEPTION, null);
                if (map.containsKey(p0Var.q())) {
                    Boolean bool = Boolean.FALSE;
                    return new oh5.l(bool, bool);
                }
                ah0.v.S(p0Var.j(), new a3(this, p0Var)).m(activity);
                map.put(p0Var.q(), p0Var);
                Boolean bool2 = Boolean.TRUE;
                return new oh5.l(bool2, bool2);
            }
            lVar = new oh5.l(Boolean.FALSE, Boolean.TRUE);
        } else if (i16 <= 0) {
            lVar = new oh5.l(Boolean.FALSE, Boolean.TRUE);
        } else {
            if ((aVar != null && aVar.f327986d == 1) && (str = this.f118129g) != null) {
                zo.p0 p0Var2 = new zo.p0(str, this.f118130h, this.f118127e, aVar.f327987e, aVar.f327988f, al2VarJ3, null, null, null, null, true, i16, TAVPlayer.VIDEO_PLAYER_HEIGHT, null);
                if (map.containsKey(p0Var2.q())) {
                    return new oh5.l(Boolean.TRUE, Boolean.FALSE);
                }
                ah0.v.S(p0Var2.j(), new b3(this, p0Var2)).m(activity);
                map.put(p0Var2.q(), p0Var2);
                Boolean bool3 = Boolean.TRUE;
                return new oh5.l(bool3, bool3);
            }
            lVar = new oh5.l(Boolean.FALSE, Boolean.TRUE);
        }
        return lVar;
    }

    @Override // gj2.a
    public void onDetach() {
        r(true);
        this.f118142w.dead();
    }

    public final void r(boolean z16) {
        if (x8.K0(this.f118127e)) {
            return;
        }
        HashMap map = this.f118135p;
        if (!map.isEmpty()) {
            fk2.k3.f230412a.a(this.f118127e, this.f118129g, 0, map, 1);
            if (z16) {
                map.clear();
            }
        }
    }

    public void s(String query, int i16, boolean z16, com.tencent.mm.protobuf.g gVar, int i17) {
        kotlin.jvm.internal.o.g(query, "query");
        ql3.f.INSTANCE.idkeyStat(1265L, 3L, 1L, false);
        r(true);
        this.f118130h = 0;
        this.f118138s = 0;
        this.f118131i = null;
        this.f118132m.clear();
        ((LinkedHashMap) this.f118133n).clear();
        this.f118129g = query;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f118127e = string;
        HashMap map = this.f118139t;
        HashMap map2 = new HashMap(map);
        map.clear();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            ((zo.p0) ((Map.Entry) it.next()).getValue()).e();
        }
        if (!x8.K0(query)) {
            int i18 = z16 ? 10 : i17;
            int i19 = this.f118130h;
            String str = this.f118127e;
            com.tencent.mm.protobuf.g gVar2 = this.f118131i;
            MMActivity activity = this.f118128f;
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            zo.p0 p0Var = new zo.p0(query, i19, str, gVar2, i18, ((jz) zVar.a(activity).a(jz.class)).J3(), gVar, null, null, null, false, 0, 3968, null);
            ah0.v.S(p0Var.j(), new c3(this, p0Var)).m(activity);
            map.put(p0Var.q(), p0Var);
            k3 k3Var = this.f118141v;
            if (k3Var != null) {
                s3 s3Var = (s3) k3Var;
                View view = s3Var.f118416q;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onStartSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onStartSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                s3Var.f118412m.setVisibility(8);
                View view2 = s3Var.f118413n;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onStartSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onStartSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                i75.c loadMoreFooter = s3Var.f118410h.getLoadMoreFooter();
                View view3 = loadMoreFooter != null ? loadMoreFooter.getView() : null;
                if (view3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onStartSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onStartSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                i75.c loadMoreFooter2 = s3Var.f118411i.getLoadMoreFooter();
                View view4 = loadMoreFooter2 != null ? loadMoreFooter2.getView() : null;
                if (view4 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onStartSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onStartSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                oh5.g gVar3 = s3Var.f118415p;
                ViewGroup.LayoutParams layoutParams = ((AppBarLayout) ((oh5.n) gVar3).getValue()).getLayoutParams();
                androidx.coordinatorlayout.widget.c cVar = layoutParams instanceof androidx.coordinatorlayout.widget.c ? (androidx.coordinatorlayout.widget.c) layoutParams : null;
                CoordinatorLayout.Behavior behavior = cVar != null ? cVar.f6681a : null;
                AppBarLayout.Behavior behavior2 = behavior instanceof AppBarLayout.Behavior ? (AppBarLayout.Behavior) behavior : null;
                if (behavior2 != null && behavior2.w() != 0) {
                    behavior2.z(0);
                    ((AppBarLayout) ((oh5.n) gVar3).getValue()).d(true, false, true);
                }
                RecyclerView recyclerView = s3Var.f118417r;
                if (recyclerView != null) {
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(recyclerView, arrayList5.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onStartSearch", "()V", "Undefined", "scrollToPosition", "(I)V");
                    recyclerView.Z0(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onStartSearch", "()V", "Undefined", "scrollToPosition", "(I)V");
                }
                RecyclerView recyclerView2 = s3Var.f118418s;
                if (recyclerView2 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(0);
                    Collections.reverse(arrayList6);
                    ie0.a.d(recyclerView2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onStartSearch", "()V", "Undefined", "scrollToPosition", "(I)V");
                    recyclerView2.Z0(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(recyclerView2, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onStartSearch", "()V", "Undefined", "scrollToPosition", "(I)V");
                }
                MMActivity activity2 = s3Var.f118406d;
                kotlin.jvm.internal.o.g(activity2, "activity");
                for (FinderHomeTabFragment finderHomeTabFragment : ((ok2.h) zVar.a(activity2).a(ok2.h.class)).M3()) {
                    FinderMixSearchFeedFragment finderMixSearchFeedFragment = finderHomeTabFragment instanceof FinderMixSearchFeedFragment ? (FinderMixSearchFeedFragment) finderHomeTabFragment : null;
                    if (finderMixSearchFeedFragment != null) {
                        i75.c loadMoreFooter3 = finderMixSearchFeedFragment.e0().getLoadMoreFooter();
                        View view5 = loadMoreFooter3 != null ? loadMoreFooter3.getView() : null;
                        if (view5 != null) {
                            ArrayList arrayList7 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList7.add(8);
                            Collections.reverse(arrayList7);
                            View view6 = view5;
                            ie0.a.d(view6, arrayList7.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment", "onStartSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view5.setVisibility(((Integer) arrayList7.get(0)).intValue());
                            ie0.a.f(view6, "com/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment", "onStartSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        RecyclerView recyclerViewD0 = finderMixSearchFeedFragment.d0();
                        ArrayList arrayList8 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList8.add(0);
                        Collections.reverse(arrayList8);
                        ie0.a.d(recyclerViewD0, arrayList8.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment", "onStartSearch", "()V", "Undefined", "scrollToPosition", "(I)V");
                        recyclerViewD0.Z0(((Integer) arrayList8.get(0)).intValue());
                        ie0.a.f(recyclerViewD0, "com/tencent/mm/plugin/finder/search/ui/FinderMixSearchFeedFragment", "onStartSearch", "()V", "Undefined", "scrollToPosition", "(I)V");
                    }
                }
            }
        }
        this.f118134o = i16;
    }
}

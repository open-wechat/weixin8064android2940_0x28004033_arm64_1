package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import nt0.kc;
import sf2.j5;
import urgen.ur_54A4.UR_720C;
import wq4.al2;
import wq4.rq0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/megavideo/topstory/flow/MegaVideoFlowLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lsf2/j5;", "com/tencent/mm/plugin/finder/megavideo/topstory/flow/u", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class MegaVideoFlowLoader extends BaseFeedLoader<j5> {

    /* renamed from: d */
    public final oh5.g f113959d;

    /* renamed from: e */
    public pj0.b f113960e;

    /* renamed from: f */
    public a1 f113961f;

    /* renamed from: g */
    public g f113962g;

    /* renamed from: h */
    public di5.a f113963h;

    /* renamed from: i */
    public h f113964i;

    /* renamed from: m */
    public d f113965m;

    /* renamed from: n */
    public final oh5.g f113966n;

    /* renamed from: o */
    public int f113967o;

    /* renamed from: p */
    public boolean f113968p;

    /* renamed from: q */
    public ra f113969q;

    /* renamed from: r */
    public int f113970r;

    /* renamed from: s */
    public com.tencent.mm.protobuf.g f113971s;

    /* renamed from: t */
    public com.tencent.mm.protobuf.g f113972t;

    public MegaVideoFlowLoader(al2 al2Var) {
        super(al2Var);
        this.f113959d = oh5.h.a(z.f114111d);
        this.f113966n = oh5.h.a(new a0(this));
        this.f113967o = 3;
    }

    public static final void b(MegaVideoFlowLoader megaVideoFlowLoader, boolean z16) {
        megaVideoFlowLoader.getClass();
        if (!megaVideoFlowLoader.d("onPreloadEnd", (we2.a1) ((oh5.n) ((to2.w0) d05.u.f207372a.e(w6.class).a(to2.w0.class)).f366394e).getValue())) {
            we2.u0.f391426a.m(megaVideoFlowLoader.getF113903f(), "requestInit preload result is null!");
            super.requestInit(z16);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.E(31240, 10021, 2);
            g gVar = megaVideoFlowLoader.f113962g;
            if (gVar != null) {
                ((ye2.w0) gVar).a(0);
                return;
            }
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.E(31240, 10020, 1);
        a1 a1Var = megaVideoFlowLoader.f113961f;
        if (a1Var != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ye2.p0 p0Var = ((ye2.r) a1Var).f435208a;
            int iLongValue = (int) (jCurrentTimeMillis - ((Number) ((oh5.n) p0Var.f435183d).getValue()).longValue());
            bf2.a aVarK = p0Var.k();
            aVarK.getClass();
            n53.w wVar = aVarK.f15055l;
            if (wVar != null) {
                UR_720C.UR_0403(((n53.x) wVar).getCppPointer(), "CgiMainFeedList", true, iLongValue, 9);
            }
        }
    }

    public final g0 c() {
        return (g0) ((oh5.n) this.f113966n).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new u(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new x(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:248:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x024f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(java.lang.String r28, we2.a1 r29) {
        /*
            Method dump skipped, instructions count: 963
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader.d(java.lang.String, we2.a1):boolean");
    }

    public final void e(String str, List list, com.tencent.mm.protobuf.g gVar, List list2, com.tencent.mm.protobuf.g gVar2) {
        int size = getDataList().size();
        g(str, gVar);
        c().a(list);
        if (list != null) {
            synchronized (list) {
                ((to2.w0) d05.u.f207372a.e(w6.class).a(to2.w0.class)).getClass();
            }
        }
        h(str, gVar2);
        synchronized (getDataList()) {
            List listD = c().d();
            kotlin.jvm.internal.o.f(listD, "<get-seeLaterDetailList>(...)");
            cf2.c cVar = (cf2.c) ph5.n0.X(listD);
            if (cVar != null) {
                AbstractCollection dataList = getDataList();
                String string = a3.f181960a.getResources().getString(R.string.lqi);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                dataList.add(new af2.d(string));
                af2.c cVar2 = (af2.c) dl2.t.f214868a.o(cVar.getFeedObject(), 11001);
                if (we2.u0.f391426a.b(cVar2)) {
                    getDataList().add(cVar2);
                }
            }
            AbstractCollection dataList2 = getDataList();
            String string2 = a3.f181960a.getResources().getString(R.string.lwb);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            dataList2.add(new af2.b(string2, new ViewGroup.MarginLayoutParams(0, a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.cn))));
            getDataList().addAll(list2);
        }
        int size2 = getDataList().size();
        we2.u0.f391426a.m(getF113903f(), str + " setCacheData, oriDataSize=" + size + ",afterDataSize=" + size2 + '!');
        ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(o30.b(FinderItem.Companion, ((af2.a) it.next()).getFeedObject().getFeedObject(), 0, 2, null));
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            cl2.k.f24702a.n((FinderItem) it5.next(), new cl2.i(7017, kc.c()));
        }
    }

    public final void f(ra raVar) {
        m2.j(getF113903f(), "reddotInfoInRequestInit " + raVar, null);
        this.f113969q = raVar;
    }

    public final void g(String source, com.tencent.mm.protobuf.g gVar) {
        kotlin.jvm.internal.o.g(source, "source");
        String f113903f = getF113903f();
        StringBuilder sb6 = new StringBuilder(oa.b.SOURCE);
        sb6.append(source);
        sb6.append(" setSeeLaterSessionBuffer ");
        sb6.append(gVar != null ? gVar.hashCode() : 0);
        m2.j(f113903f, sb6.toString(), null);
        if (gVar != null) {
            this.f113971s = gVar;
        }
    }

    public final void h(String str, com.tencent.mm.protobuf.g gVar) {
        String f113903f = getF113903f();
        StringBuilder sb6 = new StringBuilder(oa.b.SOURCE);
        sb6.append(str);
        sb6.append(" setTopStoryFlowLastBuffer ");
        sb6.append(gVar != null ? gVar.hashCode() : 0);
        m2.j(f113903f, sb6.toString(), null);
        if (gVar != null) {
            this.f113972t = gVar;
        }
    }

    public final void i(List list, List list2) {
        boolean z16;
        int iNextIndex;
        g0 g0VarC = c();
        if (list != null) {
            g0VarC.getClass();
            if (list.size() == g0VarC.d().size()) {
                List listD = g0VarC.d();
                kotlin.jvm.internal.o.f(listD, "<get-seeLaterDetailList>(...)");
                int i16 = 0;
                for (Object obj : listD) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    cf2.c cVar = (cf2.c) obj;
                    if (i16 >= list.size() || cVar.getItemId() == ((cf2.c) list.get(i16)).getItemId()) {
                        i16 = i17;
                    }
                }
                z16 = false;
            }
            z16 = true;
            break;
        }
        kotlin.jvm.internal.o.f(g0VarC.d(), "<get-seeLaterDetailList>(...)");
        if (!r0.isEmpty()) {
            z16 = true;
            break;
        }
        z16 = false;
        if (!z16) {
            m2.j(getF113903f(), "updateSeeLater same see later!", null);
            return;
        }
        DataBuffer dataList = getDataList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = dataList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof af2.a) {
                arrayList.add(next);
            }
        }
        getDataList().clear();
        List listD2 = c().d();
        synchronized (listD2) {
            listD2.clear();
        }
        e("updateSeeLater", list, null, arrayList, null);
        Iterator<T> it5 = getDataListJustForAdapter().iterator();
        int i18 = 0;
        while (true) {
            if (!it5.hasNext()) {
                i18 = -1;
                break;
            } else if (((j5) it5.next()) instanceof af2.d) {
                break;
            } else {
                i18++;
            }
        }
        if (i18 < 0) {
            i18 = 0;
        }
        DataBuffer dataListJustForAdapter = getDataListJustForAdapter();
        ListIterator<T> listIterator = dataListJustForAdapter.listIterator(dataListJustForAdapter.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (((j5) listIterator.previous()) instanceof af2.c) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        if (iNextIndex > i18) {
            getDispatcher().b(i18, (iNextIndex - i18) + 1);
        }
        if (list2 != null) {
            Iterator it6 = list2.iterator();
            while (it6.hasNext()) {
                cf2.c cVar2 = (cf2.c) it6.next();
                Iterator<T> it7 = getDataListJustForAdapter().iterator();
                int i19 = 0;
                while (true) {
                    if (!it7.hasNext()) {
                        i19 = -1;
                        break;
                    }
                    j5 j5Var = (j5) it7.next();
                    if ((j5Var instanceof af2.a) && j5Var.getItemId() == cVar2.getItemId()) {
                        break;
                    } else {
                        i19++;
                    }
                }
                if (i19 > 0) {
                    getDispatcher().c(i19, 1, 101);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
        this.f113962g = null;
        this.f113964i = null;
        f(null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        Object next;
        ArrayList arrayList = new ArrayList();
        arrayList.add(response);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/megavideo/topstory/flow/MegaVideoFlowLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", this, array);
        kotlin.jvm.internal.o.g(response, "response");
        we2.u0 u0Var = we2.u0.f391426a;
        String f113903f = getF113903f();
        StringBuilder sb6 = new StringBuilder("onFetchDone lastResp=");
        sb6.append(this.f113965m);
        sb6.append(" \n curResp=");
        boolean z16 = response instanceof d;
        com.tencent.mm.protobuf.g lastBuffer = null;
        sb6.append(z16 ? (d) response : null);
        u0Var.m(f113903f, sb6.toString());
        super.onFetchDone(response);
        d dVar = z16 ? (d) response : null;
        if (dVar != null) {
            this.f113965m = dVar;
            List list = dVar.f113990a;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((c) next).f113980a.getInteger(10) == 23) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                c cVar = (c) next;
                if (cVar != null) {
                    lastBuffer = cVar.getLastBuffer();
                }
            }
            h("onFetchDone", lastBuffer);
            c().a(dVar.f113991b);
            List list2 = dVar.f113991b;
            if (list2 != null) {
                synchronized (list2) {
                    ((to2.w0) d05.u.f207372a.e(w6.class).a(to2.w0.class)).getClass();
                }
            }
            for (c cVar2 : dVar.f113990a) {
                LinkedList<FinderObject> list3 = cVar2.f113981b.getList(1);
                if (list3 != null) {
                    ArrayList<FinderItem> arrayList2 = new ArrayList(ph5.d0.q(list3, 10));
                    for (FinderObject finderObject : list3) {
                        o30 o30Var = FinderItem.Companion;
                        kotlin.jvm.internal.o.d(finderObject);
                        arrayList2.add(o30Var.a(finderObject, 0));
                    }
                    for (FinderItem finderItem : arrayList2) {
                        cl2.k kVar = cl2.k.f24702a;
                        rq0 rq0Var = (rq0) cVar2.f113980a.getCustom(1);
                        kVar.n(finderItem, new cl2.i(7017, rq0Var != null ? rq0Var.getLong(5) : 0L));
                    }
                }
            }
        }
        g gVar = this.f113962g;
        if (gVar != null) {
            ah0.v.V(new ye2.u0(((ye2.w0) gVar).f435222a));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/MegaVideoFlowLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchRefreshDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        di5.a aVar = this.f113963h;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void requestInit(boolean r14) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader.requestInit(boolean):void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public boolean requestLoadMore(boolean z16) {
        we2.u0.f391426a.m(getF113903f(), "requestLoadMore");
        g gVar = this.f113962g;
        if (gVar != null) {
            ((ye2.w0) gVar).a(2);
        }
        return super.requestLoadMore(z16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void requestPreload(com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var) {
        we2.u0.f391426a.m(getF113903f(), "requestPreload");
        super.requestPreload(n0Var);
        g gVar = this.f113962g;
        if (gVar != null) {
            ((ye2.w0) gVar).a(9);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void requestRefresh() {
        we2.u0.f391426a.m(getF113903f(), "requestRefresh");
        super.requestRefresh();
        g gVar = this.f113962g;
        if (gVar != null) {
            ((ye2.w0) gVar).a(1);
        }
    }
}

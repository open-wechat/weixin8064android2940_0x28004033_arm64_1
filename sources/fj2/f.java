package fj2;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import cj2.i1;
import com.tencent.mm.autogen.events.FinderNextTabPreloadEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import g32.s2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.o;
import sf2.j5;
import xm2.ha;

/* loaded from: classes12.dex */
public final class f extends h42.d implements dj2.g {

    /* renamed from: g */
    public int f229717g;

    /* renamed from: h */
    public final dj2.h f229718h;

    /* renamed from: i */
    public final wi2.m f229719i;

    /* renamed from: m */
    public final g0 f229720m;

    /* renamed from: n */
    public final xi2.a f229721n;

    /* renamed from: o */
    public List f229722o;

    /* renamed from: p */
    public ha f229723p;

    /* renamed from: q */
    public h42.c f229724q;

    /* renamed from: r */
    public int f229725r;

    /* renamed from: s */
    public boolean f229726s;

    /* renamed from: t */
    public boolean f229727t;

    /* renamed from: u */
    public boolean f229728u;

    /* renamed from: v */
    public boolean f229729v;

    /* renamed from: w */
    public di5.p f229730w;

    public f(int i16, dj2.h mediaPreloadCoreUIC, wi2.m mVar) {
        kotlin.jvm.internal.o.g(mediaPreloadCoreUIC, "mediaPreloadCoreUIC");
        this.f229717g = i16;
        this.f229718h = mediaPreloadCoreUIC;
        this.f229719i = mVar;
        oh5.g gVarA = oh5.h.a(c.f229710d);
        a20 a20Var = a20.f118939a;
        this.f229720m = a20Var.r1() ? new g0((zi2.l) ((oh5.n) gVarA).getValue(), String.valueOf(this.f229717g)) : null;
        this.f229721n = a20Var.q1() ? new xi2.a() : null;
    }

    public static final void r0(f fVar, int i16, int i17) {
        if (i17 <= 0) {
            fVar.getClass();
            ah0.v.V(new a(fVar, i16, i17));
            return;
        }
        m2.j(fVar.u0(), "onPreloadComplete return loading:" + i16 + " waiting:" + i17, null);
    }

    public final void A0(String str) {
        Object next;
        oh5.f0 f0Var = null;
        m2.j(u0(), s0("onSourceListChange source:" + t0().size() + ' ' + str), null);
        if (!this.f229718h.D3()) {
            m2.j(u0(), s0("onSourceListChange return for isPlayFeedBufferAboveWater"), null);
            return;
        }
        ha haVar = this.f229723p;
        if (haVar != null) {
            ah0.v.V(new d(this));
            Iterator it = t0().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((j5) next).getItemId() == haVar.f424940f.getFeedId()) {
                        break;
                    }
                }
            }
            j5 j5Var = (j5) next;
            if (j5Var != null) {
                B0(j5Var, "onSourceListChange");
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var == null && !this.f229727t && this.f229728u) {
            x0("onSourceListChange");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:212:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x00c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x00fa A[ADDED_TO_REGION, EDGE_INSN: B:326:0x00fa->B:232:0x00fa BREAK  A[LOOP:2: B:225:0x00de->B:329:0x00de], REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x02da A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B0(sf2.j5 r46, java.lang.String r47) {
        /*
            Method dump skipped, instructions count: 1046
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fj2.f.B0(sf2.j5, java.lang.String):void");
    }

    public void C0(DataBuffer dataList, int i16, final int i17, h42.c cVar) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f229725r = i17;
        this.f229722o = dataList;
        a20 a20Var = a20.f118939a;
        if ((a20Var.r1() || a20Var.q1()) && cVar != null) {
            cVar.a(this);
        }
        this.f229724q = cVar;
        this.f229717g = i16;
        m2.j(u0(), "setup commentScene:" + i16 + " tabType:" + i17 + " isPreloadMediaEnable=" + a20Var.r1() + " isPreloadImageEnable=" + a20Var.q1(), null);
        g0 g0Var = this.f229720m;
        if (g0Var != null && (concurrentLinkedQueue = g0Var.f229742g) != null) {
            concurrentLinkedQueue.add(new e(this));
        }
        final AppCompatActivity activity = this.f229718h.getActivity();
        new IListener<FinderNextTabPreloadEvent>(activity) { // from class: com.tencent.mm.plugin.finder.preload.video.v2.FinderMediaPreloadInStreamV2$setup$2
            {
                this.__eventId = 1338237085;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderNextTabPreloadEvent event = (FinderNextTabPreloadEvent) iEvent;
                o.g(event, "event");
                if (event.f51659g.f214083a != i17) {
                    return false;
                }
                this.A0("callback");
                return true;
            }
        }.alive();
        this.f229729v = true;
    }

    public void D0(wi2.r callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.s(u0(), s0("unregisterCallback  disable on v2"), null);
    }

    @Override // dj2.g
    public void d0(String mediaId, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j(u0(), s0("onMediaFocusDownload :" + mediaId + " isFocused:" + z16), null);
        xi2.a aVar = this.f229721n;
        g0 g0Var = this.f229720m;
        if (g0Var != null) {
            g0Var.g(mediaId, z16, -1);
        }
    }

    @Override // dj2.g
    public int i() {
        g0 g0Var = this.f229720m;
        if (g0Var != null) {
            return g0Var.f229739d.size() + g0Var.f229740e.size();
        }
        return 0;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return (event instanceof h42.s) && ((h42.s) event).f258965d == 5;
    }

    @Override // h42.d
    public void n0(h42.a event) {
        kotlin.jvm.internal.o.g(event, "event");
        if ((event instanceof h42.s) && ((h42.s) event).f258965d == 5) {
            A0("onEventHappen");
        }
    }

    @Override // h42.d
    public void o0() {
        g0 g0Var = this.f229720m;
        if (g0Var != null) {
            g0Var.f229738c = true;
            g0Var.f();
        }
    }

    public final String s0(String str) {
        return j42.w.f(this.f229723p) + ' ' + str;
    }

    public final List t0() {
        cj2.x xVar;
        s2 s2Var;
        LinkedList list;
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119086jc).getValue()).p()).booleanValue()) {
            List list2 = this.f229722o;
            if (list2 == null) {
                kotlin.jvm.internal.o.o(oa.b.SOURCE);
                throw null;
            }
            if (((ArrayList) list2).isEmpty()) {
                i1 i1VarD3 = ((FinderStreamTabPreloadCore) d05.u.f207372a.e(w6.class).a(FinderStreamTabPreloadCore.class)).D3(this.f229725r);
                int i16 = ((w6) n0.c(w6.class)).Qd().S;
                if (i16 < 2) {
                    i16 = 2;
                }
                ArrayList arrayList = new ArrayList();
                if (i1VarD3 != null && (xVar = i1VarD3.f24112s) != null && (s2Var = xVar.f24186b) != null && (list = s2Var.getList(1)) != null) {
                    int size = list.size();
                    if (i16 <= size) {
                        size = i16;
                    }
                    int i17 = 0;
                    List listSubList = list.subList(0, size);
                    kotlin.jvm.internal.o.f(listSubList, "subList(...)");
                    for (Object obj : listSubList) {
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        FinderObject finderObject = (FinderObject) obj;
                        o30 o30Var = FinderItem.Companion;
                        kotlin.jvm.internal.o.d(finderObject);
                        BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(o30Var.a(finderObject, j42.y.d(this.f229725r)));
                        m2.j(u0(), "getSourceList return cache " + i17 + ' ' + j42.w.e(baseFinderFeedP, true) + " size:" + i16, null);
                        arrayList.add(baseFinderFeedP);
                        i17 = i18;
                    }
                }
                return arrayList;
            }
        }
        List list3 = this.f229722o;
        if (list3 != null) {
            return list3;
        }
        kotlin.jvm.internal.o.o(oa.b.SOURCE);
        throw null;
    }

    public final String u0() {
        return "FMPIS2." + this.f229717g + '.' + hashCode();
    }

    public void v0(String mediaId, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j(u0(), s0("onPreloadStop :".concat(mediaId)), null);
        xi2.a aVar = this.f229721n;
        g0 g0Var = this.f229720m;
        if (g0Var != null) {
            g0Var.g(mediaId, z16, i16);
        }
    }

    public void x0(String invokeSource) {
        g0 g0Var;
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        oh5.f0 f0Var = null;
        m2.j(u0(), s0("onNextPageComplete " + invokeSource + ' ' + this.f229727t + " source:" + t0().size()), null);
        if (this.f229727t) {
            return;
        }
        if (!this.f229718h.D3()) {
            m2.j(u0(), s0("onNextPageComplete return for isPlayFeedBufferAboveWater"), null);
            this.f229728u = true;
            return;
        }
        List listT0 = t0();
        if (!(!listT0.isEmpty())) {
            listT0 = null;
        }
        if (listT0 != null && (g0Var = this.f229720m) != null) {
            g0Var.i(new s64.b(1, -1, this.f229717g, 3, 0L, null, 1, 48, null), ph5.n0.T0(listT0), 0, "FinderMediaPreloadInStreamV2");
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            this.f229728u = true;
        }
    }

    public void y0(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        m2.j(u0(), s0("onPreloadStart :".concat(source)), null);
        g0 g0Var = this.f229720m;
        if (g0Var == null || !g0Var.f229746k.compareAndSet(true, false)) {
            return;
        }
        g0Var.h();
    }

    public void z0(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        m2.j(u0(), s0("onPreloadStop :".concat(source)), null);
        g0 g0Var = this.f229720m;
        if (g0Var == null || !g0Var.f229746k.compareAndSet(false, true)) {
            return;
        }
        g0Var.j("resetRunningTask", new e0(g0Var));
    }
}

package f73;

import android.os.Looper;
import com.tencent.mm.autogen.events.FinderCdnTaskEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.monitor.FinderStreamVideoLoadStrategyMonitor$finderCdnTaskEvent$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dj2.i;
import dj2.m;
import dl.ra;
import dm.n;
import f73.a1;
import f73.o0;
import f73.p0;
import f73.r0;
import j42.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import nt0.kc;
import sf2.j5;
import wq4.ed2;
import xm2.ha;

/* loaded from: classes14.dex */
public final class a1 {

    /* renamed from: b, reason: collision with root package name */
    public h42.c f226347b;

    /* renamed from: c, reason: collision with root package name */
    public DataBuffer f226348c;

    /* renamed from: e, reason: collision with root package name */
    public int f226350e;

    /* renamed from: f, reason: collision with root package name */
    public int f226351f;

    /* renamed from: m, reason: collision with root package name */
    public final FinderStreamVideoLoadStrategyMonitor$finderCdnTaskEvent$1 f226358m;

    /* renamed from: n, reason: collision with root package name */
    public final z0 f226359n;

    /* renamed from: o, reason: collision with root package name */
    public final x0 f226360o;

    /* renamed from: a, reason: collision with root package name */
    public final o1 f226346a = new o1();

    /* renamed from: d, reason: collision with root package name */
    public String f226349d = "";

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f226352g = new ConcurrentHashMap();

    /* renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArrayList f226353h = new CopyOnWriteArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f226354i = new CopyOnWriteArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final b1 f226355j = new b1();

    /* renamed from: k, reason: collision with root package name */
    public final ConcurrentHashMap f226356k = new ConcurrentHashMap();

    /* renamed from: l, reason: collision with root package name */
    public final w0 f226357l = new w0(this);

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.monitor.FinderStreamVideoLoadStrategyMonitor$finderCdnTaskEvent$1] */
    public a1() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f226358m = new IListener<FinderCdnTaskEvent>(b0Var) { // from class: com.tencent.mm.plugin.monitor.FinderStreamVideoLoadStrategyMonitor$finderCdnTaskEvent$1
            {
                this.__eventId = 977534942;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderCdnTaskEvent event = (FinderCdnTaskEvent) iEvent;
                o.g(event, "event");
                ra raVar = event.f51607g;
                if (raVar.f213985a == 1) {
                    n nVar = raVar.f213986b;
                    boolean z16 = nVar instanceof i;
                    a1 a1Var = this.f140680d;
                    if (z16) {
                        o.e(nVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.preload.video.VideoOnlinePlayCdnTask");
                        i iVar = (i) nVar;
                        a1Var.getClass();
                        p0 p0VarF = a1Var.f(iVar.U1);
                        if (p0VarF != null) {
                            o0 o0Var = p0VarF.f226492b;
                            int i16 = iVar.V1;
                            o0Var.f226471d = i16;
                            j5 j5Var = p0VarF.f226491a;
                            o0Var.a(w.h(j5Var, false, 1, null));
                            String videoFlag = iVar.O1;
                            o.f(videoFlag, "videoFlag");
                            o0Var.f226473f = videoFlag;
                            r0 r0Var = p0VarF.f226493c;
                            String field_mediaId = iVar.field_mediaId;
                            o.f(field_mediaId, "field_mediaId");
                            r0Var.getClass();
                            r0Var.f226540a = field_mediaId;
                            r0 r0Var2 = p0VarF.f226493c;
                            String field_fullpath = iVar.field_fullpath;
                            o.f(field_fullpath, "field_fullpath");
                            r0Var2.getClass();
                            r0Var2.f226541b = field_fullpath;
                            m2.j("FinderStreamVideoLoadStrategyMonitor", "onOnlinePlayTaskCreate ".concat(a1Var.d(i16, j5Var)), null);
                        }
                    } else if (nVar instanceof m) {
                        o.e(nVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.preload.video.VideoPreloadCdnTask");
                        m mVar = (m) nVar;
                        a1Var.getClass();
                        p0 p0VarF2 = a1Var.f(mVar.W1);
                        if (p0VarF2 != null) {
                            int i17 = mVar.f211932b2;
                            o0 o0Var2 = p0VarF2.f226492b;
                            o0Var2.f226471d = i17;
                            j5 j5Var2 = p0VarF2.f226491a;
                            o0Var2.a(w.h(j5Var2, false, 1, null));
                            o0Var2.f226473f = mVar.V1.g();
                            r0 r0Var3 = p0VarF2.f226493c;
                            r0Var3.getClass();
                            String str = mVar.Z1;
                            o.g(str, "<set-?>");
                            r0Var3.f226540a = str;
                            r0 r0Var4 = p0VarF2.f226493c;
                            String field_fullpath2 = mVar.field_fullpath;
                            o.f(field_fullpath2, "field_fullpath");
                            r0Var4.getClass();
                            r0Var4.f226541b = field_fullpath2;
                            m2.j("FinderStreamVideoLoadStrategyMonitor", "onPreloadTaskCreate " + a1Var.d(mVar.f211932b2, j5Var2) + ' ' + mVar, null);
                        }
                    }
                }
                return false;
            }
        };
        this.f226359n = new z0(this);
        this.f226360o = new x0(this);
    }

    public static final n0 a(a1 a1Var, int i16) {
        Integer numValueOf = Integer.valueOf(i16);
        ConcurrentHashMap concurrentHashMap = a1Var.f226356k;
        n0 n0Var = (n0) concurrentHashMap.get(numValueOf);
        if (n0Var != null) {
            return n0Var;
        }
        n0 n0Var2 = new n0(i16, 0L, 0L, 0);
        concurrentHashMap.put(Integer.valueOf(i16), n0Var2);
        return n0Var2;
    }

    public final String b(int i16, int i17) {
        String str = String.format("%.2f%% [" + i16 + '/' + i17 + ']', Arrays.copyOf(new Object[]{Double.valueOf((i16 / i17) * 100)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }

    public final Map c(Map map, Map map2) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry entry : map.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            p0 p0Var = (p0) entry.getValue();
            if (!kotlin.jvm.internal.o.b(map2.get(Long.valueOf(jLongValue)), p0Var)) {
                concurrentHashMap.put(Long.valueOf(jLongValue), p0Var);
            }
        }
        return concurrentHashMap;
    }

    public final String d(int i16, j5 j5Var) {
        String strC;
        return (j5Var == null || (strC = j42.w.c(j5Var, i16)) == null) ? "" : strC;
    }

    public final String e(int i16, ha haVar) {
        if (haVar != null) {
            String str = i16 + '.' + j42.w.k(haVar.f424940f.getDescription(), 0, 0, 3, null) + '.' + haVar.f424939e.g();
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public final p0 f(long j16) {
        DataBuffer dataBuffer = this.f226348c;
        if (dataBuffer == null) {
            kotlin.jvm.internal.o.o(oa.b.SOURCE);
            throw null;
        }
        ConcurrentHashMap concurrentHashMap = this.f226352g;
        i("getFeedLife", dataBuffer, concurrentHashMap);
        return (p0) concurrentHashMap.get(Long.valueOf(j16));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(fn2.d0 r17) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f73.a1.g(fn2.d0):void");
    }

    public final String h(String str, Map map, Map map2) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append('\uff1a');
        sb6.append(b(map.size(), map2.size()));
        sb6.append(' ');
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((p0) ((Map.Entry) it.next()).getValue()).toString());
        }
        sb6.append(ph5.n0.e0(arrayList, " ", null, null, 0, null, null, 62, null));
        sb6.append(" \n");
        return sb6.toString();
    }

    public final void i(String str, DataBuffer dataBuffer, ConcurrentHashMap concurrentHashMap) {
        long j16;
        a1 a1Var = this;
        if (dataBuffer.size() != concurrentHashMap.size() && kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
            StringBuilder sb6 = new StringBuilder("syncSourceList2SourceLife begin ");
            sb6.append(str);
            sb6.append(' ');
            sb6.append(dataBuffer.size());
            String str2 = " --> ";
            sb6.append(" --> ");
            sb6.append(concurrentHashMap.size());
            sb6.append(' ');
            sb6.append(a1Var);
            Object obj = null;
            m2.j("FinderStreamVideoLoadStrategyMonitor", sb6.toString(), null);
            Iterator it = dataBuffer.iterator();
            while (it.hasNext()) {
                j5 j5Var = (j5) it.next();
                if (concurrentHashMap.containsKey(Long.valueOf(j5Var.getItemId()))) {
                    a1Var = this;
                } else {
                    Long lValueOf = Long.valueOf(j5Var.getItemId());
                    Iterator it5 = it;
                    o0 o0Var = new o0(a1Var.f226349d, a1Var.f226350e, a1Var.f226351f, dataBuffer.indexOf(j5Var), j42.w.h(j5Var, false, 1, obj), "NIL-SPEC", "");
                    r0 r0Var = new r0("", "", false, -1L, -1L, -1L, -1L, -1L, -1L, -1L);
                    if (j5Var instanceof sf2.r1) {
                        ed2 client_local_buffer = ((sf2.r1) j5Var).getFeedObject().getFeedObject().getClient_local_buffer();
                        j16 = client_local_buffer != null ? client_local_buffer.getLong(0) : kc.c();
                    } else {
                        j16 = -1;
                    }
                    concurrentHashMap.put(lValueOf, new p0(j5Var, o0Var, r0Var, new q0(j16, -1L, -1L, -1L, 0L), false, false, new s0(false, false, -1, new t0(0L, 0)), new s0(false, false, -1, new t0(0L, 0)), new s0(false, false, -1, new t0(0L, 0))));
                    a1Var = this;
                    str2 = str2;
                    it = it5;
                    obj = null;
                }
            }
            m2.j("FinderStreamVideoLoadStrategyMonitor", "syncSourceList2SourceLife end " + str + ' ' + dataBuffer.size() + str2 + concurrentHashMap.size() + ' ' + this, null);
        }
    }
}

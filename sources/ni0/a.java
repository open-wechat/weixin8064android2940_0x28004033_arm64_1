package ni0;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import f12.j2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import pp2.o7;
import xh0.w;

/* loaded from: classes3.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final void a() {
        StringBuilder sb6 = new StringBuilder("FinderLiveVisitorPlayCore clear, core size:");
        ConcurrentHashMap concurrentHashMap = b.U1;
        sb6.append(concurrentHashMap.size());
        m2.j("FinderLiveVisitorPlayCore", sb6.toString(), null);
        m2.o("FinderLiveVisitorPlayCore", "FinderLiveVisitorPlayCore clear", new Object[0]);
        aq2.b.f8722a.d("FinderLiveVisitorPlayCore", "FinderLiveVisitorPlayCore clear, core size:" + concurrentHashMap.size());
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            ((b) entry.getValue()).O0(false);
            ((b) entry.getValue()).j0();
        }
        b.U1.clear();
    }

    public final b b(long j16) {
        aq2.b bVar = aq2.b.f8722a;
        StringBuilder sb6 = new StringBuilder(" create ");
        sb6.append(j16);
        sb6.append(' ');
        ConcurrentHashMap concurrentHashMap = b.U1;
        b bVar2 = (b) concurrentHashMap.get(Long.valueOf(j16));
        sb6.append(bVar2 != null ? Integer.valueOf(bVar2.hashCode()) : null);
        bVar.d("FinderLiveVisitorPlayCore", sb6.toString());
        Long lValueOf = Long.valueOf(j16);
        Object obj = concurrentHashMap.get(lValueOf);
        Object obj2 = obj;
        if (obj == null) {
            b bVar3 = new b();
            synchronized (concurrentHashMap) {
                b bVar4 = (b) concurrentHashMap.get(Long.valueOf(j16));
                if (bVar4 != null) {
                    bVar4.O0(false);
                    bVar4.j0();
                }
                concurrentHashMap.put(Long.valueOf(j16), bVar3);
            }
            bVar3.S1 = j16;
            ((j2) ((o7) n0.c(o7.class))).da(j16, true);
            m2.j("FinderLiveVisitorPlayCore", "FinderLiveVisitorPlayCore create instance:" + Integer.valueOf(bVar3.hashCode()) + ", liveId:" + j16 + ", core size:" + concurrentHashMap.size(), null);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, bVar3);
            obj2 = bVar3;
            if (objPutIfAbsent != null) {
                obj2 = objPutIfAbsent;
            }
        }
        return (b) obj2;
    }

    public final b c(long j16) {
        ConcurrentHashMap concurrentHashMap = b.U1;
        b bVar = (b) concurrentHashMap.get(Long.valueOf(j16));
        if (bVar == null) {
            m2.j("FinderLiveVisitorPlayCore", "FinderLiveVisitorPlayCore get liveId:" + j16 + " instance is empty, core size:" + concurrentHashMap.size(), null);
        }
        return bVar;
    }

    public final void d(long j16, boolean z16) {
        w wVar;
        aq2.b.f8722a.d("FinderLiveVisitorPlayCore", " releaseInstance " + j16 + " stopPlay:" + z16);
        ConcurrentHashMap concurrentHashMap = b.U1;
        b bVar = (b) concurrentHashMap.remove(Long.valueOf(j16));
        if (z16) {
            if (bVar != null) {
                bVar.O0(false);
            }
            if (bVar != null && (wVar = bVar.G1.f356126a) != null) {
                ((xh0.t) wVar).x();
            }
        }
        if (bVar != null) {
            bVar.j0();
        }
        ((j2) ((o7) n0.c(o7.class))).da(j16, false);
        m2.j("FinderLiveVisitorPlayCore", "FinderLiveVisitorPlayCore releaseInstance instance:" + bVar + ", liveId:" + j16 + ", core size:" + concurrentHashMap.size(), null);
    }

    public final void e(long j16) {
        ConcurrentHashMap concurrentHashMap = b.U1;
        b bVar = (b) concurrentHashMap.remove(Long.valueOf(j16));
        m2.j("FinderLiveVisitorPlayCore", "releaseWithoutLiveId " + j16 + " core: " + bVar, null);
        a();
        if (bVar != null) {
            concurrentHashMap.put(Long.valueOf(j16), bVar);
        }
    }
}

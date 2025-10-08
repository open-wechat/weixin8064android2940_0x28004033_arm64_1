package au0;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f9230d = new o0();

    public static final void a(String str, Map map) {
        LinkedList linkedList = new LinkedList();
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (t0.f9254c) {
            m2.j("MicroMsg.NetSceneTracker", "clearExpired " + str + ": " + map.size(), null);
            ph5.h0.z(map.entrySet(), new m0(jUptimeMillis, linkedList));
        }
        if (!linkedList.isEmpty()) {
            List<l0> listD0 = ph5.n0.D0(linkedList, new n0());
            for (l0 l0Var : listD0) {
                m2.s("MicroMsg.NetSceneTracker", "NetSceneInspect " + str + " expired: " + l0Var + '@' + l0Var.f9219a.hashCode() + ", bgnAgo=" + ((jUptimeMillis - l0Var.f9221c) / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL) + "min", null);
            }
            kl0.k0 k0Var = (kl0.k0) ((j0) bv4.n0.c(j0.class));
            k0Var.getClass();
            ((rd5.t0) rd5.t0.f344539d).h(new kl0.g0(k0Var, listD0, SystemClock.uptimeMillis()), "MicroMsg.NetSceneTrackFeatureService");
            int i16 = 0;
            for (Object obj : listD0) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                l0 l0Var2 = (l0) obj;
                long j16 = jUptimeMillis - l0Var2.f9221c;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("durationMs", Long.valueOf(j16));
                linkedHashMap.put(oa.b.INDEX, Integer.valueOf(i16));
                ((kl0.k0) ((j0) bv4.n0.c(j0.class))).aa(linkedHashMap);
                zn.a.a(10001, "longNetScene", null, linkedHashMap, str, t0.f9252a.a(l0Var2.f9219a), String.valueOf(linkedList.size()), String.valueOf(j16 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL));
                i16 = i17;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        t0 t0Var = t0.f9252a;
        a("Enqueue", (Map) t0.f9255d.getValue());
        a("Dispatch", (Map) t0.f9256e.getValue());
    }
}

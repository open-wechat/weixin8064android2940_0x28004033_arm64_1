package xd2;

import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import x52.nl;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f422772a = new w();

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f422773b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static v f422774c;

    public final void a(m mVar, boolean z16) {
        m mVar2;
        LiveConfig liveConfig;
        LiveConfig liveConfig2;
        LiveConfig liveConfig3;
        LiveConfig liveConfig4;
        StringBuilder sb6 = new StringBuilder("#reportCurrentLive liveId:");
        sb6.append((mVar == null || (liveConfig4 = mVar.f422690d) == null) ? null : Long.valueOf(liveConfig4.f64540e));
        sb6.append(" name:");
        sb6.append((mVar == null || (liveConfig3 = mVar.f422690d) == null) ? null : liveConfig3.K);
        sb6.append(" isHistoryLive:");
        sb6.append(z16);
        sb6.append('}');
        m2.j("LiveHistoryManager", sb6.toString(), null);
        Long lValueOf = (mVar == null || (liveConfig2 = mVar.f422690d) == null) ? null : Long.valueOf(liveConfig2.f64540e);
        v vVar = f422774c;
        if (kotlin.jvm.internal.o.b(lValueOf, (vVar == null || (mVar2 = vVar.f422771b) == null || (liveConfig = mVar2.f422690d) == null) ? null : Long.valueOf(liveConfig.f64540e))) {
            m2.j("LiveHistoryManager", "reportCurrentLive is equal. return", null);
        }
        v vVar2 = f422774c;
        LinkedHashMap linkedHashMap = f422773b;
        if (vVar2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - vVar2.f422770a;
            boolean z17 = jCurrentTimeMillis > ((long) (((Number) ((o32.g) ((oh5.n) nl.O2).getValue()).p()).intValue() * 1000));
            StringBuilder sb7 = new StringBuilder("#reportCurrentLive pre live liveId:");
            m mVar3 = vVar2.f422771b;
            sb7.append(mVar3.f422690d.f64540e);
            sb7.append(" name:");
            sb7.append(mVar3.f422690d.K);
            sb7.append(" stayTime:");
            sb7.append(jCurrentTimeMillis);
            sb7.append(" toHistory=");
            sb7.append(z17);
            m2.j("LiveHistoryManager", sb7.toString(), null);
            if (z17) {
                linkedHashMap.remove(Long.valueOf(mVar3.f422690d.f64540e));
                linkedHashMap.put(Long.valueOf(mVar3.f422690d.f64540e), mVar3);
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    int size = linkedHashMap.size();
                    int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.P2).getValue()).p()).intValue();
                    if (size <= iIntValue) {
                        break;
                    }
                    m2.j("LiveHistoryManager", "#reportCurrentLive historiesList.size=" + size + ", max=" + iIntValue + ". remove " + ((m) entry.getValue()).f422690d.K, null);
                    it.remove();
                }
            }
        }
        f422774c = null;
        m2.j("LiveHistoryManager", "#reportCurrentLive finally histories size: " + linkedHashMap.size(), null);
        if (mVar == null) {
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        m mVar4 = new m(mVar.f422690d);
        mVar4.f422696m = true;
        f422774c = new v(jCurrentTimeMillis2, mVar4);
    }
}

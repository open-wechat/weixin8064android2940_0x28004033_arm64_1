package o34;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import oh5.f0;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final g f316344d = new g();

    public g() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ConcurrentHashMap concurrentHashMap;
        HashMap map;
        p pVar = m.f316350b;
        Integer numValueOf = (pVar == null || (map = pVar.f327891n) == null) ? null : Integer.valueOf(map.size());
        p pVar2 = m.f316350b;
        Integer numValueOf2 = (pVar2 == null || (concurrentHashMap = pVar2.f327893p) == null) ? null : Integer.valueOf(concurrentHashMap.size());
        if (numValueOf != null && numValueOf.intValue() == 0 && numValueOf2 != null && numValueOf2.intValue() == 0) {
            m mVar = m.f316349a;
            m2.j("MicroMsg.SurfaceApp.MagicLiveCardMgr", "cleanUpService", null);
            p pVar3 = m.f316350b;
            if (pVar3 != null) {
                pVar3.I();
            }
            m.f316350b = null;
            m2.j("MicroMsg.SurfaceApp.MagicLiveCardMgr", "cleanup reset MagicLiveCardMgr", null);
        } else {
            m2.e("MicroMsg.SurfaceApp.MagicLiveCardMgr", "cleanup frameSet or root not empty frameSetSize:" + numValueOf + " rootSize:" + numValueOf2, null);
        }
        return f0.f319900a;
    }
}

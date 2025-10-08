package tk2;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import di5.l;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ri2.u;
import tq4.lf;

/* loaded from: classes9.dex */
public final class d extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ g f365179d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar) {
        super(1);
        this.f365179d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent intent = (Intent) obj;
        o.g(intent, "intent");
        this.f365179d.getClass();
        String stringExtra = intent.getStringExtra("action");
        boolean z16 = false;
        int intExtra = intent.getIntExtra("count", 0);
        int intExtra2 = intent.getIntExtra("enable", 0);
        if (stringExtra != null) {
            int iHashCode = stringExtra.hashCode();
            if (iHashCode != -2120794458) {
                if (iHashCode != -536639554) {
                    if (iHashCode == 1474284576 && stringExtra.equals("dropFrameIncrease")) {
                        ConcurrentHashMap concurrentHashMap = u.f346377a;
                        m2.j("Finder.PerformanceConfig", "configDropFramesIncreaseCount count:" + intExtra, null);
                        u.f346378b = 0;
                        u.f346379c = intExtra;
                        u.f346380d = intExtra;
                    }
                } else if (stringExtra.equals("dropFrame")) {
                    ConcurrentHashMap concurrentHashMap2 = u.f346377a;
                    m2.j("Finder.PerformanceConfig", "configDropFramesCount count:" + intExtra, null);
                    u.f346379c = 0;
                    u.f346378b = intExtra;
                }
            } else if (stringExtra.equals("enableLocalScrollFpsMonitor")) {
                ConcurrentHashMap concurrentHashMap3 = u.f346377a;
                String str = z.f182616a;
                boolean z17 = lf.f366629j || vs4.c.a();
                m2.j("Finder.PerformanceConfig", "configEnableLocalScrollFpsMonitor enable:" + intExtra2 + " isDebug:" + z17, null);
                if (intExtra2 > 0 && z17) {
                    z16 = true;
                }
                u.f346381e = z16;
            }
        }
        return f0.f319900a;
    }
}

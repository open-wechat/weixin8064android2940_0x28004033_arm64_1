package lp1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;

/* loaded from: classes4.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f299040d;

    /* renamed from: e */
    public final /* synthetic */ String f299041e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f299042f;

    /* renamed from: g */
    public final /* synthetic */ ConcurrentHashMap f299043g;

    public e(String str, String str2, di5.a aVar, ConcurrentHashMap concurrentHashMap) {
        this.f299040d = str;
        this.f299041e = str2;
        this.f299042f = aVar;
        this.f299043g = concurrentHashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f299040d;
        String str2 = this.f299041e;
        try {
            g.f299044a.i(str, str2, this.f299042f.invoke());
        } catch (Exception e16) {
            StringBuilder sb6 = new StringBuilder(" report job sessionId:");
            sb6.append(str);
            sb6.append(", key:");
            sb6.append(str2);
            sb6.append(", job:");
            int i16 = q2.K0;
            sb6.append(p2.f293217d);
            m2.n("MicroMsg.StaticKvStat", e16, sb6.toString(), new Object[0]);
        }
        this.f299043g.remove(str2);
    }
}

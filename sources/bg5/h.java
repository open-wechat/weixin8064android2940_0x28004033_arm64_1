package bg5;

import android.util.Log;
import com.tencent.xweb.o2;
import gg5.w3;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class h implements zf5.d {

    /* renamed from: a */
    public final com.tencent.xweb.pinus.sdk.n f15759a;

    /* renamed from: b */
    public final Map f15760b = new ConcurrentHashMap();

    public h() {
        if (!o2.c() || !XWalkEnvironment.t()) {
            w3.f("PinusProfileStoreWrapper", "PinusProfileStoreWrapper not used, isSupportMultiProfile:" + o2.c() + ", isCurrentVersionSupportMultiProfile:" + XWalkEnvironment.t());
            return;
        }
        try {
            this.f15759a = com.tencent.xweb.pinus.sdk.m.f204451a;
        } catch (Exception e16) {
            w3.g("PinusProfileStoreWrapper", "Create pinus profile store failed." + Log.getStackTraceString(e16));
            dg5.l.a(10, 1, o2.c());
        }
    }

    @Override // zf5.d
    public zf5.c getOrCreateProfile(String str) {
        g gVar = (g) ((ConcurrentHashMap) this.f15760b).get(str);
        if (gVar != null) {
            return gVar;
        }
        try {
            com.tencent.xweb.pinus.sdk.k kVarA = this.f15759a.a(str);
            synchronized (this.f15760b) {
                if (kVarA == null) {
                    return null;
                }
                g gVar2 = new g(kVarA);
                ((ConcurrentHashMap) this.f15760b).put(str, gVar2);
                return gVar2;
            }
        } catch (Exception e16) {
            w3.c("PinusProfileStoreWrapper", "getOrCreateProfile error: " + e16);
            return null;
        }
    }
}

package defpackage;

import com.tencent.maas.camstudio.MJCDNBridgeService;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.mm.sdk.platformtools.m2;
import dm.f;
import dm.g;
import hu0.j1;
import hu0.m0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class l implements m0 {

    /* renamed from: a */
    public final WeakReference f294773a;

    public l(WeakReference weakReference) {
        o.g(weakReference, "weakReference");
        this.f294773a = weakReference;
    }

    @Override // hu0.m0
    public void a(j1 event) {
        WeakReference weakReference;
        MJCDNBridgeService mJCDNBridgeService;
        f fVar;
        o.g(event, "event");
        m2.j("MaasTemplateCdnManager", "event " + event + ' ', null);
        p pVar = (p) this.f294773a.get();
        if (pVar == null || (weakReference = pVar.f323546d) == null || (mJCDNBridgeService = (MJCDNBridgeService) weakReference.get()) == null) {
            return;
        }
        Object obj = pVar.f323545c;
        HashMap map = pVar.f323544b;
        String str = event.f264994b;
        String str2 = (String) map.get(str);
        if (str2 == null) {
            return;
        }
        int iOrdinal = event.f264993a.ordinal();
        if (iOrdinal == 0) {
            int errorCode = MJError.MaasEC.NetworkFailed.getErrorCode();
            g gVar = event.f264998f;
            mJCDNBridgeService.a(str2, new MJError(errorCode, String.valueOf(gVar != null ? Integer.valueOf(gVar.field_retCode) : null)));
            StringBuilder sb6 = new StringBuilder("cdn client id:");
            sb6.append(str);
            sb6.append(" sceneResult.retCode:");
            g gVar2 = event.f264998f;
            sb6.append(gVar2 != null ? Integer.valueOf(gVar2.field_retCode) : null);
            m2.e("MaasTemplateCdnManager", sb6.toString(), null);
            synchronized (pVar.f323545c) {
                if (pVar.f323544b.containsKey(str)) {
                    pVar.f323544b.remove(str);
                }
            }
            pVar.f();
            return;
        }
        if (iOrdinal == 1) {
            mJCDNBridgeService.c(str2);
            synchronized (pVar.f323545c) {
                if (pVar.f323544b.containsKey(str)) {
                    pVar.f323544b.remove(str);
                }
            }
            pVar.f();
            return;
        }
        if (iOrdinal == 2 && (fVar = event.f264997e) != null) {
            synchronized (obj) {
                m2.j("MaasTemplateCdnManager", "field_finishedLength:" + fVar.field_finishedLength + " field_toltalLength:" + fVar.field_toltalLength, null);
                String str3 = (String) map.get(str);
                if (str3 != null) {
                    mJCDNBridgeService.b(str3, fVar.field_finishedLength, fVar.field_toltalLength, 0.0f, 0.0f);
                }
            }
        }
    }
}

package os0;

import android.os.SystemClock;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import ls0.l7;
import ls0.s6;

/* loaded from: classes6.dex */
public interface g {
    static Object a(g gVar, String templateId, di5.p pVar, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestRecommendMusicList");
        }
        int i17 = i16 & 2;
        Integer num = null;
        if (i17 != 0) {
            pVar = null;
        }
        e0 e0Var = (e0) gVar;
        MaasSdkUIC maasSdkUIC = e0Var.f321853k;
        e0 e0Var2 = maasSdkUIC.D;
        if (e0Var2.f321848f && ((Boolean) ((oh5.n) e0Var2.f321849g).getValue()).booleanValue()) {
            oh5.l lVar = e0Var.f321851i;
            if (lVar != null) {
                String str = (String) lVar.f319907d;
                if (!kotlin.jvm.internal.o.b(str, templateId)) {
                    Integer num2 = (Integer) lVar.f319908e;
                    com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "cancelRecommendMusicList:" + str + ", " + num2, null);
                    l7 l7Var = maasSdkUIC.f65677d;
                    if (l7Var != null && num2 != null) {
                        l7Var.f299793a.cancelMusicRecommend(num2.intValue());
                    }
                }
            }
            List list = (List) ((LinkedHashMap) e0Var.f321850h).get(templateId);
            if (list != null && (list.isEmpty() ^ true)) {
                com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "requestRecommendMusicList: templateId:" + templateId + " has cache", null);
            } else {
                c0 c0Var = new c0(pVar, templateId, maasSdkUIC, e0Var);
                l7 l7Var2 = maasSdkUIC.f65677d;
                if (l7Var2 != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    rg0.m mVarB = rg0.j1.b();
                    String strA = rj.v.a(mVarB != null ? mVarB.h() : 0);
                    boolean z16 = x8.f182599a;
                    long jHashCode = (jCurrentTimeMillis + '_' + strA + '_' + hi5.f.a(SystemClock.elapsedRealtime()).c()).hashCode();
                    kotlin.jvm.internal.o.g(templateId, "templateId");
                    num = new Integer(l7Var2.f299793a.requestMusicRecommend(templateId, jHashCode, new s6(c0Var, jHashCode, System.currentTimeMillis())));
                }
                e0Var.f321851i = new oh5.l(templateId, num);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "requestRecommendMusicList: failed, not enable", null);
        }
        return num;
    }
}

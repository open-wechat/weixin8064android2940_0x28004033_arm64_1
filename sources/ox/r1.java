package ox;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.x40;
import gf5.y40;
import java.util.Map;

/* loaded from: classes4.dex */
public interface r1 extends bv4.m {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [int] */
    /* JADX WARN: Type inference failed for: r8v26 */
    static void xe(r1 r1Var, Context context, Map params, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openEcsGiftReceivePageWithLoading");
        }
        di5.a aVar2 = (i16 & 4) != 0 ? null : aVar;
        ux.o0 o0Var = (ux.o0) r1Var;
        o0Var.getClass();
        kotlin.jvm.internal.o.g(params, "params");
        Object obj2 = params.get("orderId");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (x8.K0(str2)) {
            m2.s("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithLoading, orderId is empty!", null);
            if (aVar2 != null) {
                aVar2.invoke();
                return;
            }
            return;
        }
        String strValueOf = String.valueOf(params.get("ecsOpenEventId"));
        Object orDefault = params.getOrDefault("isGiver", Boolean.FALSE);
        Boolean bool = orDefault instanceof Boolean ? (Boolean) orDefault : null;
        ?? BooleanValue = bool != null ? bool.booleanValue() : 0;
        Object orDefault2 = params.getOrDefault("cgiScene", 1);
        Integer num = orDefault2 instanceof Integer ? (Integer) orDefault2 : null;
        int iIntValue = num != null ? num.intValue() : 1;
        x40 x40Var = new x40();
        x40Var.f246002d = Long.parseLong(str2);
        boolean[] zArr = x40Var.f246007i;
        zArr[2] = true;
        x40Var.f246003e = iIntValue;
        zArr[3] = true;
        x40Var.f246005g = 1;
        zArr[5] = true;
        x40Var.f246006h = BooleanValue;
        zArr[6] = true;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = x40Var;
        lVar.f66575b = new y40();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmec_getpresentorder";
        lVar.f66577d = 9823;
        ((rd5.t0) rd5.t0.f344539d).B(new ux.h0(o0Var, context, lVar.a(), str2, aVar2, strValueOf, params));
    }
}

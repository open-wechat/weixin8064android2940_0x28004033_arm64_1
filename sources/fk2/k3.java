package fk2;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class k3 {

    /* renamed from: a, reason: collision with root package name */
    public static final k3 f230412a = new k3();

    public final void a(String requestId, String str, int i16, HashMap exposeItemMap, int i17) {
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(exposeItemMap, "exposeItemMap");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String strR = wk5.i0.r(str, ",", " ", false);
        StringBuffer stringBuffer = new StringBuffer();
        long j16 = 0;
        for (com.tencent.mm.plugin.finder.search.e0 e0Var : exposeItemMap.values()) {
            if (!e0Var.f118231e) {
                e0Var.f118231e = true;
                stringBuffer.append(e0Var.f118227a);
                stringBuffer.append("#");
                stringBuffer.append(e0Var.f118229c);
                stringBuffer.append("#");
                stringBuffer.append(e0Var.f118228b);
                stringBuffer.append("#");
                stringBuffer.append(e0Var.f118230d);
                stringBuffer.append(";");
                long j17 = e0Var.f118230d;
                if (j17 < j16) {
                    j16 = j17;
                }
            }
        }
        if (stringBuffer.length() == 0) {
            return;
        }
        String str2 = requestId + ',' + strR + ',' + i16 + ',' + ((Object) stringBuffer) + ',' + i17 + ',' + (System.currentTimeMillis() - j16) + ',' + (!exposeItemMap.isEmpty() ? 1 : 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSearchReportLogic", "report18691 " + str2, null);
        ql3.f.INSTANCE.kvStat(18691, str2);
    }
}

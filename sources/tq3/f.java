package tq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import nz3.p;

/* loaded from: classes4.dex */
public final class f extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final f f366567d = new f();

    public f() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion$filterFeedList$1");
        pz3.a it = (pz3.a) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion$filterFeedList$1");
        o.g(it, "it");
        p pVarK = it.k();
        Boolean boolValueOf = Boolean.valueOf(pVarK != null && pVarK.G0() == 0);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion$filterFeedList$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPullSessionManager$Companion$filterFeedList$1");
        return boolValueOf;
    }
}

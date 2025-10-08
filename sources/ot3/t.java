package ot3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class t {
    public static final com.tencent.mm.protobuf.f a(n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("getResponseBuffer", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneEndKt");
        kotlin.jvm.internal.o.g(n1Var, "<this>");
        v0 reqResp = n1Var.getReqResp();
        if (reqResp == null) {
            SnsMethodCalculate.markEndTimeMs("getResponseBuffer", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneEndKt");
            return null;
        }
        if (!(reqResp instanceof com.tencent.mm.modelbase.o)) {
            SnsMethodCalculate.markEndTimeMs("getResponseBuffer", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneEndKt");
            return null;
        }
        com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) reqResp).f66621b.f66604a;
        SnsMethodCalculate.markEndTimeMs("getResponseBuffer", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneEndKt");
        return fVar;
    }
}

package com.tencent.mm.plugin.vlog.model;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.sight.base.ABAPrams;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import wq4.d40;

/* loaded from: classes13.dex */
public final class o {
    public o(kotlin.jvm.internal.i iVar) {
    }

    public final void a(a abaResult, d40 outputConfig) {
        List<Integer> listTransToList;
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(abaResult, "abaResult");
        kotlin.jvm.internal.o.g(outputConfig, "outputConfig");
        if (abaResult.f165466a == 0) {
            ABAPrams aBAPrams = abaResult.f165470e;
            int i18 = abaResult.f165467b;
            if (i18 > 0 && (i16 = abaResult.f165468c) > 0 && (i17 = abaResult.f165469d) > 0) {
                outputConfig.f397059i = i18;
                outputConfig.f397060m = i16;
                outputConfig.f397061n = i17;
                kotlin.jvm.internal.o.d(aBAPrams);
                outputConfig.D = aBAPrams.crf / 100.0f;
                kotlin.jvm.internal.o.d(aBAPrams);
                outputConfig.E = aBAPrams.vbvBufferSize;
                m2.j("MicroMsg.CompositionInfoConverter", "video abaResult, width:" + outputConfig.f397059i + ", height:" + outputConfig.f397060m + ", " + outputConfig.f397061n + ", crf:" + outputConfig.D + ", vbvBufferSize:" + outputConfig.E, null);
            }
            if (aBAPrams == null || (listTransToList = aBAPrams.transToList()) == null) {
                return;
            }
            outputConfig.f397067t.addAll(listTransToList);
        }
    }

    public final a b(h1 composition, VideoTransPara videoParams, int i16, int i17, boolean z16) {
        b bVar;
        kotlin.jvm.internal.o.g(composition, "composition");
        kotlin.jvm.internal.o.g(videoParams, "videoParams");
        ArrayList<i1> arrayList = composition.f165526c;
        ArrayList arrayList2 = new ArrayList();
        for (i1 i1Var : arrayList) {
            if (i1Var.f165546b == 2) {
                String str = i1Var.f165545a;
                l65.j jVar = i1Var.f165556l;
                bVar = new b(str, jVar.f296191f, jVar.f296192g);
            } else {
                bVar = null;
            }
            if (bVar != null) {
                arrayList2.add(bVar);
            }
        }
        return d.b(d.f165504a, arrayList2, videoParams, i16, i17, z16, 0, 32, null);
    }

    public final int c(int i16) {
        return i16 % 2 != 0 ? i16 - 1 : i16;
    }

    public final void d(VideoTransPara videoParams, d40 outputConfig) {
        kotlin.jvm.internal.o.g(videoParams, "videoParams");
        kotlin.jvm.internal.o.g(outputConfig, "outputConfig");
        outputConfig.f397061n = videoParams.f66756g;
        outputConfig.f397062o = videoParams.f66755f;
        outputConfig.f397063p = videoParams.f66759m;
        outputConfig.f397064q = videoParams.f66760n;
        outputConfig.f397065r = videoParams.f66761o;
        outputConfig.f397066s = videoParams.f66762p;
        outputConfig.f397068u = videoParams.f66767u;
    }
}

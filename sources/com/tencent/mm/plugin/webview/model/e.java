package com.tencent.mm.plugin.webview.model;

import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/model/e;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/plugin/webview/model/AISummarySearchLogic$RequestParams;", "Lcom/tencent/mm/plugin/webview/model/AISummarySearchLogic$ResponseWrapper;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class e implements com.tencent.mm.ipcinvoker.i<AISummarySearchLogic$RequestParams, AISummarySearchLogic$ResponseWrapper> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        AISummarySearchLogic$RequestParams requestParams = (AISummarySearchLogic$RequestParams) obj;
        kotlin.jvm.internal.o.g(requestParams, "requestParams");
        StringBuilder sb6 = new StringBuilder("start GenFTSParamsTask ");
        int i16 = requestParams.f172693d;
        sb6.append(i16);
        sb6.append(", ");
        int i17 = requestParams.f172694e;
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AISummarySearchLogic", sb6.toString(), null);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Map mapB = mh4.l2.b(i16, true, i17);
        if (rVar != null) {
            rVar.a(new AISummarySearchLogic$ResponseWrapper(mapB));
        }
    }
}

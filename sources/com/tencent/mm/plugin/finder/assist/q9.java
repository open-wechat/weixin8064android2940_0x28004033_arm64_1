package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes13.dex */
public final class q9 {
    public final void a(String exportId) {
        kotlin.jvm.internal.o.g(exportId, "exportId");
        SearchFinderViewEventNotifier$OnSearchFinderViewInfo searchFinderViewEventNotifier$OnSearchFinderViewInfo = new SearchFinderViewEventNotifier$OnSearchFinderViewInfo();
        searchFinderViewEventNotifier$OnSearchFinderViewInfo.f96503d = "onFinderFeedFocusChange";
        searchFinderViewEventNotifier$OnSearchFinderViewInfo.f96504e = "{\"currentTid\": \"" + exportId + "\"}";
        if (com.tencent.mm.pluginsdk.model.t3.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SearchFinderViewEvent", "disable tools", null);
            new p9().invoke(searchFinderViewEventNotifier$OnSearchFinderViewInfo, null);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.a3.r(com.tencent.mm.sdk.platformtools.a3.f181961b + ":tools")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SearchFinderViewEvent", "tools not exits", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SearchFinderViewEvent", "send tools", null);
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.a3.f181961b + ":tools", searchFinderViewEventNotifier$OnSearchFinderViewInfo, p9.class, null);
    }

    public final void b(String exportId) {
        kotlin.jvm.internal.o.g(exportId, "exportId");
        SearchFinderViewEventNotifier$OnSearchFinderViewInfo searchFinderViewEventNotifier$OnSearchFinderViewInfo = new SearchFinderViewEventNotifier$OnSearchFinderViewInfo();
        searchFinderViewEventNotifier$OnSearchFinderViewInfo.f96503d = "onFinderFeedNegativeFeedback";
        searchFinderViewEventNotifier$OnSearchFinderViewInfo.f96504e = "{\"currentTid\": \"" + exportId + "\"}";
        if (com.tencent.mm.pluginsdk.model.t3.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SearchFinderViewEvent", "disable tools", null);
            new p9().invoke(searchFinderViewEventNotifier$OnSearchFinderViewInfo, null);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.a3.r(com.tencent.mm.sdk.platformtools.a3.f181961b + ":tools")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SearchFinderViewEvent", "tools not exits", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SearchFinderViewEvent", "send tools", null);
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.a3.f181961b + ":tools", searchFinderViewEventNotifier$OnSearchFinderViewInfo, p9.class, null);
    }
}

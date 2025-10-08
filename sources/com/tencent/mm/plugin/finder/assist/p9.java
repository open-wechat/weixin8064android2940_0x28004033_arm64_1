package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.autogen.events.OnSearchFinderViewEvent;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import dl.an;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/assist/p9;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/finder/assist/SearchFinderViewEventNotifier$OnSearchFinderViewInfo;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
final class p9 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    /* renamed from: a */
    public void invoke(SearchFinderViewEventNotifier$OnSearchFinderViewInfo searchFinderViewEventNotifier$OnSearchFinderViewInfo, com.tencent.mm.ipcinvoker.r rVar) {
        if (searchFinderViewEventNotifier$OnSearchFinderViewInfo != null) {
            OnSearchFinderViewEvent onSearchFinderViewEvent = new OnSearchFinderViewEvent();
            String str = searchFinderViewEventNotifier$OnSearchFinderViewInfo.f96503d;
            an anVar = onSearchFinderViewEvent.f51927g;
            anVar.f212327a = str;
            anVar.f212328b = searchFinderViewEventNotifier$OnSearchFinderViewInfo.f96504e;
            onSearchFinderViewEvent.e();
            if (rVar != null) {
                rVar.a(new IPCVoid());
            }
        }
    }
}

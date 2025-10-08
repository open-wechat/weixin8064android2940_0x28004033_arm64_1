package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.feed.c00;
import com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader;
import com.tencent.mm.plugin.finder.storage.m20;

/* loaded from: classes2.dex */
public final class se extends c00 {
    public final /* synthetic */ FinderMusicTopicVideoFlowUI E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se(FinderMusicTopicVideoFlowUI finderMusicTopicVideoFlowUI, int i16, FinderTopicFeedLoader finderTopicFeedLoader) {
        super(finderMusicTopicVideoFlowUI, 2, i16, finderTopicFeedLoader);
        this.E = finderMusicTopicVideoFlowUI;
    }

    @Override // com.tencent.mm.plugin.finder.feed.c00, com.tencent.mm.plugin.finder.feed.t0
    public c75.s c() {
        final FinderMusicTopicVideoFlowUI finderMusicTopicVideoFlowUI = this.E;
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.ui.FinderMusicTopicVideoFlowUI$createPresenter$1$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return finderMusicTopicVideoFlowUI.X6() ? (type == 2 || type == 4 || type == 9 || type == 3001 || type == 3002) ? new g22.f() : new com.tencent.mm.plugin.finder.convert.l2() : new m20(this.f103190d, null, 0, null, 14, null).h(type, null, null);
            }
        };
    }
}

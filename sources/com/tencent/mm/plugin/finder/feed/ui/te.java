package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.feed.i00;
import com.tencent.mm.plugin.finder.storage.jd0;

/* loaded from: classes2.dex */
public final class te extends i00 {
    public final jd0 S;

    public te(FinderMusicTopicVideoFlowUI finderMusicTopicVideoFlowUI, int i16) {
        super(finderMusicTopicVideoFlowUI, 2, i16, false, false, null, 56, null);
        this.S = finderMusicTopicVideoFlowUI.X6() ? new g22.e() : this.R;
    }

    @Override // com.tencent.mm.plugin.finder.feed.i00, com.tencent.mm.plugin.finder.feed.j1
    public jd0 l() {
        return this.S;
    }
}

package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.view.TextModeSelectView;
import java.util.List;
import java.util.Map;

/* loaded from: classes13.dex */
public final class md implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121824a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextModeSelectView f121825b;

    public md(FinderSelectCoverUI finderSelectCoverUI, TextModeSelectView textModeSelectView) {
        this.f121824a = finderSelectCoverUI;
        this.f121825b = textModeSelectView;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l lVar = new oh5.l("video_duration_time", Integer.valueOf(this.f121824a.f121032t1));
        TextModeSelectView textModeSelectView = this.f121825b;
        Integer numValueOf = Integer.valueOf(textModeSelectView.curMode);
        List list = textModeSelectView.modeList;
        return ph5.c1.j(lVar, new oh5.l("word_style", Integer.valueOf(((Number) list.get((list.indexOf(numValueOf) + 1) % list.size())).intValue())));
    }
}

package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class ue extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMusicTopicVideoFlowUI f104790d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue(FinderMusicTopicVideoFlowUI finderMusicTopicVideoFlowUI) {
        super(0);
        this.f104790d = finderMusicTopicVideoFlowUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f104790d.getIntent().getIntExtra("KEY_INNER_TAB_TYPE", 3) == 4);
    }
}

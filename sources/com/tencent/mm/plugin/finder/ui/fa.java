package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class fa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMsgFeedDetailUI f121451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(FinderMsgFeedDetailUI finderMsgFeedDetailUI) {
        super(0);
        this.f121451d = finderMsgFeedDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f121451d.getIntent().getIntExtra("KEY_INVOKE_SOURCE_TYPE", 0));
    }
}

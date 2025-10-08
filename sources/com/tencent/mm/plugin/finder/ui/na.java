package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class na extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMsgFeedDetailUI f121852d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na(FinderMsgFeedDetailUI finderMsgFeedDetailUI) {
        super(0);
        this.f121852d = finderMsgFeedDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f121852d.getIntent().getStringExtra("key_show_thank_tips_content");
        return stringExtra == null ? "" : stringExtra;
    }
}

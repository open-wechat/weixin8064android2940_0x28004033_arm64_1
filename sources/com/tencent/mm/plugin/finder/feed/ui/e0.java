package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAllPostFeedTimeLineUI f104194d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(FinderAllPostFeedTimeLineUI finderAllPostFeedTimeLineUI) {
        super(0);
        this.f104194d = finderAllPostFeedTimeLineUI;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArrayExtra = this.f104194d.getIntent().getByteArrayExtra("KEY_POST_TIPS_BY_PASS");
        if (byteArrayExtra != null) {
            return new com.tencent.mm.protobuf.g(byteArrayExtra, 0, byteArrayExtra.length);
        }
        return null;
    }
}

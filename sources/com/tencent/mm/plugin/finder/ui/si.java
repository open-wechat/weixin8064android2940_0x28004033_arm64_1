package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class si extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122077d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f122077d = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        byte[] byteArrayExtra = this.f122077d.getIntent().getByteArrayExtra("key_share_byp_data");
        if (byteArrayExtra != null) {
            return new com.tencent.mm.protobuf.g(byteArrayExtra, 0, byteArrayExtra.length);
        }
        return null;
    }
}

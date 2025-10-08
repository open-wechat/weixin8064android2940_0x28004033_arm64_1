package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class dk extends com.tencent.mm.plugin.finder.feed.z8 {

    /* renamed from: x, reason: collision with root package name */
    public final String f121395x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk(int i16, MMActivity context, boolean z16) {
        super(i16, context, z16, false, false, 24, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f121395x = "Finder.FinderShareFeedDetailUI";
    }

    @Override // com.tencent.mm.plugin.finder.feed.z8, com.tencent.mm.plugin.finder.feed.l0
    public c75.s f() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.ui.Presenter$buildItemCoverts$1
            private final com.tencent.mm.protobuf.g getLikeBuffer() {
                MMActivity mMActivity = this.this$0.f101370d;
                if (mMActivity instanceof FinderShareFeedDetailUI) {
                    return ((FinderShareFeedDetailUI) mMActivity).D;
                }
                return null;
            }

            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 2) {
                    return new com.tencent.mm.plugin.finder.convert.ee(this.this$0, false, 0, false, 14, null);
                }
                if (type != 4) {
                    j42.k.a(this.this$0.f121395x, type);
                    return new com.tencent.mm.plugin.finder.convert.l2();
                }
                dk dkVar = this.this$0;
                return new com.tencent.mm.plugin.finder.convert.ag(dkVar.f101378o, dkVar, false, 0, false, 28, null);
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.feed.l0
    public String s() {
        return this.f121395x;
    }
}

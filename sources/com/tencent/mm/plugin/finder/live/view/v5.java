package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes10.dex */
public final class v5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveEmojiView f110327d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(FinderLiveEmojiView finderLiveEmojiView) {
        super(2);
        this.f110327d = finderLiveEmojiView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        Long l16 = (Long) obj2;
        di5.p downloadListener = this.f110327d.getDownloadListener();
        if (downloadListener != null) {
            kotlin.jvm.internal.o.d(bool);
            kotlin.jvm.internal.o.d(l16);
            downloadListener.invoke(bool, l16);
        }
        return oh5.f0.f319900a;
    }
}

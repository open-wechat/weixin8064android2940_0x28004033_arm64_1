package com.tencent.mm.plugin.finder.feed.model;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Long;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
final class BaseFinderFeedLoader$updateCommentRecommend$1 extends kotlin.jvm.internal.q implements di5.l {
    final /* synthetic */ long $commentId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFinderFeedLoader$updateCommentRecommend$1(long j16) {
        super(1);
        this.$commentId = j16;
    }

    @Override // di5.l
    public final Boolean invoke(Long l16) {
        return Boolean.valueOf(l16 != null && l16.longValue() == this.$commentId);
    }
}

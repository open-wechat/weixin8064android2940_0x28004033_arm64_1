package com.tencent.pigeon.mm_foundation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/FinderFeedLaunchRequest;", "", "feedId", "", "nonceId", "", "(JLjava/lang/String;)V", "getFeedId", "()J", "getNonceId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class FinderFeedLaunchRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long feedId;
    private final String nonceId;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/FinderFeedLaunchRequest$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/mm_foundation/FinderFeedLaunchRequest;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FinderFeedLaunchRequest fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            if (obj instanceof Integer) {
                jLongValue = ((Number) obj).intValue();
            } else {
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj).longValue();
            }
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            return new FinderFeedLaunchRequest(jLongValue, (String) obj2);
        }
    }

    public FinderFeedLaunchRequest(long j16, String nonceId) {
        o.g(nonceId, "nonceId");
        this.feedId = j16;
        this.nonceId = nonceId;
    }

    public static /* synthetic */ FinderFeedLaunchRequest copy$default(FinderFeedLaunchRequest finderFeedLaunchRequest, long j16, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = finderFeedLaunchRequest.feedId;
        }
        if ((i16 & 2) != 0) {
            str = finderFeedLaunchRequest.nonceId;
        }
        return finderFeedLaunchRequest.copy(j16, str);
    }

    /* renamed from: component1, reason: from getter */
    public final long getFeedId() {
        return this.feedId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNonceId() {
        return this.nonceId;
    }

    public final FinderFeedLaunchRequest copy(long feedId, String nonceId) {
        o.g(nonceId, "nonceId");
        return new FinderFeedLaunchRequest(feedId, nonceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderFeedLaunchRequest)) {
            return false;
        }
        FinderFeedLaunchRequest finderFeedLaunchRequest = (FinderFeedLaunchRequest) other;
        return this.feedId == finderFeedLaunchRequest.feedId && o.b(this.nonceId, finderFeedLaunchRequest.nonceId);
    }

    public final long getFeedId() {
        return this.feedId;
    }

    public final String getNonceId() {
        return this.nonceId;
    }

    public int hashCode() {
        return (Long.hashCode(this.feedId) * 31) + this.nonceId.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.feedId), this.nonceId);
    }

    public String toString() {
        return "FinderFeedLaunchRequest(feedId=" + this.feedId + ", nonceId=" + this.nonceId + ')';
    }
}

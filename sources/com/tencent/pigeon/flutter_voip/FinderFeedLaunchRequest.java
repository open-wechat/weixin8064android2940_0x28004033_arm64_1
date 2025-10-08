package com.tencent.pigeon.flutter_voip;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018J\t\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/FinderFeedLaunchRequest;", "", "feedId", "", "nonceId", "", "fromRingtone", "", "(JLjava/lang/String;Z)V", "getFeedId", "()J", "getFromRingtone", "()Z", "getNonceId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class FinderFeedLaunchRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long feedId;
    private final boolean fromRingtone;
    private final String nonceId;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/FinderFeedLaunchRequest$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_voip/FinderFeedLaunchRequest;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            return new FinderFeedLaunchRequest(jLongValue, (String) obj2, ((Boolean) obj3).booleanValue());
        }
    }

    public FinderFeedLaunchRequest(long j16, String nonceId, boolean z16) {
        o.g(nonceId, "nonceId");
        this.feedId = j16;
        this.nonceId = nonceId;
        this.fromRingtone = z16;
    }

    public static /* synthetic */ FinderFeedLaunchRequest copy$default(FinderFeedLaunchRequest finderFeedLaunchRequest, long j16, String str, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = finderFeedLaunchRequest.feedId;
        }
        if ((i16 & 2) != 0) {
            str = finderFeedLaunchRequest.nonceId;
        }
        if ((i16 & 4) != 0) {
            z16 = finderFeedLaunchRequest.fromRingtone;
        }
        return finderFeedLaunchRequest.copy(j16, str, z16);
    }

    /* renamed from: component1, reason: from getter */
    public final long getFeedId() {
        return this.feedId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNonceId() {
        return this.nonceId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getFromRingtone() {
        return this.fromRingtone;
    }

    public final FinderFeedLaunchRequest copy(long feedId, String nonceId, boolean fromRingtone) {
        o.g(nonceId, "nonceId");
        return new FinderFeedLaunchRequest(feedId, nonceId, fromRingtone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderFeedLaunchRequest)) {
            return false;
        }
        FinderFeedLaunchRequest finderFeedLaunchRequest = (FinderFeedLaunchRequest) other;
        return this.feedId == finderFeedLaunchRequest.feedId && o.b(this.nonceId, finderFeedLaunchRequest.nonceId) && this.fromRingtone == finderFeedLaunchRequest.fromRingtone;
    }

    public final long getFeedId() {
        return this.feedId;
    }

    public final boolean getFromRingtone() {
        return this.fromRingtone;
    }

    public final String getNonceId() {
        return this.nonceId;
    }

    public int hashCode() {
        return (((Long.hashCode(this.feedId) * 31) + this.nonceId.hashCode()) * 31) + Boolean.hashCode(this.fromRingtone);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.feedId), this.nonceId, Boolean.valueOf(this.fromRingtone));
    }

    public String toString() {
        return "FinderFeedLaunchRequest(feedId=" + this.feedId + ", nonceId=" + this.nonceId + ", fromRingtone=" + this.fromRingtone + ')';
    }
}

package com.tencent.pigeon.finder;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u00c6\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/pigeon/finder/FinderDislikeReasonFetchResult;", "", "dislikeReasonFetching", "", "dislikeReasonFetchFailed", "dislikeReasonsBuffers", "", "", "(ZZLjava/util/List;)V", "getDislikeReasonFetchFailed", "()Z", "getDislikeReasonFetching", "getDislikeReasonsBuffers", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toList", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class FinderDislikeReasonFetchResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean dislikeReasonFetchFailed;
    private final boolean dislikeReasonFetching;
    private final List<byte[]> dislikeReasonsBuffers;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/finder/FinderDislikeReasonFetchResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/finder/FinderDislikeReasonFetchResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FinderDislikeReasonFetchResult fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            return new FinderDislikeReasonFetchResult(zBooleanValue, ((Boolean) obj2).booleanValue(), (List) list.get(2));
        }
    }

    public FinderDislikeReasonFetchResult(boolean z16, boolean z17, List<byte[]> list) {
        this.dislikeReasonFetching = z16;
        this.dislikeReasonFetchFailed = z17;
        this.dislikeReasonsBuffers = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FinderDislikeReasonFetchResult copy$default(FinderDislikeReasonFetchResult finderDislikeReasonFetchResult, boolean z16, boolean z17, List list, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = finderDislikeReasonFetchResult.dislikeReasonFetching;
        }
        if ((i16 & 2) != 0) {
            z17 = finderDislikeReasonFetchResult.dislikeReasonFetchFailed;
        }
        if ((i16 & 4) != 0) {
            list = finderDislikeReasonFetchResult.dislikeReasonsBuffers;
        }
        return finderDislikeReasonFetchResult.copy(z16, z17, list);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getDislikeReasonFetching() {
        return this.dislikeReasonFetching;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getDislikeReasonFetchFailed() {
        return this.dislikeReasonFetchFailed;
    }

    public final List<byte[]> component3() {
        return this.dislikeReasonsBuffers;
    }

    public final FinderDislikeReasonFetchResult copy(boolean dislikeReasonFetching, boolean dislikeReasonFetchFailed, List<byte[]> dislikeReasonsBuffers) {
        return new FinderDislikeReasonFetchResult(dislikeReasonFetching, dislikeReasonFetchFailed, dislikeReasonsBuffers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderDislikeReasonFetchResult)) {
            return false;
        }
        FinderDislikeReasonFetchResult finderDislikeReasonFetchResult = (FinderDislikeReasonFetchResult) other;
        return this.dislikeReasonFetching == finderDislikeReasonFetchResult.dislikeReasonFetching && this.dislikeReasonFetchFailed == finderDislikeReasonFetchResult.dislikeReasonFetchFailed && o.b(this.dislikeReasonsBuffers, finderDislikeReasonFetchResult.dislikeReasonsBuffers);
    }

    public final boolean getDislikeReasonFetchFailed() {
        return this.dislikeReasonFetchFailed;
    }

    public final boolean getDislikeReasonFetching() {
        return this.dislikeReasonFetching;
    }

    public final List<byte[]> getDislikeReasonsBuffers() {
        return this.dislikeReasonsBuffers;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.dislikeReasonFetching) * 31) + Boolean.hashCode(this.dislikeReasonFetchFailed)) * 31;
        List<byte[]> list = this.dislikeReasonsBuffers;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final List<Object> toList() {
        return c0.i(Boolean.valueOf(this.dislikeReasonFetching), Boolean.valueOf(this.dislikeReasonFetchFailed), this.dislikeReasonsBuffers);
    }

    public String toString() {
        return "FinderDislikeReasonFetchResult(dislikeReasonFetching=" + this.dislikeReasonFetching + ", dislikeReasonFetchFailed=" + this.dislikeReasonFetchFailed + ", dislikeReasonsBuffers=" + this.dislikeReasonsBuffers + ')';
    }

    public /* synthetic */ FinderDislikeReasonFetchResult(boolean z16, boolean z17, List list, int i16, i iVar) {
        this(z16, z17, (i16 & 4) != 0 ? null : list);
    }
}

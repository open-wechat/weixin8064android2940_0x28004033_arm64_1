package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizShareResult;", "", "totalCount", "", "successCount", "(Ljava/lang/Long;Ljava/lang/Long;)V", "getSuccessCount", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTotalCount", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/Long;)Lcom/tencent/pigeon/biz_base/BizShareResult;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizShareResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long successCount;
    private final Long totalCount;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizShareResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/BizShareResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizShareResult fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(1);
            return new BizShareResult(lValueOf, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2);
        }
    }

    public BizShareResult() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ BizShareResult copy$default(BizShareResult bizShareResult, Long l16, Long l17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = bizShareResult.totalCount;
        }
        if ((i16 & 2) != 0) {
            l17 = bizShareResult.successCount;
        }
        return bizShareResult.copy(l16, l17);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getTotalCount() {
        return this.totalCount;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getSuccessCount() {
        return this.successCount;
    }

    public final BizShareResult copy(Long totalCount, Long successCount) {
        return new BizShareResult(totalCount, successCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizShareResult)) {
            return false;
        }
        BizShareResult bizShareResult = (BizShareResult) other;
        return o.b(this.totalCount, bizShareResult.totalCount) && o.b(this.successCount, bizShareResult.successCount);
    }

    public final Long getSuccessCount() {
        return this.successCount;
    }

    public final Long getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        Long l16 = this.totalCount;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        Long l17 = this.successCount;
        return iHashCode + (l17 != null ? l17.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.totalCount, this.successCount);
    }

    public String toString() {
        return "BizShareResult(totalCount=" + this.totalCount + ", successCount=" + this.successCount + ')';
    }

    public BizShareResult(Long l16, Long l17) {
        this.totalCount = l16;
        this.successCount = l17;
    }

    public /* synthetic */ BizShareResult(Long l16, Long l17, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : l17);
    }
}

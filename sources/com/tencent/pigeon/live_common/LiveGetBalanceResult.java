package com.tencent.pigeon.live_common;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oa.b;
import ph5.c0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveGetBalanceResult;", "", "number", "", b.SUCCESS, "", "(Ljava/lang/Long;Ljava/lang/Boolean;)V", "getNumber", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/Boolean;)Lcom/tencent/pigeon/live_common/LiveGetBalanceResult;", "equals", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class LiveGetBalanceResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long number;
    private final Boolean success;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveGetBalanceResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/live_common/LiveGetBalanceResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiveGetBalanceResult fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            return new LiveGetBalanceResult(obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj, (Boolean) list.get(1));
        }
    }

    public LiveGetBalanceResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ LiveGetBalanceResult copy$default(LiveGetBalanceResult liveGetBalanceResult, Long l16, Boolean bool, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = liveGetBalanceResult.number;
        }
        if ((i16 & 2) != 0) {
            bool = liveGetBalanceResult.success;
        }
        return liveGetBalanceResult.copy(l16, bool);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getNumber() {
        return this.number;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    public final LiveGetBalanceResult copy(Long number, Boolean success) {
        return new LiveGetBalanceResult(number, success);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveGetBalanceResult)) {
            return false;
        }
        LiveGetBalanceResult liveGetBalanceResult = (LiveGetBalanceResult) other;
        return o.b(this.number, liveGetBalanceResult.number) && o.b(this.success, liveGetBalanceResult.success);
    }

    public final Long getNumber() {
        return this.number;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        Long l16 = this.number;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        Boolean bool = this.success;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.number, this.success);
    }

    public String toString() {
        return "LiveGetBalanceResult(number=" + this.number + ", success=" + this.success + ')';
    }

    public LiveGetBalanceResult(Long l16, Boolean bool) {
        this.number = l16;
        this.success = bool;
    }

    public /* synthetic */ LiveGetBalanceResult(Long l16, Boolean bool, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : bool);
    }
}

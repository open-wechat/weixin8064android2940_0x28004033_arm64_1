package com.tencent.pigeon.live_common;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.b0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinResult;", "", "status", "Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinResultStatus;", "(Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinResultStatus;)V", "getStatus", "()Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinResultStatus;", "component1", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class LiveWeCoinBuyCoinResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LiveWeCoinBuyCoinResultStatus status;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiveWeCoinBuyCoinResult fromList(List<? extends Object> list) {
            LiveWeCoinBuyCoinResultStatus liveWeCoinBuyCoinResultStatusOfRaw;
            o.g(list, "list");
            Integer num = (Integer) list.get(0);
            if (num != null) {
                liveWeCoinBuyCoinResultStatusOfRaw = LiveWeCoinBuyCoinResultStatus.INSTANCE.ofRaw(num.intValue());
            } else {
                liveWeCoinBuyCoinResultStatusOfRaw = null;
            }
            return new LiveWeCoinBuyCoinResult(liveWeCoinBuyCoinResultStatusOfRaw);
        }
    }

    public LiveWeCoinBuyCoinResult() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ LiveWeCoinBuyCoinResult copy$default(LiveWeCoinBuyCoinResult liveWeCoinBuyCoinResult, LiveWeCoinBuyCoinResultStatus liveWeCoinBuyCoinResultStatus, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            liveWeCoinBuyCoinResultStatus = liveWeCoinBuyCoinResult.status;
        }
        return liveWeCoinBuyCoinResult.copy(liveWeCoinBuyCoinResultStatus);
    }

    /* renamed from: component1, reason: from getter */
    public final LiveWeCoinBuyCoinResultStatus getStatus() {
        return this.status;
    }

    public final LiveWeCoinBuyCoinResult copy(LiveWeCoinBuyCoinResultStatus status) {
        return new LiveWeCoinBuyCoinResult(status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LiveWeCoinBuyCoinResult) && this.status == ((LiveWeCoinBuyCoinResult) other).status;
    }

    public final LiveWeCoinBuyCoinResultStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        LiveWeCoinBuyCoinResultStatus liveWeCoinBuyCoinResultStatus = this.status;
        if (liveWeCoinBuyCoinResultStatus == null) {
            return 0;
        }
        return liveWeCoinBuyCoinResultStatus.hashCode();
    }

    public final List<Object> toList() {
        LiveWeCoinBuyCoinResultStatus liveWeCoinBuyCoinResultStatus = this.status;
        return b0.c(liveWeCoinBuyCoinResultStatus != null ? Integer.valueOf(liveWeCoinBuyCoinResultStatus.getRaw()) : null);
    }

    public String toString() {
        return "LiveWeCoinBuyCoinResult(status=" + this.status + ')';
    }

    public LiveWeCoinBuyCoinResult(LiveWeCoinBuyCoinResultStatus liveWeCoinBuyCoinResultStatus) {
        this.status = liveWeCoinBuyCoinResultStatus;
    }

    public /* synthetic */ LiveWeCoinBuyCoinResult(LiveWeCoinBuyCoinResultStatus liveWeCoinBuyCoinResultStatus, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : liveWeCoinBuyCoinResultStatus);
    }
}

package com.tencent.pigeon.live_common;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeResult;", "", "status", "Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeResultStatus;", "data", "Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeSuccessResult;", "error", "Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeError;", "(Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeResultStatus;Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeSuccessResult;Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeError;)V", "getData", "()Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeSuccessResult;", "getError", "()Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeError;", "getStatus", "()Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeResultStatus;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class LiveWeCoinConsumeResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LiveWeCoinConsumeSuccessResult data;
    private final LiveWeCoinConsumeError error;
    private final LiveWeCoinConsumeResultStatus status;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiveWeCoinConsumeResult fromList(List<? extends Object> list) {
            o.g(list, "list");
            Integer num = (Integer) list.get(0);
            LiveWeCoinConsumeResultStatus liveWeCoinConsumeResultStatusOfRaw = num != null ? LiveWeCoinConsumeResultStatus.INSTANCE.ofRaw(num.intValue()) : null;
            List<? extends Object> list2 = (List) list.get(1);
            LiveWeCoinConsumeSuccessResult liveWeCoinConsumeSuccessResultFromList = list2 != null ? LiveWeCoinConsumeSuccessResult.INSTANCE.fromList(list2) : null;
            List<? extends Object> list3 = (List) list.get(2);
            return new LiveWeCoinConsumeResult(liveWeCoinConsumeResultStatusOfRaw, liveWeCoinConsumeSuccessResultFromList, list3 != null ? LiveWeCoinConsumeError.INSTANCE.fromList(list3) : null);
        }
    }

    public LiveWeCoinConsumeResult() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ LiveWeCoinConsumeResult copy$default(LiveWeCoinConsumeResult liveWeCoinConsumeResult, LiveWeCoinConsumeResultStatus liveWeCoinConsumeResultStatus, LiveWeCoinConsumeSuccessResult liveWeCoinConsumeSuccessResult, LiveWeCoinConsumeError liveWeCoinConsumeError, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            liveWeCoinConsumeResultStatus = liveWeCoinConsumeResult.status;
        }
        if ((i16 & 2) != 0) {
            liveWeCoinConsumeSuccessResult = liveWeCoinConsumeResult.data;
        }
        if ((i16 & 4) != 0) {
            liveWeCoinConsumeError = liveWeCoinConsumeResult.error;
        }
        return liveWeCoinConsumeResult.copy(liveWeCoinConsumeResultStatus, liveWeCoinConsumeSuccessResult, liveWeCoinConsumeError);
    }

    /* renamed from: component1, reason: from getter */
    public final LiveWeCoinConsumeResultStatus getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final LiveWeCoinConsumeSuccessResult getData() {
        return this.data;
    }

    /* renamed from: component3, reason: from getter */
    public final LiveWeCoinConsumeError getError() {
        return this.error;
    }

    public final LiveWeCoinConsumeResult copy(LiveWeCoinConsumeResultStatus status, LiveWeCoinConsumeSuccessResult data, LiveWeCoinConsumeError error) {
        return new LiveWeCoinConsumeResult(status, data, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveWeCoinConsumeResult)) {
            return false;
        }
        LiveWeCoinConsumeResult liveWeCoinConsumeResult = (LiveWeCoinConsumeResult) other;
        return this.status == liveWeCoinConsumeResult.status && o.b(this.data, liveWeCoinConsumeResult.data) && o.b(this.error, liveWeCoinConsumeResult.error);
    }

    public final LiveWeCoinConsumeSuccessResult getData() {
        return this.data;
    }

    public final LiveWeCoinConsumeError getError() {
        return this.error;
    }

    public final LiveWeCoinConsumeResultStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        LiveWeCoinConsumeResultStatus liveWeCoinConsumeResultStatus = this.status;
        int iHashCode = (liveWeCoinConsumeResultStatus == null ? 0 : liveWeCoinConsumeResultStatus.hashCode()) * 31;
        LiveWeCoinConsumeSuccessResult liveWeCoinConsumeSuccessResult = this.data;
        int iHashCode2 = (iHashCode + (liveWeCoinConsumeSuccessResult == null ? 0 : liveWeCoinConsumeSuccessResult.hashCode())) * 31;
        LiveWeCoinConsumeError liveWeCoinConsumeError = this.error;
        return iHashCode2 + (liveWeCoinConsumeError != null ? liveWeCoinConsumeError.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[3];
        LiveWeCoinConsumeResultStatus liveWeCoinConsumeResultStatus = this.status;
        objArr[0] = liveWeCoinConsumeResultStatus != null ? Integer.valueOf(liveWeCoinConsumeResultStatus.getRaw()) : null;
        LiveWeCoinConsumeSuccessResult liveWeCoinConsumeSuccessResult = this.data;
        objArr[1] = liveWeCoinConsumeSuccessResult != null ? liveWeCoinConsumeSuccessResult.toList() : null;
        LiveWeCoinConsumeError liveWeCoinConsumeError = this.error;
        objArr[2] = liveWeCoinConsumeError != null ? liveWeCoinConsumeError.toList() : null;
        return c0.i(objArr);
    }

    public String toString() {
        return "LiveWeCoinConsumeResult(status=" + this.status + ", data=" + this.data + ", error=" + this.error + ')';
    }

    public LiveWeCoinConsumeResult(LiveWeCoinConsumeResultStatus liveWeCoinConsumeResultStatus, LiveWeCoinConsumeSuccessResult liveWeCoinConsumeSuccessResult, LiveWeCoinConsumeError liveWeCoinConsumeError) {
        this.status = liveWeCoinConsumeResultStatus;
        this.data = liveWeCoinConsumeSuccessResult;
        this.error = liveWeCoinConsumeError;
    }

    public /* synthetic */ LiveWeCoinConsumeResult(LiveWeCoinConsumeResultStatus liveWeCoinConsumeResultStatus, LiveWeCoinConsumeSuccessResult liveWeCoinConsumeSuccessResult, LiveWeCoinConsumeError liveWeCoinConsumeError, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : liveWeCoinConsumeResultStatus, (i16 & 2) != 0 ? null : liveWeCoinConsumeSuccessResult, (i16 & 4) != 0 ? null : liveWeCoinConsumeError);
    }
}

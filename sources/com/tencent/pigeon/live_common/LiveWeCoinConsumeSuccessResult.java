package com.tencent.pigeon.live_common;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.b0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeSuccessResult;", "", "balance", "", "(Ljava/lang/Long;)V", "getBalance", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "copy", "(Ljava/lang/Long;)Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeSuccessResult;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class LiveWeCoinConsumeSuccessResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long balance;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeSuccessResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeSuccessResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiveWeCoinConsumeSuccessResult fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            return new LiveWeCoinConsumeSuccessResult(obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj);
        }
    }

    public LiveWeCoinConsumeSuccessResult() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ LiveWeCoinConsumeSuccessResult copy$default(LiveWeCoinConsumeSuccessResult liveWeCoinConsumeSuccessResult, Long l16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = liveWeCoinConsumeSuccessResult.balance;
        }
        return liveWeCoinConsumeSuccessResult.copy(l16);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getBalance() {
        return this.balance;
    }

    public final LiveWeCoinConsumeSuccessResult copy(Long balance) {
        return new LiveWeCoinConsumeSuccessResult(balance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LiveWeCoinConsumeSuccessResult) && o.b(this.balance, ((LiveWeCoinConsumeSuccessResult) other).balance);
    }

    public final Long getBalance() {
        return this.balance;
    }

    public int hashCode() {
        Long l16 = this.balance;
        if (l16 == null) {
            return 0;
        }
        return l16.hashCode();
    }

    public final List<Object> toList() {
        return b0.c(this.balance);
    }

    public String toString() {
        return "LiveWeCoinConsumeSuccessResult(balance=" + this.balance + ')';
    }

    public LiveWeCoinConsumeSuccessResult(Long l16) {
        this.balance = l16;
    }

    public /* synthetic */ LiveWeCoinConsumeSuccessResult(Long l16, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16);
    }
}

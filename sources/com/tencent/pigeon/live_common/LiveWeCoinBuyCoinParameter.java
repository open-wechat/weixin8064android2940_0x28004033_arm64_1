package com.tencent.pigeon.live_common;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\r\u0010\t\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinParameter;", "", "businessId", "", "consumeMode", "Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinMode;", "diffWecoinCount", "(Ljava/lang/Long;Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinMode;Ljava/lang/Long;)V", "getBusinessId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getConsumeMode", "()Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinMode;", "getDiffWecoinCount", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinMode;Ljava/lang/Long;)Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinParameter;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class LiveWeCoinBuyCoinParameter {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long businessId;
    private final LiveWeCoinBuyCoinMode consumeMode;
    private final Long diffWecoinCount;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinParameter$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/live_common/LiveWeCoinBuyCoinParameter;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiveWeCoinBuyCoinParameter fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Integer num = (Integer) list.get(1);
            LiveWeCoinBuyCoinMode liveWeCoinBuyCoinModeOfRaw = num != null ? LiveWeCoinBuyCoinMode.INSTANCE.ofRaw(num.intValue()) : null;
            Object obj2 = list.get(2);
            return new LiveWeCoinBuyCoinParameter(lValueOf, liveWeCoinBuyCoinModeOfRaw, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2);
        }
    }

    public LiveWeCoinBuyCoinParameter() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ LiveWeCoinBuyCoinParameter copy$default(LiveWeCoinBuyCoinParameter liveWeCoinBuyCoinParameter, Long l16, LiveWeCoinBuyCoinMode liveWeCoinBuyCoinMode, Long l17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = liveWeCoinBuyCoinParameter.businessId;
        }
        if ((i16 & 2) != 0) {
            liveWeCoinBuyCoinMode = liveWeCoinBuyCoinParameter.consumeMode;
        }
        if ((i16 & 4) != 0) {
            l17 = liveWeCoinBuyCoinParameter.diffWecoinCount;
        }
        return liveWeCoinBuyCoinParameter.copy(l16, liveWeCoinBuyCoinMode, l17);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getBusinessId() {
        return this.businessId;
    }

    /* renamed from: component2, reason: from getter */
    public final LiveWeCoinBuyCoinMode getConsumeMode() {
        return this.consumeMode;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getDiffWecoinCount() {
        return this.diffWecoinCount;
    }

    public final LiveWeCoinBuyCoinParameter copy(Long businessId, LiveWeCoinBuyCoinMode consumeMode, Long diffWecoinCount) {
        return new LiveWeCoinBuyCoinParameter(businessId, consumeMode, diffWecoinCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveWeCoinBuyCoinParameter)) {
            return false;
        }
        LiveWeCoinBuyCoinParameter liveWeCoinBuyCoinParameter = (LiveWeCoinBuyCoinParameter) other;
        return o.b(this.businessId, liveWeCoinBuyCoinParameter.businessId) && this.consumeMode == liveWeCoinBuyCoinParameter.consumeMode && o.b(this.diffWecoinCount, liveWeCoinBuyCoinParameter.diffWecoinCount);
    }

    public final Long getBusinessId() {
        return this.businessId;
    }

    public final LiveWeCoinBuyCoinMode getConsumeMode() {
        return this.consumeMode;
    }

    public final Long getDiffWecoinCount() {
        return this.diffWecoinCount;
    }

    public int hashCode() {
        Long l16 = this.businessId;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        LiveWeCoinBuyCoinMode liveWeCoinBuyCoinMode = this.consumeMode;
        int iHashCode2 = (iHashCode + (liveWeCoinBuyCoinMode == null ? 0 : liveWeCoinBuyCoinMode.hashCode())) * 31;
        Long l17 = this.diffWecoinCount;
        return iHashCode2 + (l17 != null ? l17.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[3];
        objArr[0] = this.businessId;
        LiveWeCoinBuyCoinMode liveWeCoinBuyCoinMode = this.consumeMode;
        objArr[1] = liveWeCoinBuyCoinMode != null ? Integer.valueOf(liveWeCoinBuyCoinMode.getRaw()) : null;
        objArr[2] = this.diffWecoinCount;
        return c0.i(objArr);
    }

    public String toString() {
        return "LiveWeCoinBuyCoinParameter(businessId=" + this.businessId + ", consumeMode=" + this.consumeMode + ", diffWecoinCount=" + this.diffWecoinCount + ')';
    }

    public LiveWeCoinBuyCoinParameter(Long l16, LiveWeCoinBuyCoinMode liveWeCoinBuyCoinMode, Long l17) {
        this.businessId = l16;
        this.consumeMode = liveWeCoinBuyCoinMode;
        this.diffWecoinCount = l17;
    }

    public /* synthetic */ LiveWeCoinBuyCoinParameter(Long l16, LiveWeCoinBuyCoinMode liveWeCoinBuyCoinMode, Long l17, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : liveWeCoinBuyCoinMode, (i16 & 4) != 0 ? null : l17);
    }
}

package com.tencent.pigeon.flutter_voip;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.b0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/FpsParams;", "", "slowFrameRate", "", "(D)V", "getSlowFrameRate", "()D", "component1", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class FpsParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final double slowFrameRate;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/FpsParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_voip/FpsParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FpsParams fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.Double");
            return new FpsParams(((Double) obj).doubleValue());
        }
    }

    public FpsParams(double d16) {
        this.slowFrameRate = d16;
    }

    public static /* synthetic */ FpsParams copy$default(FpsParams fpsParams, double d16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            d16 = fpsParams.slowFrameRate;
        }
        return fpsParams.copy(d16);
    }

    /* renamed from: component1, reason: from getter */
    public final double getSlowFrameRate() {
        return this.slowFrameRate;
    }

    public final FpsParams copy(double slowFrameRate) {
        return new FpsParams(slowFrameRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FpsParams) && Double.compare(this.slowFrameRate, ((FpsParams) other).slowFrameRate) == 0;
    }

    public final double getSlowFrameRate() {
        return this.slowFrameRate;
    }

    public int hashCode() {
        return Double.hashCode(this.slowFrameRate);
    }

    public final List<Object> toList() {
        return b0.c(Double.valueOf(this.slowFrameRate));
    }

    public String toString() {
        return "FpsParams(slowFrameRate=" + this.slowFrameRate + ')';
    }
}

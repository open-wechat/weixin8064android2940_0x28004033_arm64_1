package com.tencent.pigeon.flutter_thumb_player;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSeekParams;", "", "playerId", "", "timeMs", "isManualSeek", "", "(JJZ)V", "()Z", "getPlayerId", "()J", "getTimeMs", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TPPlayerSeekParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isManualSeek;
    private final long playerId;
    private final long timeMs;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSeekParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSeekParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TPPlayerSeekParams fromList(List<? extends Object> list) {
            long jLongValue;
            long jLongValue2;
            o.g(list, "list");
            Object obj = list.get(0);
            if (obj instanceof Integer) {
                jLongValue = ((Number) obj).intValue();
            } else {
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj).longValue();
            }
            long j16 = jLongValue;
            Object obj2 = list.get(1);
            if (obj2 instanceof Integer) {
                jLongValue2 = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj2).longValue();
            }
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            return new TPPlayerSeekParams(j16, jLongValue2, ((Boolean) obj3).booleanValue());
        }
    }

    public TPPlayerSeekParams(long j16, long j17, boolean z16) {
        this.playerId = j16;
        this.timeMs = j17;
        this.isManualSeek = z16;
    }

    public static /* synthetic */ TPPlayerSeekParams copy$default(TPPlayerSeekParams tPPlayerSeekParams, long j16, long j17, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = tPPlayerSeekParams.playerId;
        }
        long j18 = j16;
        if ((i16 & 2) != 0) {
            j17 = tPPlayerSeekParams.timeMs;
        }
        long j19 = j17;
        if ((i16 & 4) != 0) {
            z16 = tPPlayerSeekParams.isManualSeek;
        }
        return tPPlayerSeekParams.copy(j18, j19, z16);
    }

    /* renamed from: component1, reason: from getter */
    public final long getPlayerId() {
        return this.playerId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTimeMs() {
        return this.timeMs;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsManualSeek() {
        return this.isManualSeek;
    }

    public final TPPlayerSeekParams copy(long playerId, long timeMs, boolean isManualSeek) {
        return new TPPlayerSeekParams(playerId, timeMs, isManualSeek);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TPPlayerSeekParams)) {
            return false;
        }
        TPPlayerSeekParams tPPlayerSeekParams = (TPPlayerSeekParams) other;
        return this.playerId == tPPlayerSeekParams.playerId && this.timeMs == tPPlayerSeekParams.timeMs && this.isManualSeek == tPPlayerSeekParams.isManualSeek;
    }

    public final long getPlayerId() {
        return this.playerId;
    }

    public final long getTimeMs() {
        return this.timeMs;
    }

    public int hashCode() {
        return (((Long.hashCode(this.playerId) * 31) + Long.hashCode(this.timeMs)) * 31) + Boolean.hashCode(this.isManualSeek);
    }

    public final boolean isManualSeek() {
        return this.isManualSeek;
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.playerId), Long.valueOf(this.timeMs), Boolean.valueOf(this.isManualSeek));
    }

    public String toString() {
        return "TPPlayerSeekParams(playerId=" + this.playerId + ", timeMs=" + this.timeMs + ", isManualSeek=" + this.isManualSeek + ')';
    }
}

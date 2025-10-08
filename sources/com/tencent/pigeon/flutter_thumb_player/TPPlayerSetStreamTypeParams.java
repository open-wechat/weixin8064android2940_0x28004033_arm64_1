package com.tencent.pigeon.flutter_thumb_player;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSetStreamTypeParams;", "", "playerId", "", "streamType", "(JJ)V", "getPlayerId", "()J", "getStreamType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class TPPlayerSetStreamTypeParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long playerId;
    private final long streamType;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSetStreamTypeParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSetStreamTypeParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TPPlayerSetStreamTypeParams fromList(List<? extends Object> list) {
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
            Object obj2 = list.get(1);
            if (obj2 instanceof Integer) {
                jLongValue2 = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj2).longValue();
            }
            return new TPPlayerSetStreamTypeParams(jLongValue, jLongValue2);
        }
    }

    public TPPlayerSetStreamTypeParams(long j16, long j17) {
        this.playerId = j16;
        this.streamType = j17;
    }

    public static /* synthetic */ TPPlayerSetStreamTypeParams copy$default(TPPlayerSetStreamTypeParams tPPlayerSetStreamTypeParams, long j16, long j17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = tPPlayerSetStreamTypeParams.playerId;
        }
        if ((i16 & 2) != 0) {
            j17 = tPPlayerSetStreamTypeParams.streamType;
        }
        return tPPlayerSetStreamTypeParams.copy(j16, j17);
    }

    /* renamed from: component1, reason: from getter */
    public final long getPlayerId() {
        return this.playerId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getStreamType() {
        return this.streamType;
    }

    public final TPPlayerSetStreamTypeParams copy(long playerId, long streamType) {
        return new TPPlayerSetStreamTypeParams(playerId, streamType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TPPlayerSetStreamTypeParams)) {
            return false;
        }
        TPPlayerSetStreamTypeParams tPPlayerSetStreamTypeParams = (TPPlayerSetStreamTypeParams) other;
        return this.playerId == tPPlayerSetStreamTypeParams.playerId && this.streamType == tPPlayerSetStreamTypeParams.streamType;
    }

    public final long getPlayerId() {
        return this.playerId;
    }

    public final long getStreamType() {
        return this.streamType;
    }

    public int hashCode() {
        return (Long.hashCode(this.playerId) * 31) + Long.hashCode(this.streamType);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.playerId), Long.valueOf(this.streamType));
    }

    public String toString() {
        return "TPPlayerSetStreamTypeParams(playerId=" + this.playerId + ", streamType=" + this.streamType + ')';
    }
}

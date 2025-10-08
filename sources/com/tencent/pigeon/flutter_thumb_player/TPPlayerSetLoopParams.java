package com.tencent.pigeon.flutter_thumb_player;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSetLoopParams;", "", "playerId", "", "loop", "", "(JZ)V", "getLoop", "()Z", "getPlayerId", "()J", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TPPlayerSetLoopParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean loop;
    private final long playerId;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSetLoopParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSetLoopParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TPPlayerSetLoopParams fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            if (obj instanceof Integer) {
                jLongValue = ((Number) obj).intValue();
            } else {
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj).longValue();
            }
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            return new TPPlayerSetLoopParams(jLongValue, ((Boolean) obj2).booleanValue());
        }
    }

    public TPPlayerSetLoopParams(long j16, boolean z16) {
        this.playerId = j16;
        this.loop = z16;
    }

    public static /* synthetic */ TPPlayerSetLoopParams copy$default(TPPlayerSetLoopParams tPPlayerSetLoopParams, long j16, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = tPPlayerSetLoopParams.playerId;
        }
        if ((i16 & 2) != 0) {
            z16 = tPPlayerSetLoopParams.loop;
        }
        return tPPlayerSetLoopParams.copy(j16, z16);
    }

    /* renamed from: component1, reason: from getter */
    public final long getPlayerId() {
        return this.playerId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getLoop() {
        return this.loop;
    }

    public final TPPlayerSetLoopParams copy(long playerId, boolean loop) {
        return new TPPlayerSetLoopParams(playerId, loop);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TPPlayerSetLoopParams)) {
            return false;
        }
        TPPlayerSetLoopParams tPPlayerSetLoopParams = (TPPlayerSetLoopParams) other;
        return this.playerId == tPPlayerSetLoopParams.playerId && this.loop == tPPlayerSetLoopParams.loop;
    }

    public final boolean getLoop() {
        return this.loop;
    }

    public final long getPlayerId() {
        return this.playerId;
    }

    public int hashCode() {
        return (Long.hashCode(this.playerId) * 31) + Boolean.hashCode(this.loop);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.playerId), Boolean.valueOf(this.loop));
    }

    public String toString() {
        return "TPPlayerSetLoopParams(playerId=" + this.playerId + ", loop=" + this.loop + ')';
    }
}

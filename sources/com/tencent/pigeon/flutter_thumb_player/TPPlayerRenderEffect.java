package com.tencent.pigeon.flutter_thumb_player;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0016\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u0019\u0010\u0019\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u00c6\u0003JU\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010!J\t\u0010\"\u001a\u00020\nH\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR!\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r\u00a8\u0006$"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerRenderEffect;", "", "playerId", "", "effectId", "effectType", "startTimeMs", "endTimeMs", "params", "", "", "(JJJJJLjava/util/Map;)V", "getEffectId", "()J", "getEffectType", "getEndTimeMs", "getParams", "()Ljava/util/Map;", "getPlayerId", "getStartTimeMs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class TPPlayerRenderEffect {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long effectId;
    private final long effectType;
    private final long endTimeMs;
    private final Map<String, String> params;
    private final long playerId;
    private final long startTimeMs;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerRenderEffect$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerRenderEffect;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TPPlayerRenderEffect fromList(List<? extends Object> list) {
            long jLongValue;
            long jLongValue2;
            long jLongValue3;
            long jLongValue4;
            long jLongValue5;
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
            long j17 = jLongValue2;
            Object obj3 = list.get(2);
            if (obj3 instanceof Integer) {
                jLongValue3 = ((Number) obj3).intValue();
            } else {
                o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                jLongValue3 = ((Long) obj3).longValue();
            }
            long j18 = jLongValue3;
            Object obj4 = list.get(3);
            if (obj4 instanceof Integer) {
                jLongValue4 = ((Number) obj4).intValue();
            } else {
                o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                jLongValue4 = ((Long) obj4).longValue();
            }
            long j19 = jLongValue4;
            Object obj5 = list.get(4);
            if (obj5 instanceof Integer) {
                jLongValue5 = ((Number) obj5).intValue();
            } else {
                o.e(obj5, "null cannot be cast to non-null type kotlin.Long");
                jLongValue5 = ((Long) obj5).longValue();
            }
            Object obj6 = list.get(5);
            o.e(obj6, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String?, kotlin.String?>");
            return new TPPlayerRenderEffect(j16, j17, j18, j19, jLongValue5, (Map) obj6);
        }
    }

    public TPPlayerRenderEffect(long j16, long j17, long j18, long j19, long j26, Map<String, String> params) {
        o.g(params, "params");
        this.playerId = j16;
        this.effectId = j17;
        this.effectType = j18;
        this.startTimeMs = j19;
        this.endTimeMs = j26;
        this.params = params;
    }

    /* renamed from: component1, reason: from getter */
    public final long getPlayerId() {
        return this.playerId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getEffectId() {
        return this.effectId;
    }

    /* renamed from: component3, reason: from getter */
    public final long getEffectType() {
        return this.effectType;
    }

    /* renamed from: component4, reason: from getter */
    public final long getStartTimeMs() {
        return this.startTimeMs;
    }

    /* renamed from: component5, reason: from getter */
    public final long getEndTimeMs() {
        return this.endTimeMs;
    }

    public final Map<String, String> component6() {
        return this.params;
    }

    public final TPPlayerRenderEffect copy(long playerId, long effectId, long effectType, long startTimeMs, long endTimeMs, Map<String, String> params) {
        o.g(params, "params");
        return new TPPlayerRenderEffect(playerId, effectId, effectType, startTimeMs, endTimeMs, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TPPlayerRenderEffect)) {
            return false;
        }
        TPPlayerRenderEffect tPPlayerRenderEffect = (TPPlayerRenderEffect) other;
        return this.playerId == tPPlayerRenderEffect.playerId && this.effectId == tPPlayerRenderEffect.effectId && this.effectType == tPPlayerRenderEffect.effectType && this.startTimeMs == tPPlayerRenderEffect.startTimeMs && this.endTimeMs == tPPlayerRenderEffect.endTimeMs && o.b(this.params, tPPlayerRenderEffect.params);
    }

    public final long getEffectId() {
        return this.effectId;
    }

    public final long getEffectType() {
        return this.effectType;
    }

    public final long getEndTimeMs() {
        return this.endTimeMs;
    }

    public final Map<String, String> getParams() {
        return this.params;
    }

    public final long getPlayerId() {
        return this.playerId;
    }

    public final long getStartTimeMs() {
        return this.startTimeMs;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.playerId) * 31) + Long.hashCode(this.effectId)) * 31) + Long.hashCode(this.effectType)) * 31) + Long.hashCode(this.startTimeMs)) * 31) + Long.hashCode(this.endTimeMs)) * 31) + this.params.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.playerId), Long.valueOf(this.effectId), Long.valueOf(this.effectType), Long.valueOf(this.startTimeMs), Long.valueOf(this.endTimeMs), this.params);
    }

    public String toString() {
        return "TPPlayerRenderEffect(playerId=" + this.playerId + ", effectId=" + this.effectId + ", effectType=" + this.effectType + ", startTimeMs=" + this.startTimeMs + ", endTimeMs=" + this.endTimeMs + ", params=" + this.params + ')';
    }
}

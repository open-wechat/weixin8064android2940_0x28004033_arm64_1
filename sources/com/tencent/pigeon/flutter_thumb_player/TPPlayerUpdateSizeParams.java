package com.tencent.pigeon.flutter_thumb_player;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bJ\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerUpdateSizeParams;", "", "playerId", "", "width", "height", "x", "y", "(JJJJJ)V", "getHeight", "()J", "getPlayerId", "getWidth", "getX", "getY", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class TPPlayerUpdateSizeParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long height;
    private final long playerId;
    private final long width;
    private final long x;
    private final long y;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerUpdateSizeParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerUpdateSizeParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TPPlayerUpdateSizeParams fromList(List<? extends Object> list) {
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
            return new TPPlayerUpdateSizeParams(j16, j17, j18, j19, jLongValue5);
        }
    }

    public TPPlayerUpdateSizeParams(long j16, long j17, long j18, long j19, long j26) {
        this.playerId = j16;
        this.width = j17;
        this.height = j18;
        this.x = j19;
        this.y = j26;
    }

    /* renamed from: component1, reason: from getter */
    public final long getPlayerId() {
        return this.playerId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getWidth() {
        return this.width;
    }

    /* renamed from: component3, reason: from getter */
    public final long getHeight() {
        return this.height;
    }

    /* renamed from: component4, reason: from getter */
    public final long getX() {
        return this.x;
    }

    /* renamed from: component5, reason: from getter */
    public final long getY() {
        return this.y;
    }

    public final TPPlayerUpdateSizeParams copy(long playerId, long width, long height, long x16, long y16) {
        return new TPPlayerUpdateSizeParams(playerId, width, height, x16, y16);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TPPlayerUpdateSizeParams)) {
            return false;
        }
        TPPlayerUpdateSizeParams tPPlayerUpdateSizeParams = (TPPlayerUpdateSizeParams) other;
        return this.playerId == tPPlayerUpdateSizeParams.playerId && this.width == tPPlayerUpdateSizeParams.width && this.height == tPPlayerUpdateSizeParams.height && this.x == tPPlayerUpdateSizeParams.x && this.y == tPPlayerUpdateSizeParams.y;
    }

    public final long getHeight() {
        return this.height;
    }

    public final long getPlayerId() {
        return this.playerId;
    }

    public final long getWidth() {
        return this.width;
    }

    public final long getX() {
        return this.x;
    }

    public final long getY() {
        return this.y;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.playerId) * 31) + Long.hashCode(this.width)) * 31) + Long.hashCode(this.height)) * 31) + Long.hashCode(this.x)) * 31) + Long.hashCode(this.y);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.playerId), Long.valueOf(this.width), Long.valueOf(this.height), Long.valueOf(this.x), Long.valueOf(this.y));
    }

    public String toString() {
        return "TPPlayerUpdateSizeParams(playerId=" + this.playerId + ", width=" + this.width + ", height=" + this.height + ", x=" + this.x + ", y=" + this.y + ')';
    }
}

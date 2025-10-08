package com.tencent.pigeon.flutter_thumb_player;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aJ\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSetMediaProtoParams;", "", "playerId", "", "mediaType", "mediaProto", "", "startPlayPosition", "(JJ[BJ)V", "getMediaProto", "()[B", "getMediaType", "()J", "getPlayerId", "getStartPlayPosition", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class TPPlayerSetMediaProtoParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] mediaProto;
    private final long mediaType;
    private final long playerId;
    private final long startPlayPosition;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSetMediaProtoParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSetMediaProtoParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TPPlayerSetMediaProtoParams fromList(List<? extends Object> list) {
            long jLongValue;
            long jLongValue2;
            long jLongValue3;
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
            o.e(obj3, "null cannot be cast to non-null type kotlin.ByteArray");
            byte[] bArr = (byte[]) obj3;
            Object obj4 = list.get(3);
            if (obj4 instanceof Integer) {
                jLongValue3 = ((Number) obj4).intValue();
            } else {
                o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                jLongValue3 = ((Long) obj4).longValue();
            }
            return new TPPlayerSetMediaProtoParams(j16, j17, bArr, jLongValue3);
        }
    }

    public TPPlayerSetMediaProtoParams(long j16, long j17, byte[] mediaProto, long j18) {
        o.g(mediaProto, "mediaProto");
        this.playerId = j16;
        this.mediaType = j17;
        this.mediaProto = mediaProto;
        this.startPlayPosition = j18;
    }

    /* renamed from: component1, reason: from getter */
    public final long getPlayerId() {
        return this.playerId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getMediaType() {
        return this.mediaType;
    }

    /* renamed from: component3, reason: from getter */
    public final byte[] getMediaProto() {
        return this.mediaProto;
    }

    /* renamed from: component4, reason: from getter */
    public final long getStartPlayPosition() {
        return this.startPlayPosition;
    }

    public final TPPlayerSetMediaProtoParams copy(long playerId, long mediaType, byte[] mediaProto, long startPlayPosition) {
        o.g(mediaProto, "mediaProto");
        return new TPPlayerSetMediaProtoParams(playerId, mediaType, mediaProto, startPlayPosition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TPPlayerSetMediaProtoParams)) {
            return false;
        }
        TPPlayerSetMediaProtoParams tPPlayerSetMediaProtoParams = (TPPlayerSetMediaProtoParams) other;
        return this.playerId == tPPlayerSetMediaProtoParams.playerId && this.mediaType == tPPlayerSetMediaProtoParams.mediaType && o.b(this.mediaProto, tPPlayerSetMediaProtoParams.mediaProto) && this.startPlayPosition == tPPlayerSetMediaProtoParams.startPlayPosition;
    }

    public final byte[] getMediaProto() {
        return this.mediaProto;
    }

    public final long getMediaType() {
        return this.mediaType;
    }

    public final long getPlayerId() {
        return this.playerId;
    }

    public final long getStartPlayPosition() {
        return this.startPlayPosition;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.playerId) * 31) + Long.hashCode(this.mediaType)) * 31) + Arrays.hashCode(this.mediaProto)) * 31) + Long.hashCode(this.startPlayPosition);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.playerId), Long.valueOf(this.mediaType), this.mediaProto, Long.valueOf(this.startPlayPosition));
    }

    public String toString() {
        return "TPPlayerSetMediaProtoParams(playerId=" + this.playerId + ", mediaType=" + this.mediaType + ", mediaProto=" + Arrays.toString(this.mediaProto) + ", startPlayPosition=" + this.startPlayPosition + ')';
    }
}

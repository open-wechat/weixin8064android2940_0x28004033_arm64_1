package com.tencent.pigeon.voipmp;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\tH\u00c6\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cJ\t\u0010\u001d\u001a\u00020\tH\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/pigeon/voipmp/VoIPTalkingInfo;", "", "roomId", "", "roomType", "isVideoCall", "", "isOutCall", "fromUserName", "", "(JJZZLjava/lang/String;)V", "getFromUserName", "()Ljava/lang/String;", "()Z", "getRoomId", "()J", "getRoomType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class VoIPTalkingInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String fromUserName;
    private final boolean isOutCall;
    private final boolean isVideoCall;
    private final long roomId;
    private final long roomType;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/voipmp/VoIPTalkingInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/voipmp/VoIPTalkingInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final VoIPTalkingInfo fromList(List<? extends Object> list) {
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
            long j17 = jLongValue2;
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
            Object obj4 = list.get(3);
            o.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
            Object obj5 = list.get(4);
            o.e(obj5, "null cannot be cast to non-null type kotlin.String");
            return new VoIPTalkingInfo(j16, j17, zBooleanValue, zBooleanValue2, (String) obj5);
        }
    }

    public VoIPTalkingInfo(long j16, long j17, boolean z16, boolean z17, String fromUserName) {
        o.g(fromUserName, "fromUserName");
        this.roomId = j16;
        this.roomType = j17;
        this.isVideoCall = z16;
        this.isOutCall = z17;
        this.fromUserName = fromUserName;
    }

    /* renamed from: component1, reason: from getter */
    public final long getRoomId() {
        return this.roomId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getRoomType() {
        return this.roomType;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsVideoCall() {
        return this.isVideoCall;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsOutCall() {
        return this.isOutCall;
    }

    /* renamed from: component5, reason: from getter */
    public final String getFromUserName() {
        return this.fromUserName;
    }

    public final VoIPTalkingInfo copy(long roomId, long roomType, boolean isVideoCall, boolean isOutCall, String fromUserName) {
        o.g(fromUserName, "fromUserName");
        return new VoIPTalkingInfo(roomId, roomType, isVideoCall, isOutCall, fromUserName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoIPTalkingInfo)) {
            return false;
        }
        VoIPTalkingInfo voIPTalkingInfo = (VoIPTalkingInfo) other;
        return this.roomId == voIPTalkingInfo.roomId && this.roomType == voIPTalkingInfo.roomType && this.isVideoCall == voIPTalkingInfo.isVideoCall && this.isOutCall == voIPTalkingInfo.isOutCall && o.b(this.fromUserName, voIPTalkingInfo.fromUserName);
    }

    public final String getFromUserName() {
        return this.fromUserName;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final long getRoomType() {
        return this.roomType;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.roomId) * 31) + Long.hashCode(this.roomType)) * 31) + Boolean.hashCode(this.isVideoCall)) * 31) + Boolean.hashCode(this.isOutCall)) * 31) + this.fromUserName.hashCode();
    }

    public final boolean isOutCall() {
        return this.isOutCall;
    }

    public final boolean isVideoCall() {
        return this.isVideoCall;
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.roomId), Long.valueOf(this.roomType), Boolean.valueOf(this.isVideoCall), Boolean.valueOf(this.isOutCall), this.fromUserName);
    }

    public String toString() {
        return "VoIPTalkingInfo(roomId=" + this.roomId + ", roomType=" + this.roomType + ", isVideoCall=" + this.isVideoCall + ", isOutCall=" + this.isOutCall + ", fromUserName=" + this.fromUserName + ')';
    }
}

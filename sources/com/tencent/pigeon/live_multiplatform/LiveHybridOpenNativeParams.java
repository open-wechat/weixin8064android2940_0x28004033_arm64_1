package com.tencent.pigeon.live_multiplatform;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cJ\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006 "}, d2 = {"Lcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeParams;", "", "type", "", "openProfile", "Lcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeProfile;", "openLiveRoom", "Lcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeLiveRoom;", "commentScene", "(JLcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeProfile;Lcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeLiveRoom;J)V", "getCommentScene", "()J", "getOpenLiveRoom", "()Lcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeLiveRoom;", "getOpenProfile", "()Lcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeProfile;", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class LiveHybridOpenNativeParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long commentScene;
    private final LiveHybridOpenNativeLiveRoom openLiveRoom;
    private final LiveHybridOpenNativeProfile openProfile;
    private final long type;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiveHybridOpenNativeParams fromList(List<? extends Object> list) {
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
            List<? extends Object> list2 = (List) list.get(1);
            LiveHybridOpenNativeProfile liveHybridOpenNativeProfileFromList = list2 != null ? LiveHybridOpenNativeProfile.INSTANCE.fromList(list2) : null;
            List<? extends Object> list3 = (List) list.get(2);
            LiveHybridOpenNativeLiveRoom liveHybridOpenNativeLiveRoomFromList = list3 != null ? LiveHybridOpenNativeLiveRoom.INSTANCE.fromList(list3) : null;
            Object obj2 = list.get(3);
            if (obj2 instanceof Integer) {
                jLongValue2 = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj2).longValue();
            }
            return new LiveHybridOpenNativeParams(j16, liveHybridOpenNativeProfileFromList, liveHybridOpenNativeLiveRoomFromList, jLongValue2);
        }
    }

    public LiveHybridOpenNativeParams(long j16, LiveHybridOpenNativeProfile liveHybridOpenNativeProfile, LiveHybridOpenNativeLiveRoom liveHybridOpenNativeLiveRoom, long j17) {
        this.type = j16;
        this.openProfile = liveHybridOpenNativeProfile;
        this.openLiveRoom = liveHybridOpenNativeLiveRoom;
        this.commentScene = j17;
    }

    public static /* synthetic */ LiveHybridOpenNativeParams copy$default(LiveHybridOpenNativeParams liveHybridOpenNativeParams, long j16, LiveHybridOpenNativeProfile liveHybridOpenNativeProfile, LiveHybridOpenNativeLiveRoom liveHybridOpenNativeLiveRoom, long j17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = liveHybridOpenNativeParams.type;
        }
        long j18 = j16;
        if ((i16 & 2) != 0) {
            liveHybridOpenNativeProfile = liveHybridOpenNativeParams.openProfile;
        }
        LiveHybridOpenNativeProfile liveHybridOpenNativeProfile2 = liveHybridOpenNativeProfile;
        if ((i16 & 4) != 0) {
            liveHybridOpenNativeLiveRoom = liveHybridOpenNativeParams.openLiveRoom;
        }
        LiveHybridOpenNativeLiveRoom liveHybridOpenNativeLiveRoom2 = liveHybridOpenNativeLiveRoom;
        if ((i16 & 8) != 0) {
            j17 = liveHybridOpenNativeParams.commentScene;
        }
        return liveHybridOpenNativeParams.copy(j18, liveHybridOpenNativeProfile2, liveHybridOpenNativeLiveRoom2, j17);
    }

    /* renamed from: component1, reason: from getter */
    public final long getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final LiveHybridOpenNativeProfile getOpenProfile() {
        return this.openProfile;
    }

    /* renamed from: component3, reason: from getter */
    public final LiveHybridOpenNativeLiveRoom getOpenLiveRoom() {
        return this.openLiveRoom;
    }

    /* renamed from: component4, reason: from getter */
    public final long getCommentScene() {
        return this.commentScene;
    }

    public final LiveHybridOpenNativeParams copy(long type, LiveHybridOpenNativeProfile openProfile, LiveHybridOpenNativeLiveRoom openLiveRoom, long commentScene) {
        return new LiveHybridOpenNativeParams(type, openProfile, openLiveRoom, commentScene);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveHybridOpenNativeParams)) {
            return false;
        }
        LiveHybridOpenNativeParams liveHybridOpenNativeParams = (LiveHybridOpenNativeParams) other;
        return this.type == liveHybridOpenNativeParams.type && o.b(this.openProfile, liveHybridOpenNativeParams.openProfile) && o.b(this.openLiveRoom, liveHybridOpenNativeParams.openLiveRoom) && this.commentScene == liveHybridOpenNativeParams.commentScene;
    }

    public final long getCommentScene() {
        return this.commentScene;
    }

    public final LiveHybridOpenNativeLiveRoom getOpenLiveRoom() {
        return this.openLiveRoom;
    }

    public final LiveHybridOpenNativeProfile getOpenProfile() {
        return this.openProfile;
    }

    public final long getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.type) * 31;
        LiveHybridOpenNativeProfile liveHybridOpenNativeProfile = this.openProfile;
        int iHashCode2 = (iHashCode + (liveHybridOpenNativeProfile == null ? 0 : liveHybridOpenNativeProfile.hashCode())) * 31;
        LiveHybridOpenNativeLiveRoom liveHybridOpenNativeLiveRoom = this.openLiveRoom;
        return ((iHashCode2 + (liveHybridOpenNativeLiveRoom != null ? liveHybridOpenNativeLiveRoom.hashCode() : 0)) * 31) + Long.hashCode(this.commentScene);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[4];
        objArr[0] = Long.valueOf(this.type);
        LiveHybridOpenNativeProfile liveHybridOpenNativeProfile = this.openProfile;
        objArr[1] = liveHybridOpenNativeProfile != null ? liveHybridOpenNativeProfile.toList() : null;
        LiveHybridOpenNativeLiveRoom liveHybridOpenNativeLiveRoom = this.openLiveRoom;
        objArr[2] = liveHybridOpenNativeLiveRoom != null ? liveHybridOpenNativeLiveRoom.toList() : null;
        objArr[3] = Long.valueOf(this.commentScene);
        return c0.i(objArr);
    }

    public String toString() {
        return "LiveHybridOpenNativeParams(type=" + this.type + ", openProfile=" + this.openProfile + ", openLiveRoom=" + this.openLiveRoom + ", commentScene=" + this.commentScene + ')';
    }

    public /* synthetic */ LiveHybridOpenNativeParams(long j16, LiveHybridOpenNativeProfile liveHybridOpenNativeProfile, LiveHybridOpenNativeLiveRoom liveHybridOpenNativeLiveRoom, long j17, int i16, i iVar) {
        this(j16, (i16 & 2) != 0 ? null : liveHybridOpenNativeProfile, (i16 & 4) != 0 ? null : liveHybridOpenNativeLiveRoom, j17);
    }
}

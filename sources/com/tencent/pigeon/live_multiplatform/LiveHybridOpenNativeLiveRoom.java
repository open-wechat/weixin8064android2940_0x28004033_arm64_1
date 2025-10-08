package com.tencent.pigeon.live_multiplatform;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J0\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bJ\t\u0010\u001c\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeLiveRoom;", "", "feedPBData", "", "itemIndex", "", "chnlExtra", "", "([BLjava/lang/Long;Ljava/lang/String;)V", "getChnlExtra", "()Ljava/lang/String;", "getFeedPBData", "()[B", "getItemIndex", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "([BLjava/lang/Long;Ljava/lang/String;)Lcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeLiveRoom;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class LiveHybridOpenNativeLiveRoom {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String chnlExtra;
    private final byte[] feedPBData;
    private final Long itemIndex;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeLiveRoom$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/live_multiplatform/LiveHybridOpenNativeLiveRoom;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiveHybridOpenNativeLiveRoom fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.ByteArray");
            byte[] bArr = (byte[]) obj;
            Object obj2 = list.get(1);
            return new LiveHybridOpenNativeLiveRoom(bArr, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2, (String) list.get(2));
        }
    }

    public LiveHybridOpenNativeLiveRoom(byte[] feedPBData, Long l16, String str) {
        o.g(feedPBData, "feedPBData");
        this.feedPBData = feedPBData;
        this.itemIndex = l16;
        this.chnlExtra = str;
    }

    public static /* synthetic */ LiveHybridOpenNativeLiveRoom copy$default(LiveHybridOpenNativeLiveRoom liveHybridOpenNativeLiveRoom, byte[] bArr, Long l16, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            bArr = liveHybridOpenNativeLiveRoom.feedPBData;
        }
        if ((i16 & 2) != 0) {
            l16 = liveHybridOpenNativeLiveRoom.itemIndex;
        }
        if ((i16 & 4) != 0) {
            str = liveHybridOpenNativeLiveRoom.chnlExtra;
        }
        return liveHybridOpenNativeLiveRoom.copy(bArr, l16, str);
    }

    /* renamed from: component1, reason: from getter */
    public final byte[] getFeedPBData() {
        return this.feedPBData;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getItemIndex() {
        return this.itemIndex;
    }

    /* renamed from: component3, reason: from getter */
    public final String getChnlExtra() {
        return this.chnlExtra;
    }

    public final LiveHybridOpenNativeLiveRoom copy(byte[] feedPBData, Long itemIndex, String chnlExtra) {
        o.g(feedPBData, "feedPBData");
        return new LiveHybridOpenNativeLiveRoom(feedPBData, itemIndex, chnlExtra);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveHybridOpenNativeLiveRoom)) {
            return false;
        }
        LiveHybridOpenNativeLiveRoom liveHybridOpenNativeLiveRoom = (LiveHybridOpenNativeLiveRoom) other;
        return o.b(this.feedPBData, liveHybridOpenNativeLiveRoom.feedPBData) && o.b(this.itemIndex, liveHybridOpenNativeLiveRoom.itemIndex) && o.b(this.chnlExtra, liveHybridOpenNativeLiveRoom.chnlExtra);
    }

    public final String getChnlExtra() {
        return this.chnlExtra;
    }

    public final byte[] getFeedPBData() {
        return this.feedPBData;
    }

    public final Long getItemIndex() {
        return this.itemIndex;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.feedPBData) * 31;
        Long l16 = this.itemIndex;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str = this.chnlExtra;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.feedPBData, this.itemIndex, this.chnlExtra);
    }

    public String toString() {
        return "LiveHybridOpenNativeLiveRoom(feedPBData=" + Arrays.toString(this.feedPBData) + ", itemIndex=" + this.itemIndex + ", chnlExtra=" + this.chnlExtra + ')';
    }

    public /* synthetic */ LiveHybridOpenNativeLiveRoom(byte[] bArr, Long l16, String str, int i16, i iVar) {
        this(bArr, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : str);
    }
}

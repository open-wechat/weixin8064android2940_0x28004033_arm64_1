package com.tencent.pigeon.mega_video;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ>\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aJ\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\r\u0010\t\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/pigeon/mega_video/MegaVideoPlayerTextureInfo;", "", "playerId", "", "textureId", "textureWidth", "textureHeight", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getPlayerId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTextureHeight", "getTextureId", "getTextureWidth", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/tencent/pigeon/mega_video/MegaVideoPlayerTextureInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class MegaVideoPlayerTextureInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long playerId;
    private final Long textureHeight;
    private final Long textureId;
    private final Long textureWidth;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/mega_video/MegaVideoPlayerTextureInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/mega_video/MegaVideoPlayerTextureInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MegaVideoPlayerTextureInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(1);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            Object obj3 = list.get(2);
            Long lValueOf3 = obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3;
            Object obj4 = list.get(3);
            return new MegaVideoPlayerTextureInfo(lValueOf, lValueOf2, lValueOf3, obj4 instanceof Integer ? Long.valueOf(((Number) obj4).intValue()) : (Long) obj4);
        }
    }

    public MegaVideoPlayerTextureInfo() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ MegaVideoPlayerTextureInfo copy$default(MegaVideoPlayerTextureInfo megaVideoPlayerTextureInfo, Long l16, Long l17, Long l18, Long l19, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = megaVideoPlayerTextureInfo.playerId;
        }
        if ((i16 & 2) != 0) {
            l17 = megaVideoPlayerTextureInfo.textureId;
        }
        if ((i16 & 4) != 0) {
            l18 = megaVideoPlayerTextureInfo.textureWidth;
        }
        if ((i16 & 8) != 0) {
            l19 = megaVideoPlayerTextureInfo.textureHeight;
        }
        return megaVideoPlayerTextureInfo.copy(l16, l17, l18, l19);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getPlayerId() {
        return this.playerId;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getTextureId() {
        return this.textureId;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getTextureWidth() {
        return this.textureWidth;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getTextureHeight() {
        return this.textureHeight;
    }

    public final MegaVideoPlayerTextureInfo copy(Long playerId, Long textureId, Long textureWidth, Long textureHeight) {
        return new MegaVideoPlayerTextureInfo(playerId, textureId, textureWidth, textureHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MegaVideoPlayerTextureInfo)) {
            return false;
        }
        MegaVideoPlayerTextureInfo megaVideoPlayerTextureInfo = (MegaVideoPlayerTextureInfo) other;
        return o.b(this.playerId, megaVideoPlayerTextureInfo.playerId) && o.b(this.textureId, megaVideoPlayerTextureInfo.textureId) && o.b(this.textureWidth, megaVideoPlayerTextureInfo.textureWidth) && o.b(this.textureHeight, megaVideoPlayerTextureInfo.textureHeight);
    }

    public final Long getPlayerId() {
        return this.playerId;
    }

    public final Long getTextureHeight() {
        return this.textureHeight;
    }

    public final Long getTextureId() {
        return this.textureId;
    }

    public final Long getTextureWidth() {
        return this.textureWidth;
    }

    public int hashCode() {
        Long l16 = this.playerId;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        Long l17 = this.textureId;
        int iHashCode2 = (iHashCode + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.textureWidth;
        int iHashCode3 = (iHashCode2 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Long l19 = this.textureHeight;
        return iHashCode3 + (l19 != null ? l19.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.playerId, this.textureId, this.textureWidth, this.textureHeight);
    }

    public String toString() {
        return "MegaVideoPlayerTextureInfo(playerId=" + this.playerId + ", textureId=" + this.textureId + ", textureWidth=" + this.textureWidth + ", textureHeight=" + this.textureHeight + ')';
    }

    public MegaVideoPlayerTextureInfo(Long l16, Long l17, Long l18, Long l19) {
        this.playerId = l16;
        this.textureId = l17;
        this.textureWidth = l18;
        this.textureHeight = l19;
    }

    public /* synthetic */ MegaVideoPlayerTextureInfo(Long l16, Long l17, Long l18, Long l19, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : l17, (i16 & 4) != 0 ? null : l18, (i16 & 8) != 0 ? null : l19);
    }
}

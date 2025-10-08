package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\bJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizTLPlayerInfo;", "", "textureInfo", "Lcom/tencent/pigeon/biz_base/BizTLTextureInfo;", "playerId", "", "(Lcom/tencent/pigeon/biz_base/BizTLTextureInfo;Ljava/lang/Long;)V", "getPlayerId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTextureInfo", "()Lcom/tencent/pigeon/biz_base/BizTLTextureInfo;", "component1", "component2", "copy", "(Lcom/tencent/pigeon/biz_base/BizTLTextureInfo;Ljava/lang/Long;)Lcom/tencent/pigeon/biz_base/BizTLPlayerInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizTLPlayerInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long playerId;
    private final BizTLTextureInfo textureInfo;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizTLPlayerInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/BizTLPlayerInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizTLPlayerInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            List<? extends Object> list2 = (List) list.get(0);
            BizTLTextureInfo bizTLTextureInfoFromList = list2 != null ? BizTLTextureInfo.INSTANCE.fromList(list2) : null;
            Object obj = list.get(1);
            return new BizTLPlayerInfo(bizTLTextureInfoFromList, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj);
        }
    }

    public BizTLPlayerInfo() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ BizTLPlayerInfo copy$default(BizTLPlayerInfo bizTLPlayerInfo, BizTLTextureInfo bizTLTextureInfo, Long l16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            bizTLTextureInfo = bizTLPlayerInfo.textureInfo;
        }
        if ((i16 & 2) != 0) {
            l16 = bizTLPlayerInfo.playerId;
        }
        return bizTLPlayerInfo.copy(bizTLTextureInfo, l16);
    }

    /* renamed from: component1, reason: from getter */
    public final BizTLTextureInfo getTextureInfo() {
        return this.textureInfo;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getPlayerId() {
        return this.playerId;
    }

    public final BizTLPlayerInfo copy(BizTLTextureInfo textureInfo, Long playerId) {
        return new BizTLPlayerInfo(textureInfo, playerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizTLPlayerInfo)) {
            return false;
        }
        BizTLPlayerInfo bizTLPlayerInfo = (BizTLPlayerInfo) other;
        return o.b(this.textureInfo, bizTLPlayerInfo.textureInfo) && o.b(this.playerId, bizTLPlayerInfo.playerId);
    }

    public final Long getPlayerId() {
        return this.playerId;
    }

    public final BizTLTextureInfo getTextureInfo() {
        return this.textureInfo;
    }

    public int hashCode() {
        BizTLTextureInfo bizTLTextureInfo = this.textureInfo;
        int iHashCode = (bizTLTextureInfo == null ? 0 : bizTLTextureInfo.hashCode()) * 31;
        Long l16 = this.playerId;
        return iHashCode + (l16 != null ? l16.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[2];
        BizTLTextureInfo bizTLTextureInfo = this.textureInfo;
        objArr[0] = bizTLTextureInfo != null ? bizTLTextureInfo.toList() : null;
        objArr[1] = this.playerId;
        return c0.i(objArr);
    }

    public String toString() {
        return "BizTLPlayerInfo(textureInfo=" + this.textureInfo + ", playerId=" + this.playerId + ')';
    }

    public BizTLPlayerInfo(BizTLTextureInfo bizTLTextureInfo, Long l16) {
        this.textureInfo = bizTLTextureInfo;
        this.playerId = l16;
    }

    public /* synthetic */ BizTLPlayerInfo(BizTLTextureInfo bizTLTextureInfo, Long l16, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : bizTLTextureInfo, (i16 & 2) != 0 ? null : l16);
    }
}

package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJH\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001fJ\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\""}, d2 = {"Lcom/tencent/pigeon/biz_base/BizChattingJumpInfo;", "", "userName", "", "openChattingFromScene", "", "chattingSubScene", "clickPos", "msgLocalId", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getChattingSubScene", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getClickPos", "getMsgLocalId", "getOpenChattingFromScene", "getUserName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/tencent/pigeon/biz_base/BizChattingJumpInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizChattingJumpInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long chattingSubScene;
    private final Long clickPos;
    private final Long msgLocalId;
    private final Long openChattingFromScene;
    private final String userName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizChattingJumpInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/BizChattingJumpInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizChattingJumpInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Object obj2 = list.get(1);
            Long lValueOf = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            Object obj3 = list.get(2);
            Long lValueOf2 = obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3;
            Object obj4 = list.get(3);
            Long lValueOf3 = obj4 instanceof Integer ? Long.valueOf(((Number) obj4).intValue()) : (Long) obj4;
            Object obj5 = list.get(4);
            return new BizChattingJumpInfo(str, lValueOf, lValueOf2, lValueOf3, obj5 instanceof Integer ? Long.valueOf(((Number) obj5).intValue()) : (Long) obj5);
        }
    }

    public BizChattingJumpInfo(String userName, Long l16, Long l17, Long l18, Long l19) {
        o.g(userName, "userName");
        this.userName = userName;
        this.openChattingFromScene = l16;
        this.chattingSubScene = l17;
        this.clickPos = l18;
        this.msgLocalId = l19;
    }

    public static /* synthetic */ BizChattingJumpInfo copy$default(BizChattingJumpInfo bizChattingJumpInfo, String str, Long l16, Long l17, Long l18, Long l19, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = bizChattingJumpInfo.userName;
        }
        if ((i16 & 2) != 0) {
            l16 = bizChattingJumpInfo.openChattingFromScene;
        }
        Long l26 = l16;
        if ((i16 & 4) != 0) {
            l17 = bizChattingJumpInfo.chattingSubScene;
        }
        Long l27 = l17;
        if ((i16 & 8) != 0) {
            l18 = bizChattingJumpInfo.clickPos;
        }
        Long l28 = l18;
        if ((i16 & 16) != 0) {
            l19 = bizChattingJumpInfo.msgLocalId;
        }
        return bizChattingJumpInfo.copy(str, l26, l27, l28, l19);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getOpenChattingFromScene() {
        return this.openChattingFromScene;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getChattingSubScene() {
        return this.chattingSubScene;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getClickPos() {
        return this.clickPos;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getMsgLocalId() {
        return this.msgLocalId;
    }

    public final BizChattingJumpInfo copy(String userName, Long openChattingFromScene, Long chattingSubScene, Long clickPos, Long msgLocalId) {
        o.g(userName, "userName");
        return new BizChattingJumpInfo(userName, openChattingFromScene, chattingSubScene, clickPos, msgLocalId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizChattingJumpInfo)) {
            return false;
        }
        BizChattingJumpInfo bizChattingJumpInfo = (BizChattingJumpInfo) other;
        return o.b(this.userName, bizChattingJumpInfo.userName) && o.b(this.openChattingFromScene, bizChattingJumpInfo.openChattingFromScene) && o.b(this.chattingSubScene, bizChattingJumpInfo.chattingSubScene) && o.b(this.clickPos, bizChattingJumpInfo.clickPos) && o.b(this.msgLocalId, bizChattingJumpInfo.msgLocalId);
    }

    public final Long getChattingSubScene() {
        return this.chattingSubScene;
    }

    public final Long getClickPos() {
        return this.clickPos;
    }

    public final Long getMsgLocalId() {
        return this.msgLocalId;
    }

    public final Long getOpenChattingFromScene() {
        return this.openChattingFromScene;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        int iHashCode = this.userName.hashCode() * 31;
        Long l16 = this.openChattingFromScene;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.chattingSubScene;
        int iHashCode3 = (iHashCode2 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.clickPos;
        int iHashCode4 = (iHashCode3 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Long l19 = this.msgLocalId;
        return iHashCode4 + (l19 != null ? l19.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.userName, this.openChattingFromScene, this.chattingSubScene, this.clickPos, this.msgLocalId);
    }

    public String toString() {
        return "BizChattingJumpInfo(userName=" + this.userName + ", openChattingFromScene=" + this.openChattingFromScene + ", chattingSubScene=" + this.chattingSubScene + ", clickPos=" + this.clickPos + ", msgLocalId=" + this.msgLocalId + ')';
    }

    public /* synthetic */ BizChattingJumpInfo(String str, Long l16, Long l17, Long l18, Long l19, int i16, i iVar) {
        this(str, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : l17, (i16 & 8) != 0 ? null : l18, (i16 & 16) != 0 ? null : l19);
    }
}

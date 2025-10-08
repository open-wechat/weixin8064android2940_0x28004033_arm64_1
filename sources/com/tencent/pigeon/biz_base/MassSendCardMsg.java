package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 82\u00020\u0001:\u00018B\u00a9\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012\u00a2\u0006\u0002\u0010\u0014J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0016J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0016J\u0010\u0010*\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0016J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0016J\u0010\u0010,\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0010\u0010-\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0010\u0010.\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0010\u0010/\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u00b2\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012H\u00c6\u0001\u00a2\u0006\u0002\u00101J\u0013\u00102\u001a\u00020\n2\b\u00103\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00104\u001a\u000205H\u00d6\u0001J\u000e\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012J\t\u00107\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0010\u0010\u0018R\u0015\u0010\f\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\f\u0010\u0018R\u0015\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\t\u0010\u0018R\u0015\u0010\r\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\r\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u000b\u0010\u0018R\u001b\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b!\u0010\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001e\u00a8\u00069"}, d2 = {"Lcom/tencent/pigeon/biz_base/MassSendCardMsg;", "", "userName", "", "nickName", "orderId", "", "msgId", "svrId", "isExposed", "", "isValidExposed", "isExpand", "isPlaceTop", "createTime", "rankSessionId", "isBigPic", "items", "", "Lcom/tencent/pigeon/biz_base/MassSendCardMsgItem;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "getCreateTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getItems", "()Ljava/util/List;", "getMsgId", "getNickName", "()Ljava/lang/String;", "getOrderId", "getRankSessionId", "getSvrId", "getUserName", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)Lcom/tencent/pigeon/biz_base/MassSendCardMsg;", "equals", "other", "hashCode", "", "toList", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class MassSendCardMsg {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long createTime;
    private final Boolean isBigPic;
    private final Boolean isExpand;
    private final Boolean isExposed;
    private final Boolean isPlaceTop;
    private final Boolean isValidExposed;
    private final List<MassSendCardMsgItem> items;
    private final Long msgId;
    private final String nickName;
    private final Long orderId;
    private final String rankSessionId;
    private final Long svrId;
    private final String userName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/MassSendCardMsg$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/MassSendCardMsg;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MassSendCardMsg fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            Object obj = list.get(2);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(3);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            Object obj3 = list.get(4);
            Long lValueOf3 = obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3;
            Boolean bool = (Boolean) list.get(5);
            Boolean bool2 = (Boolean) list.get(6);
            Boolean bool3 = (Boolean) list.get(7);
            Boolean bool4 = (Boolean) list.get(8);
            Object obj4 = list.get(9);
            return new MassSendCardMsg(str, str2, lValueOf, lValueOf2, lValueOf3, bool, bool2, bool3, bool4, obj4 instanceof Integer ? Long.valueOf(((Number) obj4).intValue()) : (Long) obj4, (String) list.get(10), (Boolean) list.get(11), (List) list.get(12));
        }
    }

    public MassSendCardMsg() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* renamed from: component10, reason: from getter */
    public final Long getCreateTime() {
        return this.createTime;
    }

    /* renamed from: component11, reason: from getter */
    public final String getRankSessionId() {
        return this.rankSessionId;
    }

    /* renamed from: component12, reason: from getter */
    public final Boolean getIsBigPic() {
        return this.isBigPic;
    }

    public final List<MassSendCardMsgItem> component13() {
        return this.items;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getOrderId() {
        return this.orderId;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getMsgId() {
        return this.msgId;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getSvrId() {
        return this.svrId;
    }

    /* renamed from: component6, reason: from getter */
    public final Boolean getIsExposed() {
        return this.isExposed;
    }

    /* renamed from: component7, reason: from getter */
    public final Boolean getIsValidExposed() {
        return this.isValidExposed;
    }

    /* renamed from: component8, reason: from getter */
    public final Boolean getIsExpand() {
        return this.isExpand;
    }

    /* renamed from: component9, reason: from getter */
    public final Boolean getIsPlaceTop() {
        return this.isPlaceTop;
    }

    public final MassSendCardMsg copy(String userName, String nickName, Long orderId, Long msgId, Long svrId, Boolean isExposed, Boolean isValidExposed, Boolean isExpand, Boolean isPlaceTop, Long createTime, String rankSessionId, Boolean isBigPic, List<MassSendCardMsgItem> items) {
        return new MassSendCardMsg(userName, nickName, orderId, msgId, svrId, isExposed, isValidExposed, isExpand, isPlaceTop, createTime, rankSessionId, isBigPic, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MassSendCardMsg)) {
            return false;
        }
        MassSendCardMsg massSendCardMsg = (MassSendCardMsg) other;
        return o.b(this.userName, massSendCardMsg.userName) && o.b(this.nickName, massSendCardMsg.nickName) && o.b(this.orderId, massSendCardMsg.orderId) && o.b(this.msgId, massSendCardMsg.msgId) && o.b(this.svrId, massSendCardMsg.svrId) && o.b(this.isExposed, massSendCardMsg.isExposed) && o.b(this.isValidExposed, massSendCardMsg.isValidExposed) && o.b(this.isExpand, massSendCardMsg.isExpand) && o.b(this.isPlaceTop, massSendCardMsg.isPlaceTop) && o.b(this.createTime, massSendCardMsg.createTime) && o.b(this.rankSessionId, massSendCardMsg.rankSessionId) && o.b(this.isBigPic, massSendCardMsg.isBigPic) && o.b(this.items, massSendCardMsg.items);
    }

    public final Long getCreateTime() {
        return this.createTime;
    }

    public final List<MassSendCardMsgItem> getItems() {
        return this.items;
    }

    public final Long getMsgId() {
        return this.msgId;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final Long getOrderId() {
        return this.orderId;
    }

    public final String getRankSessionId() {
        return this.rankSessionId;
    }

    public final Long getSvrId() {
        return this.svrId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        String str = this.userName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l16 = this.orderId;
        int iHashCode3 = (iHashCode2 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.msgId;
        int iHashCode4 = (iHashCode3 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.svrId;
        int iHashCode5 = (iHashCode4 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Boolean bool = this.isExposed;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isValidExposed;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isExpand;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isPlaceTop;
        int iHashCode9 = (iHashCode8 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Long l19 = this.createTime;
        int iHashCode10 = (iHashCode9 + (l19 == null ? 0 : l19.hashCode())) * 31;
        String str3 = this.rankSessionId;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool5 = this.isBigPic;
        int iHashCode12 = (iHashCode11 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        List<MassSendCardMsgItem> list = this.items;
        return iHashCode12 + (list != null ? list.hashCode() : 0);
    }

    public final Boolean isBigPic() {
        return this.isBigPic;
    }

    public final Boolean isExpand() {
        return this.isExpand;
    }

    public final Boolean isExposed() {
        return this.isExposed;
    }

    public final Boolean isPlaceTop() {
        return this.isPlaceTop;
    }

    public final Boolean isValidExposed() {
        return this.isValidExposed;
    }

    public final List<Object> toList() {
        return c0.i(this.userName, this.nickName, this.orderId, this.msgId, this.svrId, this.isExposed, this.isValidExposed, this.isExpand, this.isPlaceTop, this.createTime, this.rankSessionId, this.isBigPic, this.items);
    }

    public String toString() {
        return "MassSendCardMsg(userName=" + this.userName + ", nickName=" + this.nickName + ", orderId=" + this.orderId + ", msgId=" + this.msgId + ", svrId=" + this.svrId + ", isExposed=" + this.isExposed + ", isValidExposed=" + this.isValidExposed + ", isExpand=" + this.isExpand + ", isPlaceTop=" + this.isPlaceTop + ", createTime=" + this.createTime + ", rankSessionId=" + this.rankSessionId + ", isBigPic=" + this.isBigPic + ", items=" + this.items + ')';
    }

    public MassSendCardMsg(String str, String str2, Long l16, Long l17, Long l18, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Long l19, String str3, Boolean bool5, List<MassSendCardMsgItem> list) {
        this.userName = str;
        this.nickName = str2;
        this.orderId = l16;
        this.msgId = l17;
        this.svrId = l18;
        this.isExposed = bool;
        this.isValidExposed = bool2;
        this.isExpand = bool3;
        this.isPlaceTop = bool4;
        this.createTime = l19;
        this.rankSessionId = str3;
        this.isBigPic = bool5;
        this.items = list;
    }

    public /* synthetic */ MassSendCardMsg(String str, String str2, Long l16, Long l17, Long l18, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Long l19, String str3, Boolean bool5, List list, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : l16, (i16 & 8) != 0 ? null : l17, (i16 & 16) != 0 ? null : l18, (i16 & 32) != 0 ? null : bool, (i16 & 64) != 0 ? null : bool2, (i16 & 128) != 0 ? null : bool3, (i16 & 256) != 0 ? null : bool4, (i16 & 512) != 0 ? null : l19, (i16 & 1024) != 0 ? null : str3, (i16 & 2048) != 0 ? null : bool5, (i16 & 4096) == 0 ? list : null);
    }
}

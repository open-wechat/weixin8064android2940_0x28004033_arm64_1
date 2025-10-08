package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011Jb\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tH\u00c6\u0001\u00a2\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010&J\t\u0010'\u001a\u00020\u0006H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\b\u0010\u0011R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e\u00a8\u0006)"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizNotifyTipsInfo;", "", "msgCount", "", "msgId", "userName", "", "content", "isBizContact", "", "coverUrl", "forceRoundHeader", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V", "getContent", "()Ljava/lang/String;", "getCoverUrl", "getForceRoundHeader", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMsgCount", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMsgId", "getUserName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tencent/pigeon/biz_base/BizNotifyTipsInfo;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizNotifyTipsInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String content;
    private final String coverUrl;
    private final Boolean forceRoundHeader;
    private final Boolean isBizContact;
    private final Long msgCount;
    private final Long msgId;
    private final String userName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizNotifyTipsInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/BizNotifyTipsInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizNotifyTipsInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(1);
            return new BizNotifyTipsInfo(lValueOf, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2, (String) list.get(2), (String) list.get(3), (Boolean) list.get(4), (String) list.get(5), (Boolean) list.get(6));
        }
    }

    public BizNotifyTipsInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ BizNotifyTipsInfo copy$default(BizNotifyTipsInfo bizNotifyTipsInfo, Long l16, Long l17, String str, String str2, Boolean bool, String str3, Boolean bool2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = bizNotifyTipsInfo.msgCount;
        }
        if ((i16 & 2) != 0) {
            l17 = bizNotifyTipsInfo.msgId;
        }
        Long l18 = l17;
        if ((i16 & 4) != 0) {
            str = bizNotifyTipsInfo.userName;
        }
        String str4 = str;
        if ((i16 & 8) != 0) {
            str2 = bizNotifyTipsInfo.content;
        }
        String str5 = str2;
        if ((i16 & 16) != 0) {
            bool = bizNotifyTipsInfo.isBizContact;
        }
        Boolean bool3 = bool;
        if ((i16 & 32) != 0) {
            str3 = bizNotifyTipsInfo.coverUrl;
        }
        String str6 = str3;
        if ((i16 & 64) != 0) {
            bool2 = bizNotifyTipsInfo.forceRoundHeader;
        }
        return bizNotifyTipsInfo.copy(l16, l18, str4, str5, bool3, str6, bool2);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getMsgCount() {
        return this.msgCount;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getMsgId() {
        return this.msgId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* renamed from: component5, reason: from getter */
    public final Boolean getIsBizContact() {
        return this.isBizContact;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final Boolean getForceRoundHeader() {
        return this.forceRoundHeader;
    }

    public final BizNotifyTipsInfo copy(Long msgCount, Long msgId, String userName, String content, Boolean isBizContact, String coverUrl, Boolean forceRoundHeader) {
        return new BizNotifyTipsInfo(msgCount, msgId, userName, content, isBizContact, coverUrl, forceRoundHeader);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizNotifyTipsInfo)) {
            return false;
        }
        BizNotifyTipsInfo bizNotifyTipsInfo = (BizNotifyTipsInfo) other;
        return o.b(this.msgCount, bizNotifyTipsInfo.msgCount) && o.b(this.msgId, bizNotifyTipsInfo.msgId) && o.b(this.userName, bizNotifyTipsInfo.userName) && o.b(this.content, bizNotifyTipsInfo.content) && o.b(this.isBizContact, bizNotifyTipsInfo.isBizContact) && o.b(this.coverUrl, bizNotifyTipsInfo.coverUrl) && o.b(this.forceRoundHeader, bizNotifyTipsInfo.forceRoundHeader);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final Boolean getForceRoundHeader() {
        return this.forceRoundHeader;
    }

    public final Long getMsgCount() {
        return this.msgCount;
    }

    public final Long getMsgId() {
        return this.msgId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        Long l16 = this.msgCount;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        Long l17 = this.msgId;
        int iHashCode2 = (iHashCode + (l17 == null ? 0 : l17.hashCode())) * 31;
        String str = this.userName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.content;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isBizContact;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.coverUrl;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.forceRoundHeader;
        return iHashCode6 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isBizContact() {
        return this.isBizContact;
    }

    public final List<Object> toList() {
        return c0.i(this.msgCount, this.msgId, this.userName, this.content, this.isBizContact, this.coverUrl, this.forceRoundHeader);
    }

    public String toString() {
        return "BizNotifyTipsInfo(msgCount=" + this.msgCount + ", msgId=" + this.msgId + ", userName=" + this.userName + ", content=" + this.content + ", isBizContact=" + this.isBizContact + ", coverUrl=" + this.coverUrl + ", forceRoundHeader=" + this.forceRoundHeader + ')';
    }

    public BizNotifyTipsInfo(Long l16, Long l17, String str, String str2, Boolean bool, String str3, Boolean bool2) {
        this.msgCount = l16;
        this.msgId = l17;
        this.userName = str;
        this.content = str2;
        this.isBizContact = bool;
        this.coverUrl = str3;
        this.forceRoundHeader = bool2;
    }

    public /* synthetic */ BizNotifyTipsInfo(Long l16, Long l17, String str, String str2, Boolean bool, String str3, Boolean bool2, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : l17, (i16 & 4) != 0 ? null : str, (i16 & 8) != 0 ? null : str2, (i16 & 16) != 0 ? null : bool, (i16 & 32) != 0 ? null : str3, (i16 & 64) != 0 ? null : bool2);
    }
}

package com.tencent.pigeon.biz;

import gl.d4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJb\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010&J\t\u0010'\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\t\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0016\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014\u00a8\u0006)"}, d2 = {"Lcom/tencent/pigeon/biz/Conversation;", "", d4.COL_USERNAME, "", "nickname", "lastMsgDigest", d4.COL_UPDATETIME, "", "flag", "isPlaceTop", "", "createTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Long;)V", "getCreateTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFlag", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLastMsgDigest", "()Ljava/lang/String;", "getNickname", "getUpdateTime", "getUsername", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Long;)Lcom/tencent/pigeon/biz/Conversation;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class Conversation {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long createTime;
    private final Long flag;
    private final Boolean isPlaceTop;
    private final String lastMsgDigest;
    private final String nickname;
    private final Long updateTime;
    private final String username;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/Conversation$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/Conversation;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final Conversation fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            String str3 = (String) list.get(2);
            Object obj = list.get(3);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(4);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            Boolean bool = (Boolean) list.get(5);
            Object obj3 = list.get(6);
            return new Conversation(str, str2, str3, lValueOf, lValueOf2, bool, obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3);
        }
    }

    public Conversation() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ Conversation copy$default(Conversation conversation, String str, String str2, String str3, Long l16, Long l17, Boolean bool, Long l18, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = conversation.username;
        }
        if ((i16 & 2) != 0) {
            str2 = conversation.nickname;
        }
        String str4 = str2;
        if ((i16 & 4) != 0) {
            str3 = conversation.lastMsgDigest;
        }
        String str5 = str3;
        if ((i16 & 8) != 0) {
            l16 = conversation.updateTime;
        }
        Long l19 = l16;
        if ((i16 & 16) != 0) {
            l17 = conversation.flag;
        }
        Long l26 = l17;
        if ((i16 & 32) != 0) {
            bool = conversation.isPlaceTop;
        }
        Boolean bool2 = bool;
        if ((i16 & 64) != 0) {
            l18 = conversation.createTime;
        }
        return conversation.copy(str, str4, str5, l19, l26, bool2, l18);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLastMsgDigest() {
        return this.lastMsgDigest;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getUpdateTime() {
        return this.updateTime;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getFlag() {
        return this.flag;
    }

    /* renamed from: component6, reason: from getter */
    public final Boolean getIsPlaceTop() {
        return this.isPlaceTop;
    }

    /* renamed from: component7, reason: from getter */
    public final Long getCreateTime() {
        return this.createTime;
    }

    public final Conversation copy(String username, String nickname, String lastMsgDigest, Long updateTime, Long flag, Boolean isPlaceTop, Long createTime) {
        return new Conversation(username, nickname, lastMsgDigest, updateTime, flag, isPlaceTop, createTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Conversation)) {
            return false;
        }
        Conversation conversation = (Conversation) other;
        return o.b(this.username, conversation.username) && o.b(this.nickname, conversation.nickname) && o.b(this.lastMsgDigest, conversation.lastMsgDigest) && o.b(this.updateTime, conversation.updateTime) && o.b(this.flag, conversation.flag) && o.b(this.isPlaceTop, conversation.isPlaceTop) && o.b(this.createTime, conversation.createTime);
    }

    public final Long getCreateTime() {
        return this.createTime;
    }

    public final Long getFlag() {
        return this.flag;
    }

    public final String getLastMsgDigest() {
        return this.lastMsgDigest;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final Long getUpdateTime() {
        return this.updateTime;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.username;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickname;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastMsgDigest;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l16 = this.updateTime;
        int iHashCode4 = (iHashCode3 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.flag;
        int iHashCode5 = (iHashCode4 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Boolean bool = this.isPlaceTop;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l18 = this.createTime;
        return iHashCode6 + (l18 != null ? l18.hashCode() : 0);
    }

    public final Boolean isPlaceTop() {
        return this.isPlaceTop;
    }

    public final List<Object> toList() {
        return c0.i(this.username, this.nickname, this.lastMsgDigest, this.updateTime, this.flag, this.isPlaceTop, this.createTime);
    }

    public String toString() {
        return "Conversation(username=" + this.username + ", nickname=" + this.nickname + ", lastMsgDigest=" + this.lastMsgDigest + ", updateTime=" + this.updateTime + ", flag=" + this.flag + ", isPlaceTop=" + this.isPlaceTop + ", createTime=" + this.createTime + ')';
    }

    public Conversation(String str, String str2, String str3, Long l16, Long l17, Boolean bool, Long l18) {
        this.username = str;
        this.nickname = str2;
        this.lastMsgDigest = str3;
        this.updateTime = l16;
        this.flag = l17;
        this.isPlaceTop = bool;
        this.createTime = l18;
    }

    public /* synthetic */ Conversation(String str, String str2, String str3, Long l16, Long l17, Boolean bool, Long l18, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : str3, (i16 & 8) != 0 ? null : l16, (i16 & 16) != 0 ? null : l17, (i16 & 32) != 0 ? null : bool, (i16 & 64) != 0 ? null : l18);
    }
}

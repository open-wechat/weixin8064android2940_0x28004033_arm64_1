package com.tencent.pigeon.mega_video;

import gl.d4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010 J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0006\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f\u00a8\u0006#"}, d2 = {"Lcom/tencent/pigeon/mega_video/MegaVideoContact;", "", d4.COL_USERNAME, "", "avatarUrl", "nickname", "isFollowed", "", "followState", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;)V", "getAvatarUrl", "()Ljava/lang/String;", "getFollowState", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNickname", "getUsername", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;)Lcom/tencent/pigeon/mega_video/MegaVideoContact;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class MegaVideoContact {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String avatarUrl;
    private final Long followState;
    private final Boolean isFollowed;
    private final String nickname;
    private final String username;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/mega_video/MegaVideoContact$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/mega_video/MegaVideoContact;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MegaVideoContact fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            String str3 = (String) list.get(2);
            Boolean bool = (Boolean) list.get(3);
            Object obj = list.get(4);
            return new MegaVideoContact(str, str2, str3, bool, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj);
        }
    }

    public MegaVideoContact() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ MegaVideoContact copy$default(MegaVideoContact megaVideoContact, String str, String str2, String str3, Boolean bool, Long l16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = megaVideoContact.username;
        }
        if ((i16 & 2) != 0) {
            str2 = megaVideoContact.avatarUrl;
        }
        String str4 = str2;
        if ((i16 & 4) != 0) {
            str3 = megaVideoContact.nickname;
        }
        String str5 = str3;
        if ((i16 & 8) != 0) {
            bool = megaVideoContact.isFollowed;
        }
        Boolean bool2 = bool;
        if ((i16 & 16) != 0) {
            l16 = megaVideoContact.followState;
        }
        return megaVideoContact.copy(str, str4, str5, bool2, l16);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    /* renamed from: component3, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getIsFollowed() {
        return this.isFollowed;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getFollowState() {
        return this.followState;
    }

    public final MegaVideoContact copy(String str, String avatarUrl, String nickname, Boolean isFollowed, Long followState) {
        return new MegaVideoContact(str, avatarUrl, nickname, isFollowed, followState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MegaVideoContact)) {
            return false;
        }
        MegaVideoContact megaVideoContact = (MegaVideoContact) other;
        return o.b(this.username, megaVideoContact.username) && o.b(this.avatarUrl, megaVideoContact.avatarUrl) && o.b(this.nickname, megaVideoContact.nickname) && o.b(this.isFollowed, megaVideoContact.isFollowed) && o.b(this.followState, megaVideoContact.followState);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final Long getFollowState() {
        return this.followState;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.username;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.avatarUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nickname;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isFollowed;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l16 = this.followState;
        return iHashCode4 + (l16 != null ? l16.hashCode() : 0);
    }

    public final Boolean isFollowed() {
        return this.isFollowed;
    }

    public final List<Object> toList() {
        return c0.i(this.username, this.avatarUrl, this.nickname, this.isFollowed, this.followState);
    }

    public String toString() {
        return "MegaVideoContact(username=" + this.username + ", avatarUrl=" + this.avatarUrl + ", nickname=" + this.nickname + ", isFollowed=" + this.isFollowed + ", followState=" + this.followState + ')';
    }

    public MegaVideoContact(String str, String str2, String str3, Boolean bool, Long l16) {
        this.username = str;
        this.avatarUrl = str2;
        this.nickname = str3;
        this.isFollowed = bool;
        this.followState = l16;
    }

    public /* synthetic */ MegaVideoContact(String str, String str2, String str3, Boolean bool, Long l16, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : str3, (i16 & 8) != 0 ? null : bool, (i16 & 16) != 0 ? null : l16);
    }
}

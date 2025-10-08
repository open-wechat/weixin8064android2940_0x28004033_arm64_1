package com.tencent.pigeon.ting;

import gl.d4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ>\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aJ\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0006\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/pigeon/ting/TingFinderContactInfo;", "", d4.COL_USERNAME, "", "nickname", "headImageUrl", "isFollow", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getHeadImageUrl", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNickname", "getUsername", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tencent/pigeon/ting/TingFinderContactInfo;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class TingFinderContactInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String headImageUrl;
    private final Boolean isFollow;
    private final String nickname;
    private final String username;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/TingFinderContactInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ting/TingFinderContactInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TingFinderContactInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new TingFinderContactInfo((String) list.get(0), (String) list.get(1), (String) list.get(2), (Boolean) list.get(3));
        }
    }

    public TingFinderContactInfo() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ TingFinderContactInfo copy$default(TingFinderContactInfo tingFinderContactInfo, String str, String str2, String str3, Boolean bool, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = tingFinderContactInfo.username;
        }
        if ((i16 & 2) != 0) {
            str2 = tingFinderContactInfo.nickname;
        }
        if ((i16 & 4) != 0) {
            str3 = tingFinderContactInfo.headImageUrl;
        }
        if ((i16 & 8) != 0) {
            bool = tingFinderContactInfo.isFollow;
        }
        return tingFinderContactInfo.copy(str, str2, str3, bool);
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
    public final String getHeadImageUrl() {
        return this.headImageUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getIsFollow() {
        return this.isFollow;
    }

    public final TingFinderContactInfo copy(String username, String nickname, String headImageUrl, Boolean isFollow) {
        return new TingFinderContactInfo(username, nickname, headImageUrl, isFollow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TingFinderContactInfo)) {
            return false;
        }
        TingFinderContactInfo tingFinderContactInfo = (TingFinderContactInfo) other;
        return o.b(this.username, tingFinderContactInfo.username) && o.b(this.nickname, tingFinderContactInfo.nickname) && o.b(this.headImageUrl, tingFinderContactInfo.headImageUrl) && o.b(this.isFollow, tingFinderContactInfo.isFollow);
    }

    public final String getHeadImageUrl() {
        return this.headImageUrl;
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
        String str2 = this.nickname;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.headImageUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isFollow;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isFollow() {
        return this.isFollow;
    }

    public final List<Object> toList() {
        return c0.i(this.username, this.nickname, this.headImageUrl, this.isFollow);
    }

    public String toString() {
        return "TingFinderContactInfo(username=" + this.username + ", nickname=" + this.nickname + ", headImageUrl=" + this.headImageUrl + ", isFollow=" + this.isFollow + ')';
    }

    public TingFinderContactInfo(String str, String str2, String str3, Boolean bool) {
        this.username = str;
        this.nickname = str2;
        this.headImageUrl = str3;
        this.isFollow = bool;
    }

    public /* synthetic */ TingFinderContactInfo(String str, String str2, String str3, Boolean bool, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : str3, (i16 & 8) != 0 ? null : bool);
    }
}

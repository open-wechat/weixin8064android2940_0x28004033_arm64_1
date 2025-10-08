package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cJ\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/pigeon/biz/BizInteractiveUserInfo;", "", "headImgUrl", "", "nickname", "identityName", "identityType", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getHeadImgUrl", "()Ljava/lang/String;", "getIdentityName", "getIdentityType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNickname", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/tencent/pigeon/biz/BizInteractiveUserInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class BizInteractiveUserInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String headImgUrl;
    private final String identityName;
    private final Long identityType;
    private final String nickname;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizInteractiveUserInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizInteractiveUserInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizInteractiveUserInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            String str3 = (String) list.get(2);
            Object obj = list.get(3);
            return new BizInteractiveUserInfo(str, str2, str3, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj);
        }
    }

    public BizInteractiveUserInfo() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ BizInteractiveUserInfo copy$default(BizInteractiveUserInfo bizInteractiveUserInfo, String str, String str2, String str3, Long l16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = bizInteractiveUserInfo.headImgUrl;
        }
        if ((i16 & 2) != 0) {
            str2 = bizInteractiveUserInfo.nickname;
        }
        if ((i16 & 4) != 0) {
            str3 = bizInteractiveUserInfo.identityName;
        }
        if ((i16 & 8) != 0) {
            l16 = bizInteractiveUserInfo.identityType;
        }
        return bizInteractiveUserInfo.copy(str, str2, str3, l16);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadImgUrl() {
        return this.headImgUrl;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* renamed from: component3, reason: from getter */
    public final String getIdentityName() {
        return this.identityName;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getIdentityType() {
        return this.identityType;
    }

    public final BizInteractiveUserInfo copy(String headImgUrl, String nickname, String identityName, Long identityType) {
        return new BizInteractiveUserInfo(headImgUrl, nickname, identityName, identityType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizInteractiveUserInfo)) {
            return false;
        }
        BizInteractiveUserInfo bizInteractiveUserInfo = (BizInteractiveUserInfo) other;
        return o.b(this.headImgUrl, bizInteractiveUserInfo.headImgUrl) && o.b(this.nickname, bizInteractiveUserInfo.nickname) && o.b(this.identityName, bizInteractiveUserInfo.identityName) && o.b(this.identityType, bizInteractiveUserInfo.identityType);
    }

    public final String getHeadImgUrl() {
        return this.headImgUrl;
    }

    public final String getIdentityName() {
        return this.identityName;
    }

    public final Long getIdentityType() {
        return this.identityType;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public int hashCode() {
        String str = this.headImgUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickname;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.identityName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l16 = this.identityType;
        return iHashCode3 + (l16 != null ? l16.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.headImgUrl, this.nickname, this.identityName, this.identityType);
    }

    public String toString() {
        return "BizInteractiveUserInfo(headImgUrl=" + this.headImgUrl + ", nickname=" + this.nickname + ", identityName=" + this.identityName + ", identityType=" + this.identityType + ')';
    }

    public BizInteractiveUserInfo(String str, String str2, String str3, Long l16) {
        this.headImgUrl = str;
        this.nickname = str2;
        this.identityName = str3;
        this.identityType = l16;
    }

    public /* synthetic */ BizInteractiveUserInfo(String str, String str2, String str3, Long l16, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : str3, (i16 & 8) != 0 ? null : l16);
    }
}

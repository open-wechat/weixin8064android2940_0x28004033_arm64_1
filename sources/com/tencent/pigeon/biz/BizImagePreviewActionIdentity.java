package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cJ\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/pigeon/biz/BizImagePreviewActionIdentity;", "", "headImg", "", "nickName", "identityType", "", "identityName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getHeadImg", "()Ljava/lang/String;", "getIdentityName", "getIdentityType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNickName", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/tencent/pigeon/biz/BizImagePreviewActionIdentity;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizImagePreviewActionIdentity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String headImg;
    private final String identityName;
    private final Long identityType;
    private final String nickName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizImagePreviewActionIdentity$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizImagePreviewActionIdentity;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizImagePreviewActionIdentity fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            Object obj = list.get(2);
            return new BizImagePreviewActionIdentity(str, str2, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj, (String) list.get(3));
        }
    }

    public BizImagePreviewActionIdentity() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ BizImagePreviewActionIdentity copy$default(BizImagePreviewActionIdentity bizImagePreviewActionIdentity, String str, String str2, Long l16, String str3, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = bizImagePreviewActionIdentity.headImg;
        }
        if ((i16 & 2) != 0) {
            str2 = bizImagePreviewActionIdentity.nickName;
        }
        if ((i16 & 4) != 0) {
            l16 = bizImagePreviewActionIdentity.identityType;
        }
        if ((i16 & 8) != 0) {
            str3 = bizImagePreviewActionIdentity.identityName;
        }
        return bizImagePreviewActionIdentity.copy(str, str2, l16, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadImg() {
        return this.headImg;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getIdentityType() {
        return this.identityType;
    }

    /* renamed from: component4, reason: from getter */
    public final String getIdentityName() {
        return this.identityName;
    }

    public final BizImagePreviewActionIdentity copy(String headImg, String nickName, Long identityType, String identityName) {
        return new BizImagePreviewActionIdentity(headImg, nickName, identityType, identityName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizImagePreviewActionIdentity)) {
            return false;
        }
        BizImagePreviewActionIdentity bizImagePreviewActionIdentity = (BizImagePreviewActionIdentity) other;
        return o.b(this.headImg, bizImagePreviewActionIdentity.headImg) && o.b(this.nickName, bizImagePreviewActionIdentity.nickName) && o.b(this.identityType, bizImagePreviewActionIdentity.identityType) && o.b(this.identityName, bizImagePreviewActionIdentity.identityName);
    }

    public final String getHeadImg() {
        return this.headImg;
    }

    public final String getIdentityName() {
        return this.identityName;
    }

    public final Long getIdentityType() {
        return this.identityType;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public int hashCode() {
        String str = this.headImg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l16 = this.identityType;
        int iHashCode3 = (iHashCode2 + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str3 = this.identityName;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.headImg, this.nickName, this.identityType, this.identityName);
    }

    public String toString() {
        return "BizImagePreviewActionIdentity(headImg=" + this.headImg + ", nickName=" + this.nickName + ", identityType=" + this.identityType + ", identityName=" + this.identityName + ')';
    }

    public BizImagePreviewActionIdentity(String str, String str2, Long l16, String str3) {
        this.headImg = str;
        this.nickName = str2;
        this.identityType = l16;
        this.identityName = str3;
    }

    public /* synthetic */ BizImagePreviewActionIdentity(String str, String str2, Long l16, String str3, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : l16, (i16 & 8) != 0 ? null : str3);
    }
}

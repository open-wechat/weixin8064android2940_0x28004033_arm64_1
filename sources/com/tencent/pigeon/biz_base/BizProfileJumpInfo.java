package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ`\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010%J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0014\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010\u00a8\u0006("}, d2 = {"Lcom/tencent/pigeon/biz_base/BizProfileJumpInfo;", "", "userName", "", "addContactScene", "", "openArticleFromScene", "enterTarget", "bizFinderExtraData", "articleUrl", "bizFromScene", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getAddContactScene", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getArticleUrl", "()Ljava/lang/String;", "getBizFinderExtraData", "getBizFromScene", "getEnterTarget", "getOpenArticleFromScene", "getUserName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/tencent/pigeon/biz_base/BizProfileJumpInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizProfileJumpInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long addContactScene;
    private final String articleUrl;
    private final String bizFinderExtraData;
    private final Long bizFromScene;
    private final Long enterTarget;
    private final Long openArticleFromScene;
    private final String userName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizProfileJumpInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/BizProfileJumpInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizProfileJumpInfo fromList(List<? extends Object> list) {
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
            String str2 = (String) list.get(4);
            String str3 = (String) list.get(5);
            Object obj5 = list.get(6);
            return new BizProfileJumpInfo(str, lValueOf, lValueOf2, lValueOf3, str2, str3, obj5 instanceof Integer ? Long.valueOf(((Number) obj5).intValue()) : (Long) obj5);
        }
    }

    public BizProfileJumpInfo(String userName, Long l16, Long l17, Long l18, String str, String str2, Long l19) {
        o.g(userName, "userName");
        this.userName = userName;
        this.addContactScene = l16;
        this.openArticleFromScene = l17;
        this.enterTarget = l18;
        this.bizFinderExtraData = str;
        this.articleUrl = str2;
        this.bizFromScene = l19;
    }

    public static /* synthetic */ BizProfileJumpInfo copy$default(BizProfileJumpInfo bizProfileJumpInfo, String str, Long l16, Long l17, Long l18, String str2, String str3, Long l19, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = bizProfileJumpInfo.userName;
        }
        if ((i16 & 2) != 0) {
            l16 = bizProfileJumpInfo.addContactScene;
        }
        Long l26 = l16;
        if ((i16 & 4) != 0) {
            l17 = bizProfileJumpInfo.openArticleFromScene;
        }
        Long l27 = l17;
        if ((i16 & 8) != 0) {
            l18 = bizProfileJumpInfo.enterTarget;
        }
        Long l28 = l18;
        if ((i16 & 16) != 0) {
            str2 = bizProfileJumpInfo.bizFinderExtraData;
        }
        String str4 = str2;
        if ((i16 & 32) != 0) {
            str3 = bizProfileJumpInfo.articleUrl;
        }
        String str5 = str3;
        if ((i16 & 64) != 0) {
            l19 = bizProfileJumpInfo.bizFromScene;
        }
        return bizProfileJumpInfo.copy(str, l26, l27, l28, str4, str5, l19);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getAddContactScene() {
        return this.addContactScene;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getOpenArticleFromScene() {
        return this.openArticleFromScene;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getEnterTarget() {
        return this.enterTarget;
    }

    /* renamed from: component5, reason: from getter */
    public final String getBizFinderExtraData() {
        return this.bizFinderExtraData;
    }

    /* renamed from: component6, reason: from getter */
    public final String getArticleUrl() {
        return this.articleUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final Long getBizFromScene() {
        return this.bizFromScene;
    }

    public final BizProfileJumpInfo copy(String userName, Long addContactScene, Long openArticleFromScene, Long enterTarget, String bizFinderExtraData, String articleUrl, Long bizFromScene) {
        o.g(userName, "userName");
        return new BizProfileJumpInfo(userName, addContactScene, openArticleFromScene, enterTarget, bizFinderExtraData, articleUrl, bizFromScene);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizProfileJumpInfo)) {
            return false;
        }
        BizProfileJumpInfo bizProfileJumpInfo = (BizProfileJumpInfo) other;
        return o.b(this.userName, bizProfileJumpInfo.userName) && o.b(this.addContactScene, bizProfileJumpInfo.addContactScene) && o.b(this.openArticleFromScene, bizProfileJumpInfo.openArticleFromScene) && o.b(this.enterTarget, bizProfileJumpInfo.enterTarget) && o.b(this.bizFinderExtraData, bizProfileJumpInfo.bizFinderExtraData) && o.b(this.articleUrl, bizProfileJumpInfo.articleUrl) && o.b(this.bizFromScene, bizProfileJumpInfo.bizFromScene);
    }

    public final Long getAddContactScene() {
        return this.addContactScene;
    }

    public final String getArticleUrl() {
        return this.articleUrl;
    }

    public final String getBizFinderExtraData() {
        return this.bizFinderExtraData;
    }

    public final Long getBizFromScene() {
        return this.bizFromScene;
    }

    public final Long getEnterTarget() {
        return this.enterTarget;
    }

    public final Long getOpenArticleFromScene() {
        return this.openArticleFromScene;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        int iHashCode = this.userName.hashCode() * 31;
        Long l16 = this.addContactScene;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.openArticleFromScene;
        int iHashCode3 = (iHashCode2 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.enterTarget;
        int iHashCode4 = (iHashCode3 + (l18 == null ? 0 : l18.hashCode())) * 31;
        String str = this.bizFinderExtraData;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.articleUrl;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l19 = this.bizFromScene;
        return iHashCode6 + (l19 != null ? l19.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.userName, this.addContactScene, this.openArticleFromScene, this.enterTarget, this.bizFinderExtraData, this.articleUrl, this.bizFromScene);
    }

    public String toString() {
        return "BizProfileJumpInfo(userName=" + this.userName + ", addContactScene=" + this.addContactScene + ", openArticleFromScene=" + this.openArticleFromScene + ", enterTarget=" + this.enterTarget + ", bizFinderExtraData=" + this.bizFinderExtraData + ", articleUrl=" + this.articleUrl + ", bizFromScene=" + this.bizFromScene + ')';
    }

    public /* synthetic */ BizProfileJumpInfo(String str, Long l16, Long l17, Long l18, String str2, String str3, Long l19, int i16, i iVar) {
        this(str, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : l17, (i16 & 8) != 0 ? null : l18, (i16 & 16) != 0 ? null : str2, (i16 & 32) != 0 ? null : str3, (i16 & 64) == 0 ? l19 : null);
    }
}

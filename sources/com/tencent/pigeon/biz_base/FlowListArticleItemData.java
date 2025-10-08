package com.tencent.pigeon.biz_base;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gl.d4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001fJ\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b\u00a8\u0006\""}, d2 = {"Lcom/tencent/pigeon/biz_base/FlowListArticleItemData;", "", "contentUrl", "", "itemShowType", "", FFmpegMetadataRetriever.METADATA_KEY_TITLE, d4.COL_USERNAME, "nickname", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContentUrl", "()Ljava/lang/String;", "getItemShowType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNickname", "getTitle", "getUsername", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tencent/pigeon/biz_base/FlowListArticleItemData;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class FlowListArticleItemData {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String contentUrl;
    private final Long itemShowType;
    private final String nickname;
    private final String title;
    private final String username;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/FlowListArticleItemData$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/FlowListArticleItemData;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FlowListArticleItemData fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            Object obj = list.get(1);
            return new FlowListArticleItemData(str, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj, (String) list.get(2), (String) list.get(3), (String) list.get(4));
        }
    }

    public FlowListArticleItemData() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ FlowListArticleItemData copy$default(FlowListArticleItemData flowListArticleItemData, String str, Long l16, String str2, String str3, String str4, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = flowListArticleItemData.contentUrl;
        }
        if ((i16 & 2) != 0) {
            l16 = flowListArticleItemData.itemShowType;
        }
        Long l17 = l16;
        if ((i16 & 4) != 0) {
            str2 = flowListArticleItemData.title;
        }
        String str5 = str2;
        if ((i16 & 8) != 0) {
            str3 = flowListArticleItemData.username;
        }
        String str6 = str3;
        if ((i16 & 16) != 0) {
            str4 = flowListArticleItemData.nickname;
        }
        return flowListArticleItemData.copy(str, l17, str5, str6, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getContentUrl() {
        return this.contentUrl;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getItemShowType() {
        return this.itemShowType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component4, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* renamed from: component5, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    public final FlowListArticleItemData copy(String contentUrl, Long itemShowType, String title, String username, String nickname) {
        return new FlowListArticleItemData(contentUrl, itemShowType, title, username, nickname);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowListArticleItemData)) {
            return false;
        }
        FlowListArticleItemData flowListArticleItemData = (FlowListArticleItemData) other;
        return o.b(this.contentUrl, flowListArticleItemData.contentUrl) && o.b(this.itemShowType, flowListArticleItemData.itemShowType) && o.b(this.title, flowListArticleItemData.title) && o.b(this.username, flowListArticleItemData.username) && o.b(this.nickname, flowListArticleItemData.nickname);
    }

    public final String getContentUrl() {
        return this.contentUrl;
    }

    public final Long getItemShowType() {
        return this.itemShowType;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.contentUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l16 = this.itemShowType;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.username;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nickname;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.contentUrl, this.itemShowType, this.title, this.username, this.nickname);
    }

    public String toString() {
        return "FlowListArticleItemData(contentUrl=" + this.contentUrl + ", itemShowType=" + this.itemShowType + ", title=" + this.title + ", username=" + this.username + ", nickname=" + this.nickname + ')';
    }

    public FlowListArticleItemData(String str, Long l16, String str2, String str3, String str4) {
        this.contentUrl = str;
        this.itemShowType = l16;
        this.title = str2;
        this.username = str3;
        this.nickname = str4;
    }

    public /* synthetic */ FlowListArticleItemData(String str, Long l16, String str2, String str3, String str4, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : str2, (i16 & 8) != 0 ? null : str3, (i16 & 16) != 0 ? null : str4);
    }
}

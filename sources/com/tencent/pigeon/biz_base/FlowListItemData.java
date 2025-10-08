package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u00c6\u0003J>\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010 J\t\u0010!\u001a\u00020\"H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006$"}, d2 = {"Lcom/tencent/pigeon/biz_base/FlowListItemData;", "", "type", "", "hasLocalMsg", "", "articleData", "Lcom/tencent/pigeon/biz_base/FlowListArticleItemData;", "finderData", "Lcom/tencent/pigeon/biz_base/FlowListFinderItemData;", "(Ljava/lang/Long;Ljava/lang/Boolean;Lcom/tencent/pigeon/biz_base/FlowListArticleItemData;Lcom/tencent/pigeon/biz_base/FlowListFinderItemData;)V", "getArticleData", "()Lcom/tencent/pigeon/biz_base/FlowListArticleItemData;", "getFinderData", "()Lcom/tencent/pigeon/biz_base/FlowListFinderItemData;", "getHasLocalMsg", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/Boolean;Lcom/tencent/pigeon/biz_base/FlowListArticleItemData;Lcom/tencent/pigeon/biz_base/FlowListFinderItemData;)Lcom/tencent/pigeon/biz_base/FlowListItemData;", "equals", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class FlowListItemData {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final FlowListArticleItemData articleData;
    private final FlowListFinderItemData finderData;
    private final Boolean hasLocalMsg;
    private final Long type;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/FlowListItemData$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/FlowListItemData;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FlowListItemData fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Boolean bool = (Boolean) list.get(1);
            List<? extends Object> list2 = (List) list.get(2);
            FlowListArticleItemData flowListArticleItemDataFromList = list2 != null ? FlowListArticleItemData.INSTANCE.fromList(list2) : null;
            List<? extends Object> list3 = (List) list.get(3);
            return new FlowListItemData(lValueOf, bool, flowListArticleItemDataFromList, list3 != null ? FlowListFinderItemData.INSTANCE.fromList(list3) : null);
        }
    }

    public FlowListItemData() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ FlowListItemData copy$default(FlowListItemData flowListItemData, Long l16, Boolean bool, FlowListArticleItemData flowListArticleItemData, FlowListFinderItemData flowListFinderItemData, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = flowListItemData.type;
        }
        if ((i16 & 2) != 0) {
            bool = flowListItemData.hasLocalMsg;
        }
        if ((i16 & 4) != 0) {
            flowListArticleItemData = flowListItemData.articleData;
        }
        if ((i16 & 8) != 0) {
            flowListFinderItemData = flowListItemData.finderData;
        }
        return flowListItemData.copy(l16, bool, flowListArticleItemData, flowListFinderItemData);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getHasLocalMsg() {
        return this.hasLocalMsg;
    }

    /* renamed from: component3, reason: from getter */
    public final FlowListArticleItemData getArticleData() {
        return this.articleData;
    }

    /* renamed from: component4, reason: from getter */
    public final FlowListFinderItemData getFinderData() {
        return this.finderData;
    }

    public final FlowListItemData copy(Long type, Boolean hasLocalMsg, FlowListArticleItemData articleData, FlowListFinderItemData finderData) {
        return new FlowListItemData(type, hasLocalMsg, articleData, finderData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowListItemData)) {
            return false;
        }
        FlowListItemData flowListItemData = (FlowListItemData) other;
        return o.b(this.type, flowListItemData.type) && o.b(this.hasLocalMsg, flowListItemData.hasLocalMsg) && o.b(this.articleData, flowListItemData.articleData) && o.b(this.finderData, flowListItemData.finderData);
    }

    public final FlowListArticleItemData getArticleData() {
        return this.articleData;
    }

    public final FlowListFinderItemData getFinderData() {
        return this.finderData;
    }

    public final Boolean getHasLocalMsg() {
        return this.hasLocalMsg;
    }

    public final Long getType() {
        return this.type;
    }

    public int hashCode() {
        Long l16 = this.type;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        Boolean bool = this.hasLocalMsg;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        FlowListArticleItemData flowListArticleItemData = this.articleData;
        int iHashCode3 = (iHashCode2 + (flowListArticleItemData == null ? 0 : flowListArticleItemData.hashCode())) * 31;
        FlowListFinderItemData flowListFinderItemData = this.finderData;
        return iHashCode3 + (flowListFinderItemData != null ? flowListFinderItemData.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[4];
        objArr[0] = this.type;
        objArr[1] = this.hasLocalMsg;
        FlowListArticleItemData flowListArticleItemData = this.articleData;
        objArr[2] = flowListArticleItemData != null ? flowListArticleItemData.toList() : null;
        FlowListFinderItemData flowListFinderItemData = this.finderData;
        objArr[3] = flowListFinderItemData != null ? flowListFinderItemData.toList() : null;
        return c0.i(objArr);
    }

    public String toString() {
        return "FlowListItemData(type=" + this.type + ", hasLocalMsg=" + this.hasLocalMsg + ", articleData=" + this.articleData + ", finderData=" + this.finderData + ')';
    }

    public FlowListItemData(Long l16, Boolean bool, FlowListArticleItemData flowListArticleItemData, FlowListFinderItemData flowListFinderItemData) {
        this.type = l16;
        this.hasLocalMsg = bool;
        this.articleData = flowListArticleItemData;
        this.finderData = flowListFinderItemData;
    }

    public /* synthetic */ FlowListItemData(Long l16, Boolean bool, FlowListArticleItemData flowListArticleItemData, FlowListFinderItemData flowListFinderItemData, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : bool, (i16 & 4) != 0 ? null : flowListArticleItemData, (i16 & 8) != 0 ? null : flowListFinderItemData);
    }
}

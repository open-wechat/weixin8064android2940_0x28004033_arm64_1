package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u0013\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bH\u00c6\u0003JF\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bJ\t\u0010\u001f\u001a\u00020 H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0013\u0010\f\u00a8\u0006\""}, d2 = {"Lcom/tencent/pigeon/biz_base/OpenFlowListParams;", "", "clickIndex", "", "hasNewMsgWhenClick", "", "unreadMsgContactCount", "data", "", "Lcom/tencent/pigeon/biz_base/FlowListItemData;", "(Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/util/List;)V", "getClickIndex", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getData", "()Ljava/util/List;", "getHasNewMsgWhenClick", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUnreadMsgContactCount", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/util/List;)Lcom/tencent/pigeon/biz_base/OpenFlowListParams;", "equals", "other", "hashCode", "", "toList", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class OpenFlowListParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long clickIndex;
    private final List<FlowListItemData> data;
    private final Boolean hasNewMsgWhenClick;
    private final Long unreadMsgContactCount;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/OpenFlowListParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/OpenFlowListParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final OpenFlowListParams fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Boolean bool = (Boolean) list.get(1);
            Object obj2 = list.get(2);
            return new OpenFlowListParams(lValueOf, bool, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2, (List) list.get(3));
        }
    }

    public OpenFlowListParams() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OpenFlowListParams copy$default(OpenFlowListParams openFlowListParams, Long l16, Boolean bool, Long l17, List list, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = openFlowListParams.clickIndex;
        }
        if ((i16 & 2) != 0) {
            bool = openFlowListParams.hasNewMsgWhenClick;
        }
        if ((i16 & 4) != 0) {
            l17 = openFlowListParams.unreadMsgContactCount;
        }
        if ((i16 & 8) != 0) {
            list = openFlowListParams.data;
        }
        return openFlowListParams.copy(l16, bool, l17, list);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getClickIndex() {
        return this.clickIndex;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getHasNewMsgWhenClick() {
        return this.hasNewMsgWhenClick;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getUnreadMsgContactCount() {
        return this.unreadMsgContactCount;
    }

    public final List<FlowListItemData> component4() {
        return this.data;
    }

    public final OpenFlowListParams copy(Long clickIndex, Boolean hasNewMsgWhenClick, Long unreadMsgContactCount, List<FlowListItemData> data) {
        return new OpenFlowListParams(clickIndex, hasNewMsgWhenClick, unreadMsgContactCount, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenFlowListParams)) {
            return false;
        }
        OpenFlowListParams openFlowListParams = (OpenFlowListParams) other;
        return o.b(this.clickIndex, openFlowListParams.clickIndex) && o.b(this.hasNewMsgWhenClick, openFlowListParams.hasNewMsgWhenClick) && o.b(this.unreadMsgContactCount, openFlowListParams.unreadMsgContactCount) && o.b(this.data, openFlowListParams.data);
    }

    public final Long getClickIndex() {
        return this.clickIndex;
    }

    public final List<FlowListItemData> getData() {
        return this.data;
    }

    public final Boolean getHasNewMsgWhenClick() {
        return this.hasNewMsgWhenClick;
    }

    public final Long getUnreadMsgContactCount() {
        return this.unreadMsgContactCount;
    }

    public int hashCode() {
        Long l16 = this.clickIndex;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        Boolean bool = this.hasNewMsgWhenClick;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l17 = this.unreadMsgContactCount;
        int iHashCode3 = (iHashCode2 + (l17 == null ? 0 : l17.hashCode())) * 31;
        List<FlowListItemData> list = this.data;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.clickIndex, this.hasNewMsgWhenClick, this.unreadMsgContactCount, this.data);
    }

    public String toString() {
        return "OpenFlowListParams(clickIndex=" + this.clickIndex + ", hasNewMsgWhenClick=" + this.hasNewMsgWhenClick + ", unreadMsgContactCount=" + this.unreadMsgContactCount + ", data=" + this.data + ')';
    }

    public OpenFlowListParams(Long l16, Boolean bool, Long l17, List<FlowListItemData> list) {
        this.clickIndex = l16;
        this.hasNewMsgWhenClick = bool;
        this.unreadMsgContactCount = l17;
        this.data = list;
    }

    public /* synthetic */ OpenFlowListParams(Long l16, Boolean bool, Long l17, List list, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : bool, (i16 & 4) != 0 ? null : l17, (i16 & 8) != 0 ? null : list);
    }
}

package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u0013\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H\u00c6\u0003J.\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/pigeon/biz/BizNotificationTabInfo;", "", "notifyMsgVersion", "", "tabList", "", "Lcom/tencent/pigeon/biz/NotifyTabInfo;", "(Ljava/lang/Long;Ljava/util/List;)V", "getNotifyMsgVersion", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTabList", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/util/List;)Lcom/tencent/pigeon/biz/BizNotificationTabInfo;", "equals", "", "other", "hashCode", "", "toList", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class BizNotificationTabInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long notifyMsgVersion;
    private final List<NotifyTabInfo> tabList;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizNotificationTabInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizNotificationTabInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizNotificationTabInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            return new BizNotificationTabInfo(obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj, (List) list.get(1));
        }
    }

    public BizNotificationTabInfo() {
        this(null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BizNotificationTabInfo copy$default(BizNotificationTabInfo bizNotificationTabInfo, Long l16, List list, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = bizNotificationTabInfo.notifyMsgVersion;
        }
        if ((i16 & 2) != 0) {
            list = bizNotificationTabInfo.tabList;
        }
        return bizNotificationTabInfo.copy(l16, list);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getNotifyMsgVersion() {
        return this.notifyMsgVersion;
    }

    public final List<NotifyTabInfo> component2() {
        return this.tabList;
    }

    public final BizNotificationTabInfo copy(Long notifyMsgVersion, List<NotifyTabInfo> tabList) {
        return new BizNotificationTabInfo(notifyMsgVersion, tabList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizNotificationTabInfo)) {
            return false;
        }
        BizNotificationTabInfo bizNotificationTabInfo = (BizNotificationTabInfo) other;
        return o.b(this.notifyMsgVersion, bizNotificationTabInfo.notifyMsgVersion) && o.b(this.tabList, bizNotificationTabInfo.tabList);
    }

    public final Long getNotifyMsgVersion() {
        return this.notifyMsgVersion;
    }

    public final List<NotifyTabInfo> getTabList() {
        return this.tabList;
    }

    public int hashCode() {
        Long l16 = this.notifyMsgVersion;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        List<NotifyTabInfo> list = this.tabList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.notifyMsgVersion, this.tabList);
    }

    public String toString() {
        return "BizNotificationTabInfo(notifyMsgVersion=" + this.notifyMsgVersion + ", tabList=" + this.tabList + ')';
    }

    public BizNotificationTabInfo(Long l16, List<NotifyTabInfo> list) {
        this.notifyMsgVersion = l16;
        this.tabList = list;
    }

    public /* synthetic */ BizNotificationTabInfo(Long l16, List list, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : list);
    }
}

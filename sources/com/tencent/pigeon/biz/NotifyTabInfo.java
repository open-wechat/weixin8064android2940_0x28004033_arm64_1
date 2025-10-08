package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0013\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ:\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\nR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/pigeon/biz/NotifyTabInfo;", "", "tabName", "", "notifyScene", "", "", "isDefaultTab", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNotifyScene", "()Ljava/util/List;", "getTabName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)Lcom/tencent/pigeon/biz/NotifyTabInfo;", "equals", "other", "hashCode", "", "toList", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class NotifyTabInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean isDefaultTab;
    private final List<Long> notifyScene;
    private final String tabName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/NotifyTabInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/NotifyTabInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final NotifyTabInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new NotifyTabInfo((String) list.get(0), (List) list.get(1), (Boolean) list.get(2));
        }
    }

    public NotifyTabInfo() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NotifyTabInfo copy$default(NotifyTabInfo notifyTabInfo, String str, List list, Boolean bool, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = notifyTabInfo.tabName;
        }
        if ((i16 & 2) != 0) {
            list = notifyTabInfo.notifyScene;
        }
        if ((i16 & 4) != 0) {
            bool = notifyTabInfo.isDefaultTab;
        }
        return notifyTabInfo.copy(str, list, bool);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTabName() {
        return this.tabName;
    }

    public final List<Long> component2() {
        return this.notifyScene;
    }

    /* renamed from: component3, reason: from getter */
    public final Boolean getIsDefaultTab() {
        return this.isDefaultTab;
    }

    public final NotifyTabInfo copy(String tabName, List<Long> notifyScene, Boolean isDefaultTab) {
        return new NotifyTabInfo(tabName, notifyScene, isDefaultTab);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotifyTabInfo)) {
            return false;
        }
        NotifyTabInfo notifyTabInfo = (NotifyTabInfo) other;
        return o.b(this.tabName, notifyTabInfo.tabName) && o.b(this.notifyScene, notifyTabInfo.notifyScene) && o.b(this.isDefaultTab, notifyTabInfo.isDefaultTab);
    }

    public final List<Long> getNotifyScene() {
        return this.notifyScene;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public int hashCode() {
        String str = this.tabName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Long> list = this.notifyScene;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.isDefaultTab;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isDefaultTab() {
        return this.isDefaultTab;
    }

    public final List<Object> toList() {
        return c0.i(this.tabName, this.notifyScene, this.isDefaultTab);
    }

    public String toString() {
        return "NotifyTabInfo(tabName=" + this.tabName + ", notifyScene=" + this.notifyScene + ", isDefaultTab=" + this.isDefaultTab + ')';
    }

    public NotifyTabInfo(String str, List<Long> list, Boolean bool) {
        this.tabName = str;
        this.notifyScene = list;
        this.isDefaultTab = bool;
    }

    public /* synthetic */ NotifyTabInfo(String str, List list, Boolean bool, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : list, (i16 & 4) != 0 ? null : bool);
    }
}

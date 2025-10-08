package com.tencent.pigeon.data_report;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001b\u0010\u0012\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007H\u00c6\u0003JB\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bJ\t\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR#\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/pigeon/data_report/ReportPageInfo;", "", "pageId", "", "pageName", "", "pageParams", "", "(Ljava/lang/Long;Ljava/lang/String;Ljava/util/Map;)V", "getPageId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPageName", "()Ljava/lang/String;", "getPageParams", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/util/Map;)Lcom/tencent/pigeon/data_report/ReportPageInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class ReportPageInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long pageId;
    private final String pageName;
    private final Map<String, Object> pageParams;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/data_report/ReportPageInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/data_report/ReportPageInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final ReportPageInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            return new ReportPageInfo(obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj, (String) list.get(1), (Map) list.get(2));
        }
    }

    public ReportPageInfo() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReportPageInfo copy$default(ReportPageInfo reportPageInfo, Long l16, String str, Map map, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = reportPageInfo.pageId;
        }
        if ((i16 & 2) != 0) {
            str = reportPageInfo.pageName;
        }
        if ((i16 & 4) != 0) {
            map = reportPageInfo.pageParams;
        }
        return reportPageInfo.copy(l16, str, map);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getPageId() {
        return this.pageId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    public final Map<String, Object> component3() {
        return this.pageParams;
    }

    public final ReportPageInfo copy(Long pageId, String pageName, Map<String, ? extends Object> pageParams) {
        return new ReportPageInfo(pageId, pageName, pageParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportPageInfo)) {
            return false;
        }
        ReportPageInfo reportPageInfo = (ReportPageInfo) other;
        return o.b(this.pageId, reportPageInfo.pageId) && o.b(this.pageName, reportPageInfo.pageName) && o.b(this.pageParams, reportPageInfo.pageParams);
    }

    public final Long getPageId() {
        return this.pageId;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final Map<String, Object> getPageParams() {
        return this.pageParams;
    }

    public int hashCode() {
        Long l16 = this.pageId;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        String str = this.pageName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.pageParams;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.pageId, this.pageName, this.pageParams);
    }

    public String toString() {
        return "ReportPageInfo(pageId=" + this.pageId + ", pageName=" + this.pageName + ", pageParams=" + this.pageParams + ')';
    }

    public ReportPageInfo(Long l16, String str, Map<String, ? extends Object> map) {
        this.pageId = l16;
        this.pageName = str;
        this.pageParams = map;
    }

    public /* synthetic */ ReportPageInfo(Long l16, String str, Map map, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : str, (i16 & 4) != 0 ? null : map);
    }
}

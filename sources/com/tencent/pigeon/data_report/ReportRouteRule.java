package com.tencent.pigeon.data_report;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\bJ2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/pigeon/data_report/ReportRouteRule;", "", "routeType", "", "routeRule", "isBatchReport", "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRouteRule", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRouteType", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)Lcom/tencent/pigeon/data_report/ReportRouteRule;", "equals", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class ReportRouteRule {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean isBatchReport;
    private final Long routeRule;
    private final Long routeType;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/data_report/ReportRouteRule$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/data_report/ReportRouteRule;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final ReportRouteRule fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(1);
            return new ReportRouteRule(lValueOf, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2, (Boolean) list.get(2));
        }
    }

    public ReportRouteRule() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ReportRouteRule copy$default(ReportRouteRule reportRouteRule, Long l16, Long l17, Boolean bool, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = reportRouteRule.routeType;
        }
        if ((i16 & 2) != 0) {
            l17 = reportRouteRule.routeRule;
        }
        if ((i16 & 4) != 0) {
            bool = reportRouteRule.isBatchReport;
        }
        return reportRouteRule.copy(l16, l17, bool);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getRouteType() {
        return this.routeType;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getRouteRule() {
        return this.routeRule;
    }

    /* renamed from: component3, reason: from getter */
    public final Boolean getIsBatchReport() {
        return this.isBatchReport;
    }

    public final ReportRouteRule copy(Long routeType, Long routeRule, Boolean isBatchReport) {
        return new ReportRouteRule(routeType, routeRule, isBatchReport);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportRouteRule)) {
            return false;
        }
        ReportRouteRule reportRouteRule = (ReportRouteRule) other;
        return o.b(this.routeType, reportRouteRule.routeType) && o.b(this.routeRule, reportRouteRule.routeRule) && o.b(this.isBatchReport, reportRouteRule.isBatchReport);
    }

    public final Long getRouteRule() {
        return this.routeRule;
    }

    public final Long getRouteType() {
        return this.routeType;
    }

    public int hashCode() {
        Long l16 = this.routeType;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        Long l17 = this.routeRule;
        int iHashCode2 = (iHashCode + (l17 == null ? 0 : l17.hashCode())) * 31;
        Boolean bool = this.isBatchReport;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isBatchReport() {
        return this.isBatchReport;
    }

    public final List<Object> toList() {
        return c0.i(this.routeType, this.routeRule, this.isBatchReport);
    }

    public String toString() {
        return "ReportRouteRule(routeType=" + this.routeType + ", routeRule=" + this.routeRule + ", isBatchReport=" + this.isBatchReport + ')';
    }

    public ReportRouteRule(Long l16, Long l17, Boolean bool) {
        this.routeType = l16;
        this.routeRule = l17;
        this.isBatchReport = bool;
    }

    public /* synthetic */ ReportRouteRule(Long l16, Long l17, Boolean bool, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : l17, (i16 & 4) != 0 ? null : bool);
    }
}

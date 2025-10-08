package oz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f323531a;

    /* renamed from: b, reason: collision with root package name */
    public final long f323532b;

    /* renamed from: c, reason: collision with root package name */
    public int f323533c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f323534d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f323535e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f323536f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f323537g;

    public v(String sessionId, long j16, int i16, HashMap feedLikeMap, HashMap feedCommentMap, HashMap feedClickList, HashMap feedBrowseTimeMsMap, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 4) != 0 ? 0 : i16;
        feedLikeMap = (i17 & 8) != 0 ? new HashMap() : feedLikeMap;
        feedCommentMap = (i17 & 16) != 0 ? new HashMap() : feedCommentMap;
        feedClickList = (i17 & 32) != 0 ? new HashMap() : feedClickList;
        feedBrowseTimeMsMap = (i17 & 64) != 0 ? new HashMap() : feedBrowseTimeMsMap;
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(feedLikeMap, "feedLikeMap");
        kotlin.jvm.internal.o.g(feedCommentMap, "feedCommentMap");
        kotlin.jvm.internal.o.g(feedClickList, "feedClickList");
        kotlin.jvm.internal.o.g(feedBrowseTimeMsMap, "feedBrowseTimeMsMap");
        this.f323531a = sessionId;
        this.f323532b = j16;
        this.f323533c = i16;
        this.f323534d = feedLikeMap;
        this.f323535e = feedCommentMap;
        this.f323536f = feedClickList;
        this.f323537g = feedBrowseTimeMsMap;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getSessionId", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
        SnsMethodCalculate.markEndTimeMs("getSessionId", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
        return this.f323531a;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
            return true;
        }
        if (!(obj instanceof v)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
            return false;
        }
        v vVar = (v) obj;
        if (!kotlin.jvm.internal.o.b(this.f323531a, vVar.f323531a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
            return false;
        }
        if (this.f323532b != vVar.f323532b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
            return false;
        }
        if (this.f323533c != vVar.f323533c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f323534d, vVar.f323534d)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f323535e, vVar.f323535e)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f323536f, vVar.f323536f)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f323537g, vVar.f323537g);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
        int iHashCode = (((((((((((this.f323531a.hashCode() * 31) + Long.hashCode(this.f323532b)) * 31) + Integer.hashCode(this.f323533c)) * 31) + this.f323534d.hashCode()) * 31) + this.f323535e.hashCode()) * 31) + this.f323536f.hashCode()) * 31) + this.f323537g.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
        String str = "Report16242Data(sessionId=" + this.f323531a + ", localNewestFeedId=" + this.f323532b + ", newFeedCount=" + this.f323533c + ", feedLikeMap=" + this.f323534d + ", feedCommentMap=" + this.f323535e + ", feedClickList=" + this.f323536f + ", feedBrowseTimeMsMap=" + this.f323537g + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
        return str;
    }
}

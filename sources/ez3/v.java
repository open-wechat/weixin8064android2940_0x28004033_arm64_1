package ez3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f224728a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f224729b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f224730c;

    public v(String indicator, ArrayList feedList, ArrayList userNames) {
        kotlin.jvm.internal.o.g(indicator, "indicator");
        kotlin.jvm.internal.o.g(feedList, "feedList");
        kotlin.jvm.internal.o.g(userNames, "userNames");
        this.f224728a = indicator;
        this.f224729b = feedList;
        this.f224730c = userNames;
    }

    public final ArrayList a() {
        SnsMethodCalculate.markStartTimeMs("getFeedList", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        SnsMethodCalculate.markEndTimeMs("getFeedList", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        return this.f224729b;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getIndicator", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        SnsMethodCalculate.markEndTimeMs("getIndicator", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        return this.f224728a;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
            return true;
        }
        if (!(obj instanceof v)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
            return false;
        }
        v vVar = (v) obj;
        if (!kotlin.jvm.internal.o.b(this.f224728a, vVar.f224728a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f224729b, vVar.f224729b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f224730c, vVar.f224730c);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        int iHashCode = (((this.f224728a.hashCode() * 31) + this.f224729b.hashCode()) * 31) + this.f224730c.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        String str = "SnsUnreadTier(indicator=" + this.f224728a + ", feedList=" + this.f224729b + ", userNames=" + this.f224730c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadTier");
        return str;
    }
}

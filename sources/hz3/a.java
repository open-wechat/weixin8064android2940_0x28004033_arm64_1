package hz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public long f265848a;

    /* renamed from: b, reason: collision with root package name */
    public int f265849b;

    /* renamed from: c, reason: collision with root package name */
    public int f265850c;

    /* renamed from: d, reason: collision with root package name */
    public String f265851d;

    /* renamed from: e, reason: collision with root package name */
    public int f265852e;

    /* renamed from: f, reason: collision with root package name */
    public String f265853f;

    /* renamed from: g, reason: collision with root package name */
    public String f265854g;

    /* renamed from: h, reason: collision with root package name */
    public int f265855h;

    public a(long j16, int i16, int i17, String nextPageFeedid, int i18, String show_username, String tips_uuid, int i19, int i26, i iVar) {
        j16 = (i26 & 1) != 0 ? 0L : j16;
        i16 = (i26 & 2) != 0 ? 0 : i16;
        i17 = (i26 & 4) != 0 ? 0 : i17;
        nextPageFeedid = (i26 & 8) != 0 ? "" : nextPageFeedid;
        i18 = (i26 & 16) != 0 ? 6 : i18;
        show_username = (i26 & 32) != 0 ? "" : show_username;
        tips_uuid = (i26 & 64) != 0 ? "" : tips_uuid;
        i19 = (i26 & 128) != 0 ? 0 : i19;
        o.g(nextPageFeedid, "nextPageFeedid");
        o.g(show_username, "show_username");
        o.g(tips_uuid, "tips_uuid");
        this.f265848a = j16;
        this.f265849b = i16;
        this.f265850c = i17;
        this.f265851d = nextPageFeedid;
        this.f265852e = i18;
        this.f265853f = show_username;
        this.f265854g = tips_uuid;
        this.f265855h = i19;
        SnsMethodCalculate.markStartTimeMs("access$getReportData$p", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        ArrayList arrayList = e.f265867e;
        SnsMethodCalculate.markEndTimeMs("access$getReportData$p", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        arrayList.add(this);
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getExposeCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        int i16 = this.f265849b;
        SnsMethodCalculate.markEndTimeMs("getExposeCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        return i16;
    }

    public final void b(int i16) {
        SnsMethodCalculate.markStartTimeMs("setFinderbar_unexpose_reason", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        this.f265852e = i16;
        SnsMethodCalculate.markEndTimeMs("setFinderbar_unexpose_reason", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            return true;
        }
        if (!(obj instanceof a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            return false;
        }
        a aVar = (a) obj;
        if (this.f265848a != aVar.f265848a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            return false;
        }
        if (this.f265849b != aVar.f265849b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            return false;
        }
        if (this.f265850c != aVar.f265850c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            return false;
        }
        if (!o.b(this.f265851d, aVar.f265851d)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            return false;
        }
        if (this.f265852e != aVar.f265852e) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            return false;
        }
        if (!o.b(this.f265853f, aVar.f265853f)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            return false;
        }
        if (!o.b(this.f265854g, aVar.f265854g)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            return false;
        }
        int i16 = this.f265855h;
        int i17 = aVar.f265855h;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        int iHashCode = (((((((((((((Long.hashCode(this.f265848a) * 31) + Integer.hashCode(this.f265849b)) * 31) + Integer.hashCode(this.f265850c)) * 31) + this.f265851d.hashCode()) * 31) + Integer.hashCode(this.f265852e)) * 31) + this.f265853f.hashCode()) * 31) + this.f265854g.hashCode()) * 31) + Integer.hashCode(this.f265855h);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        String str = "TierReportData(indicator=" + this.f265848a + ", exposeCount=" + this.f265849b + ", clickCount=" + this.f265850c + ", nextPageFeedid=" + this.f265851d + ", finderbar_unexpose_reason=" + this.f265852e + ", show_username=" + this.f265853f + ", tips_uuid=" + this.f265854g + ", content_type=" + this.f265855h + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        return str;
    }
}

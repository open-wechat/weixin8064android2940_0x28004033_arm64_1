package tw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f367526a;

    /* renamed from: b, reason: collision with root package name */
    public final int f367527b;

    /* renamed from: c, reason: collision with root package name */
    public final String f367528c;

    public a(int i16, int i17, String keyword) {
        o.g(keyword, "keyword");
        this.f367526a = i16;
        this.f367527b = i17;
        this.f367528c = keyword;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
            return true;
        }
        if (!(obj instanceof a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
            return false;
        }
        a aVar = (a) obj;
        if (this.f367526a != aVar.f367526a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
            return false;
        }
        if (this.f367527b != aVar.f367527b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
            return false;
        }
        boolean zB = o.b(this.f367528c, aVar.f367528c);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
        int iHashCode = (((Integer.hashCode(this.f367526a) * 31) + Integer.hashCode(this.f367527b)) * 31) + this.f367528c.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
        String str = "ContentMatchResult(startPos=" + this.f367526a + ", endPos=" + this.f367527b + ", keyword=" + this.f367528c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.keywords.SnsKeywordMatcher$ContentMatchResult");
        return str;
    }
}

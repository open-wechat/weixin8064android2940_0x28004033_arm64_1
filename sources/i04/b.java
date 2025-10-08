package i04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f266002a;

    /* renamed from: b, reason: collision with root package name */
    public String f266003b;

    public b(int i16, String scrollWord, int i17, i iVar) {
        i16 = (i17 & 1) != 0 ? -1 : i16;
        scrollWord = (i17 & 2) != 0 ? "idle" : scrollWord;
        o.g(scrollWord, "scrollWord");
        this.f266002a = i16;
        this.f266003b = scrollWord;
    }

    public final void a(String str) {
        SnsMethodCalculate.markStartTimeMs("setScrollWord", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
        o.g(str, "<set-?>");
        this.f266003b = str;
        SnsMethodCalculate.markEndTimeMs("setScrollWord", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
            return true;
        }
        if (!(obj instanceof b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
            return false;
        }
        b bVar = (b) obj;
        if (this.f266002a != bVar.f266002a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
            return false;
        }
        boolean zB = o.b(this.f266003b, bVar.f266003b);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
        int iHashCode = (Integer.hashCode(this.f266002a) * 31) + this.f266003b.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
        String str = "ScrollState(scrollState=" + this.f266002a + ", scrollWord=" + this.f266003b + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.monitor.ScrollState");
        return str;
    }
}

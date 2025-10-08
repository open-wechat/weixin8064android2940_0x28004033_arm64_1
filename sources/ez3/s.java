package ez3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public boolean f224725a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f224726b;

    /* renamed from: c, reason: collision with root package name */
    public nz3.p f224727c;

    public s(boolean z16, boolean z17, nz3.p pVar, int i16, kotlin.jvm.internal.i iVar) {
        z17 = (i16 & 2) != 0 ? false : z17;
        pVar = (i16 & 4) != 0 ? null : pVar;
        this.f224725a = z16;
        this.f224726b = z17;
        this.f224727c = pVar;
    }

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("getExpose", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
        boolean z16 = this.f224725a;
        SnsMethodCalculate.markEndTimeMs("getExpose", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
        return z16;
    }

    public final boolean b() {
        SnsMethodCalculate.markStartTimeMs("getIndicator", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
        boolean z16 = this.f224726b;
        SnsMethodCalculate.markEndTimeMs("getIndicator", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
        return z16;
    }

    public final nz3.p c() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
        nz3.p pVar = this.f224727c;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
        return pVar;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
            return true;
        }
        if (!(obj instanceof s)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
            return false;
        }
        s sVar = (s) obj;
        if (this.f224725a != sVar.f224725a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
            return false;
        }
        if (this.f224726b != sVar.f224726b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f224727c, sVar.f224727c);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
        int iHashCode = ((Boolean.hashCode(this.f224725a) * 31) + Boolean.hashCode(this.f224726b)) * 31;
        nz3.p pVar = this.f224727c;
        int iHashCode2 = iHashCode + (pVar == null ? 0 : pVar.hashCode());
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
        String str = "SnsUnreadPair(expose=" + this.f224725a + ", indicator=" + this.f224726b + ", info=" + this.f224727c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
        return str;
    }
}

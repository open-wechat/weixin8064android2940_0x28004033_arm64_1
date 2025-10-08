package dz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public int f217603a;

    /* renamed from: b, reason: collision with root package name */
    public int f217604b;

    /* renamed from: c, reason: collision with root package name */
    public int f217605c;

    /* renamed from: d, reason: collision with root package name */
    public int f217606d;

    public i(int i16, int i17, int i18, int i19, int i26, kotlin.jvm.internal.i iVar) {
        i16 = (i26 & 1) != 0 ? 0 : i16;
        i17 = (i26 & 2) != 0 ? 0 : i17;
        i18 = (i26 & 4) != 0 ? 0 : i18;
        i19 = (i26 & 8) != 0 ? 0 : i19;
        this.f217603a = i16;
        this.f217604b = i17;
        this.f217605c = i18;
        this.f217606d = i19;
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getFinderEntranceEnableType", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
        int i16 = this.f217603a;
        SnsMethodCalculate.markEndTimeMs("getFinderEntranceEnableType", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
        return i16;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
            return true;
        }
        if (!(obj instanceof i)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
            return false;
        }
        i iVar = (i) obj;
        if (this.f217603a != iVar.f217603a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
            return false;
        }
        if (this.f217604b != iVar.f217604b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
            return false;
        }
        if (this.f217605c != iVar.f217605c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
            return false;
        }
        int i16 = this.f217606d;
        int i17 = iVar.f217606d;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
        int iHashCode = (((((Integer.hashCode(this.f217603a) * 31) + Integer.hashCode(this.f217604b)) * 31) + Integer.hashCode(this.f217605c)) * 31) + Integer.hashCode(this.f217606d);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
        String str = "FinderEntranceData(finderEntranceEnableType=" + this.f217603a + ", finderEntranceMaxCountNoUser=" + this.f217604b + ", finderEntranceMaxCountNoFeed=" + this.f217605c + ", finderEntranceMaxCountNormal=" + this.f217606d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData");
        return str;
    }
}

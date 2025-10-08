package pz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nz3.p;
import pw3.x0;

/* loaded from: classes4.dex */
public final class a extends pb3.a {

    /* renamed from: d */
    public final p f331939d;

    /* renamed from: e */
    public final boolean f331940e;

    public /* synthetic */ a(p pVar, boolean z16, int i16, i iVar) {
        this(pVar, (i16 & 2) != 0 ? true : z16);
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        a other = (a) obj;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        o.g(other, "other");
        p pVar = other.f331939d;
        boolean z16 = false;
        if (pVar.isAd()) {
            SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        } else {
            p pVar2 = this.f331939d;
            if (pVar2.compareContent(pVar) && x0.t0(pVar2.G0()).equals(x0.t0(pVar.G0())) && o.b(pVar2.c1(), pVar.c1())) {
                SnsMethodCalculate.markStartTimeMs("getForceUpdateFlag", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
                long j16 = pVar2.L1;
                SnsMethodCalculate.markEndTimeMs("getForceUpdateFlag", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
                SnsMethodCalculate.markStartTimeMs("getForceUpdateFlag", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
                long j17 = pVar.L1;
                SnsMethodCalculate.markEndTimeMs("getForceUpdateFlag", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
                if (j16 == j17) {
                    z16 = true;
                }
            }
            SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        }
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        return z16;
    }

    @Override // pb3.a
    public Object clone() {
        SnsMethodCalculate.markStartTimeMs("clone", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        Object objClone = super.clone();
        SnsMethodCalculate.markEndTimeMs("clone", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        return objClone;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        SnsMethodCalculate.markStartTimeMs("compareTo", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        a other = (a) obj;
        SnsMethodCalculate.markStartTimeMs("compareTo", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        o.g(other, "other");
        p pVar = other.f331939d;
        int createTime = pVar.getCreateTime();
        p pVar2 = this.f331939d;
        int i16 = createTime != pVar2.getCreateTime() ? o.i(pVar.getCreateTime(), pVar2.getCreateTime()) : pVar.f1().compareTo(pVar2.f1());
        SnsMethodCalculate.markEndTimeMs("compareTo", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        SnsMethodCalculate.markEndTimeMs("compareTo", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        return i16;
    }

    @Override // pb3.a
    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        if (!(obj instanceof a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
            return false;
        }
        boolean zB = o.b(v(), ((a) obj).v());
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        return zB;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:160:0x0097. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00f3 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x016a  */
    @Override // pb3.a, c75.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int h() {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pz3.a.h():int");
    }

    public final p k() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        return this.f331939d;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        String string = this.f331939d.toString();
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        return string;
    }

    @Override // pb3.d
    public String v() {
        SnsMethodCalculate.markStartTimeMs("getUniqueId", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        p pVar = this.f331939d;
        String str = (pVar.isAd() ? "ad_table_" : "sns_table_") + '_' + pVar.Z0();
        SnsMethodCalculate.markEndTimeMs("getUniqueId", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveListItem");
        return str;
    }

    public a(p info, boolean z16) {
        o.g(info, "info");
        this.f331939d = info;
        this.f331940e = z16;
    }
}

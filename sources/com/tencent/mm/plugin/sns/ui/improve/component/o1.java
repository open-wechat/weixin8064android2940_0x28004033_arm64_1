package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class o1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f159075a;

    /* renamed from: b, reason: collision with root package name */
    public final int f159076b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f159077c;

    public o1(int i16, int i17, ArrayList snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        this.f159075a = i16;
        this.f159076b = i17;
        this.f159077c = snapshot;
    }

    public final ArrayList a() {
        SnsMethodCalculate.markStartTimeMs("getSnapshot", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
        SnsMethodCalculate.markEndTimeMs("getSnapshot", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
        return this.f159077c;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
            return true;
        }
        if (!(obj instanceof o1)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
            return false;
        }
        o1 o1Var = (o1) obj;
        if (this.f159075a != o1Var.f159075a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
            return false;
        }
        if (this.f159076b != o1Var.f159076b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f159077c, o1Var.f159077c);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
        int iHashCode = (((Integer.hashCode(this.f159075a) * 31) + Integer.hashCode(this.f159076b)) * 31) + this.f159077c.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
        String str = "ImproveSnapshotStruct(firstVisiblePosition=" + this.f159075a + ", lastVisiblePosition=" + this.f159076b + ", snapshot=" + this.f159077c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
        return str;
    }
}

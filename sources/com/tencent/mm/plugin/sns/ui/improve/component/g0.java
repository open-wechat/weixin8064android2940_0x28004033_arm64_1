package com.tencent.mm.plugin.sns.ui.improve.component;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f159015a;

    /* renamed from: b, reason: collision with root package name */
    public final pz3.a f159016b;

    /* renamed from: c, reason: collision with root package name */
    public final View f159017c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f159018d;

    public g0(int i16, pz3.a item, View view, Rect pos) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(pos, "pos");
        this.f159015a = i16;
        this.f159016b = item;
        this.f159017c = view;
        this.f159018d = pos;
    }

    public final pz3.a a() {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
        return this.f159016b;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
            return true;
        }
        if (!(obj instanceof g0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
            return false;
        }
        g0 g0Var = (g0) obj;
        if (this.f159015a != g0Var.f159015a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f159016b, g0Var.f159016b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f159017c, g0Var.f159017c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f159018d, g0Var.f159018d);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
        int iHashCode = (((((Integer.hashCode(this.f159015a) * 31) + this.f159016b.hashCode()) * 31) + this.f159017c.hashCode()) * 31) + this.f159018d.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
        String str = "ImproveItemSnapshot(index=" + this.f159015a + ", item=" + this.f159016b + ", view=" + this.f159017c + ", pos=" + this.f159018d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveItemSnapshot");
        return str;
    }
}

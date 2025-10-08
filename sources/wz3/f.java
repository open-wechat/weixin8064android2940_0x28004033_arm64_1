package wz3;

import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final qu3.z f418374a;

    /* renamed from: b, reason: collision with root package name */
    public final qu3.a0 f418375b;

    /* renamed from: c, reason: collision with root package name */
    public final qu3.a0 f418376c;

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup.LayoutParams f418377d;

    /* renamed from: e, reason: collision with root package name */
    public final e f418378e;

    public f(qu3.z thumb, qu3.a0 sight, qu3.a0 breakSight, ViewGroup.LayoutParams layoutParams, e playState) {
        kotlin.jvm.internal.o.g(thumb, "thumb");
        kotlin.jvm.internal.o.g(sight, "sight");
        kotlin.jvm.internal.o.g(breakSight, "breakSight");
        kotlin.jvm.internal.o.g(playState, "playState");
        this.f418374a = thumb;
        this.f418375b = sight;
        this.f418376c = breakSight;
        this.f418377d = layoutParams;
        this.f418378e = playState;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$UIModel");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$UIModel");
            return true;
        }
        if (!(obj instanceof f)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$UIModel");
            return false;
        }
        f fVar = (f) obj;
        if (!kotlin.jvm.internal.o.b(this.f418374a, fVar.f418374a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$UIModel");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f418375b, fVar.f418375b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$UIModel");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f418376c, fVar.f418376c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$UIModel");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f418377d, fVar.f418377d)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$UIModel");
            return false;
        }
        e eVar = this.f418378e;
        e eVar2 = fVar.f418378e;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$UIModel");
        return eVar == eVar2;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$UIModel");
        int iHashCode = ((((this.f418374a.hashCode() * 31) + this.f418375b.hashCode()) * 31) + this.f418376c.hashCode()) * 31;
        ViewGroup.LayoutParams layoutParams = this.f418377d;
        int iHashCode2 = ((iHashCode + (layoutParams == null ? 0 : layoutParams.hashCode())) * 31) + this.f418378e.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$UIModel");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$UIModel");
        String str = "UIModel(thumb=" + this.f418374a + ", sight=" + this.f418375b + ", breakSight=" + this.f418376c + ", uiLayoutParams=" + this.f418377d + ", playState=" + this.f418378e + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$UIModel");
        return str;
    }
}

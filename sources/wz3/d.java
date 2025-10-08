package wz3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final c f418346a;

    /* renamed from: b, reason: collision with root package name */
    public final qu3.a0 f418347b;

    /* renamed from: c, reason: collision with root package name */
    public final qu3.a0 f418348c;

    /* renamed from: d, reason: collision with root package name */
    public final FrameLayout.LayoutParams f418349d;

    public d(c command, qu3.a0 sight, qu3.a0 breakSight, FrameLayout.LayoutParams layoutParams) {
        kotlin.jvm.internal.o.g(command, "command");
        kotlin.jvm.internal.o.g(sight, "sight");
        kotlin.jvm.internal.o.g(breakSight, "breakSight");
        this.f418346a = command;
        this.f418347b = sight;
        this.f418348c = breakSight;
        this.f418349d = layoutParams;
    }

    public final FrameLayout.LayoutParams a() {
        SnsMethodCalculate.markStartTimeMs("getBreakFrameLayoutParams", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$PlayInfo");
        SnsMethodCalculate.markEndTimeMs("getBreakFrameLayoutParams", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$PlayInfo");
        return this.f418349d;
    }

    public final c b() {
        SnsMethodCalculate.markStartTimeMs("getCommand", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$PlayInfo");
        SnsMethodCalculate.markEndTimeMs("getCommand", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$PlayInfo");
        return this.f418346a;
    }
}

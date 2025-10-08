package com.tencent.mm.feature.performance.adpf;

import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Batch;
import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Critical;
import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Foreground;
import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Idle;

/* loaded from: classes10.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e1 f63469d = new e1();

    public e1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return ph5.c0.i(AdpfAnno$SchedulePolicy$Foreground.class, AdpfAnno$SchedulePolicy$Batch.class, AdpfAnno$SchedulePolicy$Idle.class, AdpfAnno$SchedulePolicy$Critical.class);
    }
}

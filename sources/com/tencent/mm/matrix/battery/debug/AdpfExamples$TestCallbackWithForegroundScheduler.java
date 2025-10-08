package com.tencent.mm.matrix.battery.debug;

import c70.d;
import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Foreground;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@AdpfAnno$SchedulePolicy$Foreground(multiProcessMode = true)
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016\u00a8\u0006\u0007"}, d2 = {"com/tencent/mm/matrix/battery/debug/AdpfExamples$TestCallbackWithForegroundScheduler", "Lc70/d;", "Loh5/f0;", "onSuspend", "onResume", "<init>", "()V", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AdpfExamples$TestCallbackWithForegroundScheduler extends d {
    public static final AdpfExamples$TestCallbackWithForegroundScheduler INSTANCE = new AdpfExamples$TestCallbackWithForegroundScheduler();

    private AdpfExamples$TestCallbackWithForegroundScheduler() {
        super("TestCallbackWithForegroundScheduler");
    }

    @Override // c70.d
    public void onResume() {
        m2.s("AdpfExamples", "couldResume", null);
    }

    @Override // c70.d
    public void onSuspend() {
        m2.s("AdpfExamples", "shouldPause", null);
    }
}

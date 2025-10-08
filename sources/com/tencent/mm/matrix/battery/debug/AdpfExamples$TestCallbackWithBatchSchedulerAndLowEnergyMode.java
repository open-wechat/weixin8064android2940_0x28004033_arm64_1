package com.tencent.mm.matrix.battery.debug;

import c70.c;
import c70.d;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$RunThreadsWithLowEnergy;
import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Batch;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.Metadata;
import ph5.p0;

@AdpfAnno$SchedulePolicy$Batch
@AdpfAnno$Callbacks$RunThreadsWithLowEnergy(suspendWhenFailed = true)
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\b\u00c7\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a8\u0006\u000b"}, d2 = {"com/tencent/mm/matrix/battery/debug/AdpfExamples$TestCallbackWithBatchSchedulerAndLowEnergyMode", "Lc70/d;", "Lc70/c;", "Loh5/f0;", "onSuspend", "onResume", "", "", "runThreadWithLowEnergy", "<init>", "()V", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AdpfExamples$TestCallbackWithBatchSchedulerAndLowEnergyMode extends d implements c {
    public static final AdpfExamples$TestCallbackWithBatchSchedulerAndLowEnergyMode INSTANCE = new AdpfExamples$TestCallbackWithBatchSchedulerAndLowEnergyMode();

    private AdpfExamples$TestCallbackWithBatchSchedulerAndLowEnergyMode() {
        super("TestCallbackWithBatchSchedulerAndLowEnergyMode");
    }

    @Override // c70.d
    public void onResume() {
        m2.s("AdpfExamples", "couldResume", null);
    }

    @Override // c70.d
    public void onSuspend() {
        m2.s("AdpfExamples", "shouldPause", null);
    }

    @Override // c70.c
    public List<Integer> runThreadWithLowEnergy() {
        return p0.f327427d;
    }
}

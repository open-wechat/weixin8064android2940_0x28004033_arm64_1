package com.tencent.mm.matrix.battery.debug;

import c70.b;
import c70.c;
import c70.d;
import c70.g;
import com.tencent.mm.feature.performance.adpf.IAdpfState;
import com.tencent.mm.feature.performance.adpf.k2;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$BindingUI;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$OnStatesChanged;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$RunThreadsWithLowEnergy;
import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Batch;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.b0;

@AdpfAnno$Callbacks$BindingUI(activityNames = {"com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI"})
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u00c7\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002\u00a2\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J \u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\"\u0010\u0011\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016\u00a8\u0006\u0019"}, d2 = {"com/tencent/mm/matrix/battery/debug/AdpfExamples$TestCallbackWithAdvancedConf", "Lc70/d;", "Lc70/c;", "Lc70/b;", "Loh5/f0;", "onSuspend", "onResume", "", "", "runThreadWithLowEnergy", "Lc70/g;", "allStates", "", "currState", "", "onOrOff", "onStateChanged", "tid", "I", "getTid", "()I", "setTid", "(I)V", "<init>", "()V", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
@AdpfAnno$SchedulePolicy$Batch
@AdpfAnno$Callbacks$RunThreadsWithLowEnergy
@AdpfAnno$Callbacks$OnStatesChanged(filter = {})
/* loaded from: classes10.dex */
public final class AdpfExamples$TestCallbackWithAdvancedConf extends d implements c, b {
    public static final AdpfExamples$TestCallbackWithAdvancedConf INSTANCE = new AdpfExamples$TestCallbackWithAdvancedConf();
    private static int tid;

    private AdpfExamples$TestCallbackWithAdvancedConf() {
        super("TestCallbackWithLowEnergyMode");
    }

    public final int getTid() {
        return tid;
    }

    @Override // c70.d
    public void onResume() {
        m2.s("AdpfExamples", "couldResume", null);
    }

    @Override // c70.b
    public void onStateChanged(g allStates, String currState, boolean z16) {
        o.g(allStates, "allStates");
        o.g(currState, "currState");
        m2.s("AdpfExamples", currState + ">>" + z16, null);
        boolean zActive = k2.f63494a.e(IAdpfState.STATE_BATTERY_TEMPERATURE_HIGH_CRITICAL).active();
        StringBuilder sb6 = new StringBuilder("isBattTempVeryHigh=");
        sb6.append(zActive);
        m2.s("AdpfExamples", sb6.toString(), null);
    }

    @Override // c70.d
    public void onSuspend() {
        m2.s("AdpfExamples", "shouldPause", null);
    }

    @Override // c70.c
    public List<Integer> runThreadWithLowEnergy() {
        m2.s("AdpfExamples", "runWithLowEnergy", null);
        return b0.c(Integer.valueOf(tid));
    }

    public final void setTid(int i16) {
        tid = i16;
    }
}

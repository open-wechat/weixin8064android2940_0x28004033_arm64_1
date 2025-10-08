package com.tencent.mm.feature.performance.adpf;

import com.tencent.matrix.lifecycle.IStatefulOwner;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u0000 \u00062\u00020\u0001:\u0002\u0007\bJ\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H\u0016\u00a8\u0006\t\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/mm/feature/performance/adpf/IAdpfState;", "Lcom/tencent/matrix/lifecycle/IStatefulOwner;", "", "getName", "Lcom/tencent/mm/feature/performance/adpf/IAdpfState$IMutableAdpfState;", "asMutable", "Companion", "com/tencent/mm/feature/performance/adpf/k2", "IMutableAdpfState", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public interface IAdpfState extends IStatefulOwner {
    public static final k2 Companion = k2.f63494a;
    public static final String STATE_BATTERY_LOW = "BattLevelLow";
    public static final String STATE_BATTERY_TEMPERATURE_HIGH = "BattTempHigh";
    public static final String STATE_BATTERY_TEMPERATURE_HIGH_CRITICAL = "BattTempHighCritical";
    public static final String STATE_BG_SCHEDULE = "BgSchedule";
    public static final String STATE_COMPOSITE_EMERGENCY = "CompositeEmergency";
    public static final String STATE_COMPOSITE_FG = "CompositeFg";
    public static final String STATE_COMPOSITE_IDLE_CHARGING = "CompositeIdleCharging";
    public static final String STATE_COMPOSITE_ON_VIPS = "CompositeVipFg";
    public static final String STATE_COMPOSITE_RESTRICTED = "CompositeRestricted";
    public static final String STATE_CPU_LOAD_HIGH = "CpuLoadHigh";
    public static final String STATE_CPU_LOAD_HIGH_CRITICAL = "CpuLoadHighCritical";
    public static final String STATE_FG = "PidFg";
    public static final String STATE_FG_MULTIPROCESS = "UidFg";
    public static final String STATE_MEMORY_LOW = "MemoryLow";
    public static final String STATE_ON_CHARGING = "OnCharging";
    public static final String STATE_ON_FINDER = "FinderFg";
    public static final String STATE_ON_LIVE = "LiveFg";
    public static final String STATE_ON_LIVE_ANCHOR = "LiveAnchorFg";
    public static final String STATE_ON_VOIP = "VoipFg";
    public static final String STATE_POWER_SAVE_MODE_ON = "PowerSaveMode";
    public static final String STATE_THERMAL_HIGH = "ThermalHigh";
    public static final String STATE_THERMAL_HIGH_CRITICAL = "ThermalHighCritical";
    public static final String STATE_UI_LAGGING = "UiLagging";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H&J\b\u0010\t\u001a\u00020\u0002H&J\b\u0010\n\u001a\u00020\u0002H&\u00a8\u0006\u000b\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/mm/feature/performance/adpf/IAdpfState$IMutableAdpfState;", "Lcom/tencent/mm/feature/performance/adpf/IAdpfState;", "", "active", "Lkotlin/Function1;", "", "Loh5/f0;", "onToggledCallback", "toggle", "turnOnSync", "turnOffSync", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
    public interface IMutableAdpfState extends IAdpfState {
        static /* synthetic */ boolean toggle$default(IMutableAdpfState iMutableAdpfState, boolean z16, di5.l lVar, int i16, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toggle");
            }
            if ((i16 & 2) != 0) {
                lVar = null;
            }
            return iMutableAdpfState.toggle(z16, lVar);
        }

        @Override // com.tencent.mm.feature.performance.adpf.IAdpfState, com.tencent.matrix.lifecycle.IStatefulOwner, com.tencent.matrix.lifecycle.l
        /* synthetic */ boolean active();

        @Override // com.tencent.mm.feature.performance.adpf.IAdpfState, com.tencent.matrix.lifecycle.IStatefulOwner
        /* synthetic */ void observeForever(com.tencent.matrix.lifecycle.k kVar);

        @Override // com.tencent.mm.feature.performance.adpf.IAdpfState, com.tencent.matrix.lifecycle.IStatefulOwner
        /* synthetic */ void observeWithLifecycle(androidx.lifecycle.y yVar, com.tencent.matrix.lifecycle.k kVar);

        @Override // com.tencent.mm.feature.performance.adpf.IAdpfState, com.tencent.matrix.lifecycle.IStatefulOwner
        /* synthetic */ void removeObserver(com.tencent.matrix.lifecycle.k kVar);

        boolean toggle(boolean z16, di5.l lVar);

        boolean turnOffSync();

        boolean turnOnSync();
    }

    @Override // com.tencent.matrix.lifecycle.IStatefulOwner, com.tencent.matrix.lifecycle.l
    /* synthetic */ boolean active();

    default IMutableAdpfState asMutable() {
        return (IMutableAdpfState) this;
    }

    String getName();

    @Override // com.tencent.matrix.lifecycle.IStatefulOwner
    /* synthetic */ void observeForever(com.tencent.matrix.lifecycle.k kVar);

    @Override // com.tencent.matrix.lifecycle.IStatefulOwner
    /* synthetic */ void observeWithLifecycle(androidx.lifecycle.y yVar, com.tencent.matrix.lifecycle.k kVar);

    @Override // com.tencent.matrix.lifecycle.IStatefulOwner
    /* synthetic */ void removeObserver(com.tencent.matrix.lifecycle.k kVar);
}

package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f418368d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f418369e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f418370f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e[] f418371g;

    static {
        e eVar = new e("CANPLAY", 0);
        f418368d = eVar;
        e eVar2 = new e("PAUSE", 1);
        f418369e = eVar2;
        e eVar3 = new e("STOP", 2);
        f418370f = eVar3;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$PlayStates");
        e[] eVarArr = {eVar, eVar2, eVar3};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$PlayStates");
        f418371g = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$PlayStates");
        e eVar = (e) Enum.valueOf(e.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$PlayStates");
        return eVar;
    }

    public static e[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$PlayStates");
        e[] eVarArr = (e[]) f418371g.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$PlayStates");
        return eVarArr;
    }
}

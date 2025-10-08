package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class q0 {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f375983d;

    /* renamed from: e, reason: collision with root package name */
    public static final q0 f375984e;

    /* renamed from: f, reason: collision with root package name */
    public static final q0 f375985f;

    /* renamed from: g, reason: collision with root package name */
    public static final q0 f375986g;

    /* renamed from: h, reason: collision with root package name */
    public static final q0 f375987h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ q0[] f375988i;

    static {
        q0 q0Var = new q0("Playing", 0);
        f375983d = q0Var;
        q0 q0Var2 = new q0("Loading", 1);
        f375984e = q0Var2;
        q0 q0Var3 = new q0("Error", 2);
        f375985f = q0Var3;
        q0 q0Var4 = new q0("Pause", 3);
        f375986g = q0Var4;
        q0 q0Var5 = new q0("PauseAndErrorTv", 4);
        f375987h = q0Var5;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$PlayModel");
        q0[] q0VarArr = {q0Var, q0Var2, q0Var3, q0Var4, q0Var5};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$PlayModel");
        f375988i = q0VarArr;
        wh5.b.a(q0VarArr);
    }

    public q0(String str, int i16) {
    }

    public static q0 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$PlayModel");
        q0 q0Var = (q0) Enum.valueOf(q0.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$PlayModel");
        return q0Var;
    }

    public static q0[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$PlayModel");
        q0[] q0VarArr = (q0[]) f375988i.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$PlayModel");
        return q0VarArr;
    }
}

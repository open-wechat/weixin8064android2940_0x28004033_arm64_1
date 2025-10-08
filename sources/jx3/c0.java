package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class c0 {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f284500d;

    /* renamed from: e, reason: collision with root package name */
    public static final c0 f284501e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c0[] f284502f;

    static {
        c0 c0Var = new c0("PHOTO", 0);
        f284500d = c0Var;
        c0 c0Var2 = new c0("SIGHT_VIDEO", 1);
        f284501e = c0Var2;
        c0 c0Var3 = new c0("OTHER", 2);
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfoType");
        c0[] c0VarArr = {c0Var, c0Var2, c0Var3};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfoType");
        f284502f = c0VarArr;
        wh5.b.a(c0VarArr);
    }

    public c0(String str, int i16) {
    }

    public static c0 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfoType");
        c0 c0Var = (c0) Enum.valueOf(c0.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfoType");
        return c0Var;
    }

    public static c0[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfoType");
        c0[] c0VarArr = (c0[]) f284502f.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfoType");
        return c0VarArr;
    }
}

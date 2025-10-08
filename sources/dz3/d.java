package dz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f217572e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f217573f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f217574g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f217575h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f217576i;

    /* renamed from: m, reason: collision with root package name */
    public static final d f217577m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ d[] f217578n;

    /* renamed from: d, reason: collision with root package name */
    public final int f217579d;

    static {
        d dVar = new d("CANCEL", 0, 0);
        f217572e = dVar;
        d dVar2 = new d("ALBUM", 1, 1);
        f217573f = dVar2;
        d dVar3 = new d("RECORD", 2, 3);
        f217574g = dVar3;
        d dVar4 = new d("FINDER", 3, 6);
        f217575h = dVar4;
        d dVar5 = new d("SECOND_CUT", 4, 7);
        f217576i = dVar5;
        d dVar6 = new d("SPRING", 5, 8);
        f217577m = dVar6;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.EntranceType");
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.EntranceType");
        f217578n = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16, int i17) {
        this.f217579d = i17;
    }

    public static d valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.EntranceType");
        d dVar = (d) Enum.valueOf(d.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.EntranceType");
        return dVar;
    }

    public static d[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.EntranceType");
        d[] dVarArr = (d[]) f217578n.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.EntranceType");
        return dVarArr;
    }

    public final int h() {
        SnsMethodCalculate.markStartTimeMs("getValue", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.EntranceType");
        SnsMethodCalculate.markEndTimeMs("getValue", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.EntranceType");
        return this.f217579d;
    }
}

package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f256855d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f256856e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f256857f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f256858g;

    /* renamed from: h, reason: collision with root package name */
    public static final j f256859h;

    /* renamed from: i, reason: collision with root package name */
    public static final j f256860i;

    /* renamed from: m, reason: collision with root package name */
    public static final j f256861m;

    /* renamed from: n, reason: collision with root package name */
    public static final j f256862n;

    /* renamed from: o, reason: collision with root package name */
    public static final j f256863o;

    /* renamed from: p, reason: collision with root package name */
    public static final j f256864p;

    /* renamed from: q, reason: collision with root package name */
    public static final j f256865q;

    /* renamed from: r, reason: collision with root package name */
    public static final j f256866r;

    /* renamed from: s, reason: collision with root package name */
    public static final j f256867s;

    /* renamed from: t, reason: collision with root package name */
    public static final j f256868t;

    /* renamed from: u, reason: collision with root package name */
    public static final j f256869u;

    /* renamed from: v, reason: collision with root package name */
    public static final j f256870v;

    /* renamed from: w, reason: collision with root package name */
    public static final j f256871w;

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ j[] f256872x;

    static {
        j jVar = new j("Unknown", 0);
        f256855d = jVar;
        j jVar2 = new j("HitCache", 1);
        f256856e = jVar2;
        j jVar3 = new j("EnqueueDownload", 2);
        f256857f = jVar3;
        j jVar4 = new j("StartDownload", 3);
        f256858g = jVar4;
        j jVar5 = new j("StartImageLoader", 4);
        f256859h = jVar5;
        j jVar6 = new j("CdnDownloadFinished", 5);
        f256860i = jVar6;
        j jVar7 = new j("ImageLoaderFinished", 6);
        f256861m = jVar7;
        j jVar8 = new j("CallbackToUI", 7);
        f256862n = jVar8;
        j jVar9 = new j("LoadCancelByFling", 8);
        f256863o = jVar9;
        j jVar10 = new j("LoadCancelByExit", 9);
        f256864p = jVar10;
        j jVar11 = new j("CancelAndNeverLoadAgain", 10);
        j jVar12 = new j("ShowBitmapSuccess", 11);
        f256865q = jVar12;
        j jVar13 = new j("ShowBitmapFailButDownloadSuccess", 12);
        f256866r = jVar13;
        j jVar14 = new j("FallbackDownload", 13);
        f256867s = jVar14;
        j jVar15 = new j("DownloadFail", 14);
        f256868t = jVar15;
        j jVar16 = new j("ProcessFail", 15);
        f256869u = jVar16;
        j jVar17 = new j("NetSceneSnsDownloadFinishSuccess", 16);
        f256870v = jVar17;
        j jVar18 = new j("NetSceneSnsDownloadFinishError", 17);
        f256871w = jVar18;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.report.LoadStage");
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.report.LoadStage");
        f256872x = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16) {
    }

    public static j valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.report.LoadStage");
        j jVar = (j) Enum.valueOf(j.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.report.LoadStage");
        return jVar;
    }

    public static j[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.report.LoadStage");
        j[] jVarArr = (j[]) f256872x.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.report.LoadStage");
        return jVarArr;
    }
}

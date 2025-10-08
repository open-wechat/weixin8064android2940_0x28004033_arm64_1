package tz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f368340d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f368341e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f368342f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f368343g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ f[] f368344h;

    static {
        f fVar = new f("NORMAL", 0);
        f368340d = fVar;
        f fVar2 = new f("DOWNLOADING_BIG_IMG", 1);
        f368341e = fVar2;
        f fVar3 = new f("DOWNLOAD_BIG_IMAGE_FAIL", 2);
        f368342f = fVar3;
        f fVar4 = new f("DOWNLOAD_BIG_IMAGE_SUC", 3);
        f368343g = fVar4;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$LivePhotoDownloadState");
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$LivePhotoDownloadState");
        f368344h = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$LivePhotoDownloadState");
        f fVar = (f) Enum.valueOf(f.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$LivePhotoDownloadState");
        return fVar;
    }

    public static f[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$LivePhotoDownloadState");
        f[] fVarArr = (f[]) f368344h.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$LivePhotoDownloadState");
        return fVarArr;
    }
}

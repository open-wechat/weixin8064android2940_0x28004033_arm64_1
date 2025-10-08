package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class i implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final String f307559d;

    /* renamed from: e, reason: collision with root package name */
    public final String f307560e;

    /* renamed from: f, reason: collision with root package name */
    public final String f307561f;

    /* renamed from: g, reason: collision with root package name */
    public final String f307562g;

    /* renamed from: h, reason: collision with root package name */
    public final int f307563h;

    /* renamed from: i, reason: collision with root package name */
    public final String f307564i;

    /* renamed from: m, reason: collision with root package name */
    public final String f307565m;

    /* renamed from: n, reason: collision with root package name */
    public final int f307566n;

    /* renamed from: o, reason: collision with root package name */
    public final int f307567o;

    /* renamed from: p, reason: collision with root package name */
    public final int f307568p;

    /* renamed from: q, reason: collision with root package name */
    public long f307569q;

    public i(String str, String str2, String str3, String str4, int i16, String str5, String str6, int i17, int i18, int i19) {
        this.f307559d = str;
        this.f307560e = str2;
        this.f307561f = str3;
        this.f307562g = str4;
        this.f307563h = i16;
        this.f307564i = str5;
        this.f307565m = str6;
        this.f307566n = i17;
        this.f307567o = i18;
        this.f307568p = i19;
    }

    public String a() {
        SnsMethodCalculate.markStartTimeMs("getTraceid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
        SnsMethodCalculate.markEndTimeMs("getTraceid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$ReportInfo");
        return this.f307560e;
    }
}

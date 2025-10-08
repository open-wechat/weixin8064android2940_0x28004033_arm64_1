package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes15.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public String f155230a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f155231b = 0;

    /* renamed from: c, reason: collision with root package name */
    public String f155232c = "";

    /* renamed from: d, reason: collision with root package name */
    public int f155233d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f155234e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f155235f = -1;

    /* renamed from: g, reason: collision with root package name */
    public long f155236g = -1;

    /* renamed from: h, reason: collision with root package name */
    public long f155237h = -1;

    /* renamed from: i, reason: collision with root package name */
    public long f155238i = -1;

    public q(p pVar) {
    }

    public static String a(q qVar) {
        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
        qVar.getClass();
        SnsMethodCalculate.markStartTimeMs("toKvStatString", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
        StringBuilder sb6 = new StringBuilder(1024);
        sb6.append(qVar.f155230a);
        sb6.append(',');
        sb6.append(qVar.f155231b);
        sb6.append(',');
        sb6.append(qVar.f155232c);
        sb6.append(',');
        sb6.append(qVar.f155233d);
        sb6.append(',');
        sb6.append(qVar.f155234e);
        sb6.append(',');
        sb6.append(qVar.f155235f);
        sb6.append(',');
        sb6.append(qVar.f155236g);
        sb6.append(',');
        sb6.append(qVar.f155237h);
        sb6.append(',');
        sb6.append(qVar.f155238i);
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("toKvStatString", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgDownloadInfo");
        return string;
    }
}

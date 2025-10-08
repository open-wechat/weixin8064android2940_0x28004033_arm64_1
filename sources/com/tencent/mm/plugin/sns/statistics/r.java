package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes15.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public String f155240a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f155241b = "";

    /* renamed from: c, reason: collision with root package name */
    public int f155242c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f155243d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f155244e = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f155245f = -1;

    public r(p pVar) {
    }

    public static String a(r rVar) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
        rVar.getClass();
        SnsMethodCalculate.markStartTimeMs("toKvStatString", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
        StringBuilder sb6 = new StringBuilder(1024);
        sb6.append(rVar.f155240a);
        sb6.append(',');
        sb6.append(rVar.f155241b);
        sb6.append(',');
        sb6.append(rVar.f155242c);
        sb6.append(',');
        sb6.append(rVar.f155243d);
        sb6.append(',');
        sb6.append(rVar.f155244e);
        sb6.append(',');
        sb6.append(rVar.f155245f);
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("toKvStatString", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.statistics.SnsImgStats$SnsImgUploadInfo");
        return string;
    }
}

package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class s3 implements CdnLogic.DownloadCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f136873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f136874e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f136875f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f136876g;

    public s3(long j16, String str, String str2, String str3) {
        this.f136873d = j16;
        this.f136874e = str;
        this.f136875f = str2;
        this.f136876g = str3;
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onC2CDownloadCompleted(String str, CdnLogic.C2CDownloadResult c2CDownloadResult) {
        CdnLogic.CronetTaskResult cronetTaskResult;
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "pag resource download end , cost\uff1a%s", Long.valueOf(System.currentTimeMillis() - this.f136873d));
        if (c2CDownloadResult != null && (cronetTaskResult = c2CDownloadResult.cronetTaskResult) != null && cronetTaskResult.performance != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "pag resource download end, fileId:%s, statusCode:%d, profile:%s", this.f136874e, Integer.valueOf(cronetTaskResult.statusCode), c2CDownloadResult.cronetTaskResult.performance);
        }
        Integer numValueOf = Integer.valueOf(c2CDownloadResult.errorCode);
        String str2 = this.f136876g;
        String str3 = this.f136875f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "pag resource download result.errorCode \uff1a%s\uff0c tempFilePath \uff1a%s , md5\uff1a%s , file downaload md5:%s ", numValueOf, str3, str2, w6.q(str3));
        int i16 = c2CDownloadResult.errorCode;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "pag resource download failed:%s", Integer.valueOf(i16));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 28);
        } else if (!w6.k(str3)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "pag resource download File fail:%s", str3);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 28);
        } else if (r4.i(str3, r4.e())) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 29);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 30);
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onDownloadProgressChanged(String str, long j16, long j17, boolean z16) {
    }
}

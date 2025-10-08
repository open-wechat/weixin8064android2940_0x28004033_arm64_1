package com.tencent.mm.plugin.collect.model.voice;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class h implements CdnLogic.DownloadCallback {

    /* renamed from: d */
    public final /* synthetic */ long f90752d;

    /* renamed from: e */
    public final /* synthetic */ String f90753e;

    /* renamed from: f */
    public final /* synthetic */ String f90754f;

    /* renamed from: g */
    public final /* synthetic */ String f90755g;

    /* renamed from: h */
    public final /* synthetic */ String f90756h;

    /* renamed from: i */
    public final /* synthetic */ String f90757i;

    public h(long j16, String str, String str2, String str3, String str4, String str5) {
        this.f90752d = j16;
        this.f90753e = str;
        this.f90754f = str2;
        this.f90755g = str3;
        this.f90756h = str4;
        this.f90757i = str5;
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onC2CDownloadCompleted(String str, CdnLogic.C2CDownloadResult c2CDownloadResult) throws Throwable {
        CdnLogic.CronetTaskResult cronetTaskResult;
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "voice resource download end , cost\uff1a%s", Long.valueOf(System.currentTimeMillis() - this.f90752d));
        if (c2CDownloadResult != null && (cronetTaskResult = c2CDownloadResult.cronetTaskResult) != null && cronetTaskResult.performance != null) {
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "voice resource download end, url:%s, statusCode:%d, profile:%s", this.f90753e, Integer.valueOf(cronetTaskResult.statusCode), c2CDownloadResult.cronetTaskResult.performance);
        }
        Integer numValueOf = Integer.valueOf(c2CDownloadResult.errorCode);
        String str2 = this.f90754f;
        String strQ = w6.q(str2);
        String str3 = this.f90755g;
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "voice resource download result.errorCode \uff1a%s\uff0c tempFilePath \uff1a%s , md5\uff1a%s , file downaload md5:%s ", numValueOf, str2, str3, strQ);
        int i16 = c2CDownloadResult.errorCode;
        if (i16 != 0) {
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "voice resource download failed:%s", Integer.valueOf(i16));
            return;
        }
        if (!w6.k(str2)) {
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "  download File fail:%s", str2);
            return;
        }
        if (!str3.equalsIgnoreCase(w6.q(str2))) {
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "download md5 check failed\uff0cmd5 :%s    ,  download md5:%s", str3, w6.q(str2));
            return;
        }
        String str4 = m.f90765j;
        w6.v(str4);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str4);
        String str5 = this.f90756h;
        sb6.append(str5);
        sb6.append(".pos");
        String string = sb6.toString();
        if (w6.k(string)) {
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", " has this voice resource before \uff0cfirst delete exist file", null);
            w6.h(string);
        }
        w6.c(str2, string);
        w6.h(str2);
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "copyFile form %s  to   %s", str2, string);
        g61.e eVarB = g61.e.b();
        String str6 = this.f90757i;
        eVarB.e(str5, string, str3, str6);
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "save config  posID\uff1a %s\uff0cvoicePath\uff1a%s \uff0c md5 \uff1a%s , version:%s", str5, string, str3, str6);
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "currentResID %s\u3001download ResID %s", m.f(), str5);
        if (m.f().equals(str5)) {
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "set currentResID  for new resource", null);
            m.n(str5);
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onDownloadProgressChanged(String str, long j16, long j17, boolean z16) {
    }
}

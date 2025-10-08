package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class t extends com.tencent.mm.pluginsdk.res.downloader.model.u {

    /* renamed from: l */
    public final long f179336l;

    /* renamed from: m */
    public final String f179337m;

    /* renamed from: n */
    public volatile byte[] f179338n;

    /* renamed from: o */
    public volatile boolean f179339o;

    public t(String str, int i16, String str2, boolean z16, long j16, String str3, int i17, long j17, int i18, int i19) {
        super(str, c0.b(str), String.valueOf(i16), "CheckResUpdate", str3, "GET", i17, i18, i19);
        this.f179337m = str2;
        this.f179336l = j16;
    }

    public static t d(com.tencent.mm.pluginsdk.res.downloader.model.n0 n0Var) {
        String str = n0Var.field_urlKey;
        int iO = x8.O(n0Var.field_fileVersion, 0);
        String str2 = n0Var.field_md5;
        String str3 = n0Var.field_groupId2;
        if (str3 == null) {
            str3 = "";
        }
        return new t(str, iO, str2, str3.equals("NewXml"), n0Var.field_reportId, n0Var.field_url, n0Var.field_maxRetryTimes, n0Var.field_fileSize, n0Var.field_networkType, n0Var.field_priority);
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.u
    public String b() {
        return c0.b(this.f179413a);
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.u
    public String c() {
        return "CheckResUpdate";
    }
}

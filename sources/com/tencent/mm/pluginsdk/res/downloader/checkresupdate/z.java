package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.midas.comm.log.util.APLogFileUtil;

/* loaded from: classes8.dex */
public final class z extends com.tencent.mm.pluginsdk.res.downloader.model.a {
    public final boolean A;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f179340m;

    /* renamed from: n, reason: collision with root package name */
    public final int f179341n;

    /* renamed from: o, reason: collision with root package name */
    public final int f179342o;

    /* renamed from: p, reason: collision with root package name */
    public final long f179343p;

    /* renamed from: q, reason: collision with root package name */
    public final String f179344q;

    /* renamed from: r, reason: collision with root package name */
    public final byte[] f179345r;

    /* renamed from: s, reason: collision with root package name */
    public final String f179346s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f179347t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f179348u;

    /* renamed from: v, reason: collision with root package name */
    public final String f179349v;

    /* renamed from: w, reason: collision with root package name */
    public final int f179350w;

    /* renamed from: x, reason: collision with root package name */
    public final int f179351x;

    /* renamed from: y, reason: collision with root package name */
    public final byte[] f179352y;

    /* renamed from: z, reason: collision with root package name */
    public final long f179353z;

    public z(String str, String str2, int i16, int i17, int i18, long j16, String str3, int i19, int i26, long j17, String str4, byte[] bArr, String str5, boolean z16, boolean z17, String str6, int i27, int i28, byte[] bArr2, long j18, boolean z18, boolean z19, int i29) {
        super(str, str2, String.valueOf(i16), i17, i18, c0.b(str2), j16, str3, "CheckResUpdate", z18 ? "NewXml" : "CGI", i29);
        this.f179341n = i19;
        this.f179342o = i26;
        this.f179343p = j17;
        this.f179344q = str4;
        this.f179345r = bArr;
        this.f179346s = str5;
        this.f179347t = z16;
        this.f179348u = z17;
        this.f179349v = str6;
        this.f179350w = i27;
        this.f179351x = i28;
        this.f179352y = bArr2;
        this.f179353z = j18;
        this.A = z18;
        this.f179340m = z19;
    }

    public com.tencent.mm.pluginsdk.res.downloader.model.n0 a() {
        com.tencent.mm.pluginsdk.res.downloader.model.n0 n0Var = new com.tencent.mm.pluginsdk.res.downloader.model.n0();
        n0Var.field_url = this.f179354a;
        n0Var.field_urlKey = this.f179355b;
        n0Var.field_fileVersion = this.f179356c;
        n0Var.field_networkType = this.f179357d;
        n0Var.field_maxRetryTimes = this.f179358e;
        n0Var.field_retryTimes = this.f179365l;
        n0Var.field_filePath = this.f179359f;
        n0Var.field_status = 0;
        n0Var.field_expireTime = this.f179360g;
        n0Var.field_groupId1 = this.f179362i;
        n0Var.field_groupId2 = this.f179363j;
        n0Var.field_md5 = this.f179361h;
        n0Var.field_priority = this.f179364k;
        n0Var.field_fileUpdated = this.f179340m;
        n0Var.field_resType = this.f179341n;
        n0Var.field_subType = this.f179342o;
        n0Var.field_reportId = this.f179343p;
        n0Var.field_sampleId = this.f179344q;
        n0Var.field_eccSignature = this.f179345r;
        n0Var.field_originalMd5 = this.f179346s;
        n0Var.field_fileCompress = this.f179347t;
        n0Var.field_fileEncrypt = this.f179348u;
        n0Var.field_encryptKey = this.f179349v;
        n0Var.field_keyVersion = this.f179350w;
        n0Var.field_fileSize = this.f179353z;
        n0Var.field_EID = this.f179351x;
        return n0Var;
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.a
    public String toString() {
        return "CheckResUpdateRequest | fileUpdated=" + this.f179340m + ", resType=" + this.f179341n + ", subType=" + this.f179342o + ", reportId=" + this.f179343p + ", sampleId='" + this.f179344q + "', originalMd5='" + this.f179346s + "', fileCompress=" + this.f179347t + ", fileEncrypt=" + this.f179348u + ", encryptKey='" + this.f179349v + "', keyVersion=" + this.f179350w + ", EID=" + this.f179351x + ", fileSize=" + this.f179353z + ", fromNewXml=" + this.A + APLogFileUtil.SEPARATOR_LOG + super.toString();
    }
}

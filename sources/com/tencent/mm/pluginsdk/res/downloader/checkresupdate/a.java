package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class a implements com.tencent.mm.pluginsdk.res.downloader.model.k {

    /* renamed from: a, reason: collision with root package name */
    public final String f179233a;

    /* renamed from: b, reason: collision with root package name */
    public final int f179234b;

    /* renamed from: c, reason: collision with root package name */
    public final int f179235c;

    /* renamed from: d, reason: collision with root package name */
    public final int f179236d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f179237e;

    /* renamed from: f, reason: collision with root package name */
    public final String f179238f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f179239g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f179240h;

    /* renamed from: i, reason: collision with root package name */
    public final String f179241i;

    /* renamed from: j, reason: collision with root package name */
    public final int f179242j;

    /* renamed from: k, reason: collision with root package name */
    public final byte[] f179243k;

    /* renamed from: l, reason: collision with root package name */
    public final String f179244l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f179245m;

    /* renamed from: n, reason: collision with root package name */
    public final long f179246n;

    /* renamed from: o, reason: collision with root package name */
    public final String f179247o;

    /* renamed from: p, reason: collision with root package name */
    public final String f179248p;

    /* renamed from: q, reason: collision with root package name */
    public final int f179249q;

    /* renamed from: r, reason: collision with root package name */
    public final int f179250r;

    public a(String str, int i16, int i17, int i18, boolean z16, String str2, boolean z17, boolean z18, String str3, int i19, byte[] bArr, String str4, boolean z19, long j16, String str5, String str6, int i26, int i27) {
        this.f179233a = str;
        this.f179234b = i16;
        this.f179235c = i17;
        this.f179236d = i18;
        this.f179237e = z16;
        this.f179238f = str2;
        this.f179239g = z17;
        this.f179240h = z18;
        this.f179241i = str3;
        this.f179242j = i19;
        this.f179243k = bArr;
        this.f179244l = str4;
        this.f179245m = z19;
        this.f179246n = j16;
        this.f179247o = str5;
        this.f179248p = str6;
        this.f179249q = i26;
        this.f179250r = i27;
    }

    public static a b(com.tencent.mm.pluginsdk.res.downloader.model.n0 n0Var) {
        String str = n0Var.field_urlKey;
        int i16 = n0Var.field_resType;
        int i17 = n0Var.field_subType;
        int iO = x8.O(n0Var.field_fileVersion, 0);
        boolean z16 = n0Var.field_fileUpdated;
        String str2 = n0Var.field_filePath;
        boolean z17 = n0Var.field_fileEncrypt;
        boolean z18 = n0Var.field_fileCompress;
        String str3 = n0Var.field_encryptKey;
        int i18 = n0Var.field_keyVersion;
        byte[] bArr = n0Var.field_eccSignature;
        String str4 = n0Var.field_originalMd5;
        String str5 = n0Var.field_groupId2;
        if (str5 == null) {
            str5 = "";
        }
        return new a(str, i16, i17, iO, z16, str2, z17, z18, str3, i18, bArr, str4, str5.equals("NewXml"), n0Var.field_reportId, n0Var.field_sampleId, n0Var.field_url, n0Var.field_maxRetryTimes, n0Var.field_retryTimes);
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.k
    public String a() {
        return this.f179233a;
    }
}

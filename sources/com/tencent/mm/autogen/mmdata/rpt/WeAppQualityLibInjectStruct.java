package com.tencent.mm.autogen.mmdata.rpt;

import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityLibInjectStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f59649d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59650e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59651f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f59652g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59653h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59654i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59655j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59656k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59657l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59658m = 0;

    /* renamed from: n, reason: collision with root package name */
    public String f59659n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f59660o = "";

    /* renamed from: p, reason: collision with root package name */
    public long f59661p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f59662q = 0;

    /* renamed from: r, reason: collision with root package name */
    public long f59663r = 0;

    /* renamed from: s, reason: collision with root package name */
    public long f59664s = 0;

    /* renamed from: t, reason: collision with root package name */
    public long f59665t = 0;

    /* renamed from: u, reason: collision with root package name */
    public String f59666u = "";

    /* renamed from: v, reason: collision with root package name */
    public long f59667v = 0;

    /* renamed from: w, reason: collision with root package name */
    public String f59668w = "";

    @Override // ql3.a
    public int g() {
        return 15815;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59649d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59650e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59651f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59652g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59653h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59654i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59655j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59656k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59657l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59658m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59659n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59660o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59661p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59662q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59663r);
        stringBuffer.append(",");
        stringBuffer.append(this.f59664s);
        stringBuffer.append(",");
        stringBuffer.append(this.f59665t);
        stringBuffer.append(",");
        stringBuffer.append(this.f59666u);
        stringBuffer.append(",");
        stringBuffer.append(this.f59667v);
        stringBuffer.append(",");
        stringBuffer.append(this.f59668w);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59649d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59650e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59651f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59652g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59653h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59654i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59655j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59656k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59657l);
        stringBuffer.append("\r\nisPreload:");
        stringBuffer.append(this.f59658m);
        stringBuffer.append("\r\nfileName:");
        stringBuffer.append(this.f59659n);
        stringBuffer.append("\r\nlibVersion:");
        stringBuffer.append(this.f59660o);
        stringBuffer.append("\r\nfileSize:");
        stringBuffer.append(this.f59661p);
        stringBuffer.append("\r\nengineType:");
        stringBuffer.append(this.f59662q);
        stringBuffer.append("\r\nuseCodeCache:");
        stringBuffer.append(this.f59663r);
        stringBuffer.append("\r\nuseIsolatedContext:");
        stringBuffer.append(this.f59664s);
        stringBuffer.append("\r\ncompileTime:");
        stringBuffer.append(this.f59665t);
        stringBuffer.append("\r\nengineVersion:");
        stringBuffer.append(this.f59666u);
        stringBuffer.append("\r\ncodeCacheType:");
        stringBuffer.append(this.f59667v);
        stringBuffer.append("\r\nexpt:");
        stringBuffer.append(this.f59668w);
        return stringBuffer.toString();
    }

    public WeAppQualityLibInjectStruct p(String str) {
        this.f59659n = b(DownloadInfo.FILENAME, str, true);
        return this;
    }
}

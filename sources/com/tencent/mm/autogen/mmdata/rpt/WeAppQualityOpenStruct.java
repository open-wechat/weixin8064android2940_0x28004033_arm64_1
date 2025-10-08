package com.tencent.mm.autogen.mmdata.rpt;

import fl.z;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityOpenStruct extends a {
    public long B;

    /* renamed from: g, reason: collision with root package name */
    public z f59672g;

    /* renamed from: p, reason: collision with root package name */
    public long f59681p;

    /* renamed from: t, reason: collision with root package name */
    public int f59685t;

    /* renamed from: u, reason: collision with root package name */
    public long f59686u;

    /* renamed from: v, reason: collision with root package name */
    public long f59687v;

    /* renamed from: z, reason: collision with root package name */
    public long f59691z;

    /* renamed from: d, reason: collision with root package name */
    public String f59669d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59670e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59671f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59673h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59674i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59675j = 0;

    /* renamed from: k, reason: collision with root package name */
    public String f59676k = "";

    /* renamed from: l, reason: collision with root package name */
    public long f59677l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f59678m = "";

    /* renamed from: n, reason: collision with root package name */
    public long f59679n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f59680o = "";

    /* renamed from: q, reason: collision with root package name */
    public String f59682q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f59683r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f59684s = "";

    /* renamed from: w, reason: collision with root package name */
    public String f59688w = "";

    /* renamed from: x, reason: collision with root package name */
    public String f59689x = "";

    /* renamed from: y, reason: collision with root package name */
    public String f59690y = "";
    public String A = "";

    @Override // ql3.a
    public int g() {
        return 16367;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59669d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59670e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59671f);
        stringBuffer.append(",");
        z zVar = this.f59672g;
        stringBuffer.append(zVar != null ? zVar.f231002d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59673h);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59674i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59675j);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59676k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59677l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59678m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59679n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59680o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59681p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59682q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59683r);
        stringBuffer.append(",");
        stringBuffer.append(this.f59684s);
        stringBuffer.append(",");
        stringBuffer.append(this.f59685t);
        stringBuffer.append(",");
        stringBuffer.append(this.f59686u);
        stringBuffer.append(",");
        stringBuffer.append(this.f59687v);
        stringBuffer.append(",");
        stringBuffer.append(this.f59688w);
        stringBuffer.append(",");
        stringBuffer.append(this.f59689x);
        stringBuffer.append(",");
        stringBuffer.append(this.f59690y);
        stringBuffer.append(",");
        stringBuffer.append(this.f59691z);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.A);
        stringBuffer.append(",");
        stringBuffer.append(this.B);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59669d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59670e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59671f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59672g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59673h);
        stringBuffer.append("\r\nCostTimeMs:0\r\nScene:");
        stringBuffer.append(this.f59674i);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59675j);
        stringBuffer.append("\r\nEndTimeStampMs:0\r\nnetworkType:");
        stringBuffer.append(this.f59676k);
        stringBuffer.append("\r\nisLaunch:");
        stringBuffer.append(this.f59677l);
        stringBuffer.append("\r\nUserName:");
        stringBuffer.append(this.f59678m);
        stringBuffer.append("\r\nloadingType:");
        stringBuffer.append(this.f59679n);
        stringBuffer.append("\r\nscene_data:");
        stringBuffer.append(this.f59680o);
        stringBuffer.append("\r\nrunningState:");
        stringBuffer.append(this.f59681p);
        stringBuffer.append("\r\npath:");
        stringBuffer.append(this.f59682q);
        stringBuffer.append("\r\nreload_referrer:");
        stringBuffer.append(this.f59683r);
        stringBuffer.append("\r\nreload_reason:");
        stringBuffer.append(this.f59684s);
        stringBuffer.append("\r\nuser_type:");
        stringBuffer.append(this.f59685t);
        stringBuffer.append("\r\nlaunchMode:");
        stringBuffer.append(this.f59686u);
        stringBuffer.append("\r\ncoldStartMode:");
        stringBuffer.append(this.f59687v);
        stringBuffer.append("\r\nshortLink:");
        stringBuffer.append(this.f59688w);
        stringBuffer.append("\r\nsessionId:");
        stringBuffer.append(this.f59689x);
        stringBuffer.append("\r\nSceneNote:");
        stringBuffer.append(this.f59690y);
        stringBuffer.append("\r\nWeakNetType:");
        stringBuffer.append(this.f59691z);
        stringBuffer.append("\r\nEngineType:0\r\nExptIOSUseByteCode:0\r\nPCXWebVersion:0\r\nPubLibVersion:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\nWXProcessColdStartTimestamp:");
        stringBuffer.append(this.B);
        return stringBuffer.toString();
    }
}

package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class SystemServiceHookStatusStruct extends a {

    /* renamed from: n, reason: collision with root package name */
    public int f58117n;

    /* renamed from: o, reason: collision with root package name */
    public long f58118o;

    /* renamed from: p, reason: collision with root package name */
    public int f58119p;

    /* renamed from: d, reason: collision with root package name */
    public int f58107d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f58108e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f58109f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f58110g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58111h = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f58112i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f58113j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f58114k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f58115l = "";

    /* renamed from: m, reason: collision with root package name */
    public final String f58116m = "";

    /* renamed from: q, reason: collision with root package name */
    public final String f58120q = "";

    /* renamed from: r, reason: collision with root package name */
    public final String f58121r = "";

    @Override // ql3.a
    public int g() {
        return 24550;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58107d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58108e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58109f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58110g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58111h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58112i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58113j);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f58114k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58115l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58116m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58117n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58118o);
        stringBuffer.append(",");
        stringBuffer.append(this.f58119p);
        stringBuffer.append(",");
        stringBuffer.append(this.f58120q);
        stringBuffer.append(",");
        stringBuffer.append(this.f58121r);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("HookResult:");
        stringBuffer.append(this.f58107d);
        stringBuffer.append("\r\nServiceName:");
        stringBuffer.append(this.f58108e);
        stringBuffer.append("\r\nMethodName:");
        stringBuffer.append(this.f58109f);
        stringBuffer.append("\r\nCurrentActivity:");
        stringBuffer.append(this.f58110g);
        stringBuffer.append("\r\nMethodStack:");
        stringBuffer.append(this.f58111h);
        stringBuffer.append("\r\nMethodTimeStamp:");
        stringBuffer.append(this.f58112i);
        stringBuffer.append("\r\nMethodOffsetTime:");
        stringBuffer.append(this.f58113j);
        stringBuffer.append("\r\nIsPermissionGranted:0\r\nProcessName:");
        stringBuffer.append(this.f58114k);
        stringBuffer.append("\r\nErrStack:");
        stringBuffer.append(this.f58115l);
        stringBuffer.append("\r\nRequirePermission:");
        stringBuffer.append(this.f58116m);
        stringBuffer.append("\r\nLogVersion:");
        stringBuffer.append(this.f58117n);
        stringBuffer.append("\r\nhookDuration:");
        stringBuffer.append(this.f58118o);
        stringBuffer.append("\r\nhookSuccessCount:");
        stringBuffer.append(this.f58119p);
        stringBuffer.append("\r\nbusinessTypeByStack:");
        stringBuffer.append(this.f58120q);
        stringBuffer.append("\r\nbussinessTypeByActivity:");
        stringBuffer.append(this.f58121r);
        stringBuffer.append("\r\nisBusinessMatch:0");
        return stringBuffer.toString();
    }
}

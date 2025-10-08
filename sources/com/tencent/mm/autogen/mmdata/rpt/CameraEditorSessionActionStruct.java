package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class CameraEditorSessionActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f52814d;

    /* renamed from: e, reason: collision with root package name */
    public int f52815e;

    /* renamed from: f, reason: collision with root package name */
    public int f52816f;

    /* renamed from: g, reason: collision with root package name */
    public int f52817g;

    /* renamed from: h, reason: collision with root package name */
    public int f52818h;

    /* renamed from: i, reason: collision with root package name */
    public int f52819i;

    /* renamed from: n, reason: collision with root package name */
    public int f52824n;

    /* renamed from: j, reason: collision with root package name */
    public String f52820j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f52821k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f52822l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f52823m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f52825o = "";

    /* renamed from: p, reason: collision with root package name */
    public final String f52826p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f52827q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f52828r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f52829s = "";

    @Override // ql3.a
    public int g() {
        return 36153;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52814d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52815e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52816f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52817g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52818h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52819i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52820j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52821k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52822l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52823m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52824n);
        stringBuffer.append(",");
        stringBuffer.append(this.f52825o);
        stringBuffer.append(",");
        stringBuffer.append(this.f52826p);
        stringBuffer.append(",");
        stringBuffer.append(this.f52827q);
        stringBuffer.append(",");
        stringBuffer.append(this.f52828r);
        stringBuffer.append(",");
        stringBuffer.append(this.f52829s);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PicUse:");
        stringBuffer.append(this.f52814d);
        stringBuffer.append("\r\nIsFromCamera:");
        stringBuffer.append(this.f52815e);
        stringBuffer.append("\r\nIsFromEditor:");
        stringBuffer.append(this.f52816f);
        stringBuffer.append("\r\nPicSource:");
        stringBuffer.append(this.f52817g);
        stringBuffer.append("\r\nContentType:");
        stringBuffer.append(this.f52818h);
        stringBuffer.append("\r\nIsOriginalPic:");
        stringBuffer.append(this.f52819i);
        stringBuffer.append("\r\nCameraEnterSessionID:");
        stringBuffer.append(this.f52820j);
        stringBuffer.append("\r\nCameraSessionID:");
        stringBuffer.append(this.f52821k);
        stringBuffer.append("\r\nEditSessionID:");
        stringBuffer.append(this.f52822l);
        stringBuffer.append("\r\nChatUserName:");
        stringBuffer.append(this.f52823m);
        stringBuffer.append("\r\nRoomSize:");
        stringBuffer.append(this.f52824n);
        stringBuffer.append("\r\nSvrMsgID:");
        stringBuffer.append(this.f52825o);
        stringBuffer.append("\r\nSnsPublishID:");
        stringBuffer.append(this.f52826p);
        stringBuffer.append("\r\nOriginalContentInformation:");
        stringBuffer.append(this.f52827q);
        stringBuffer.append("\r\nEditedContentInformation:");
        stringBuffer.append(this.f52828r);
        stringBuffer.append("\r\nSendContentInformation:");
        stringBuffer.append(this.f52829s);
        return stringBuffer.toString();
    }
}

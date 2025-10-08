package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class NotificationTemplateMsgTimelineStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56810d;

    /* renamed from: e, reason: collision with root package name */
    public long f56811e;

    /* renamed from: f, reason: collision with root package name */
    public long f56812f;

    /* renamed from: h, reason: collision with root package name */
    public long f56814h;

    /* renamed from: k, reason: collision with root package name */
    public long f56817k;

    /* renamed from: l, reason: collision with root package name */
    public long f56818l;

    /* renamed from: q, reason: collision with root package name */
    public long f56823q;

    /* renamed from: r, reason: collision with root package name */
    public long f56824r;

    /* renamed from: g, reason: collision with root package name */
    public String f56813g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56815i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56816j = "";

    /* renamed from: m, reason: collision with root package name */
    public String f56819m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f56820n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f56821o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f56822p = "";

    @Override // ql3.a
    public int g() {
        return 34077;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56810d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56811e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56812f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56813g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56814h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56815i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56816j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56817k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56818l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56819m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56820n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56821o);
        stringBuffer.append(",");
        stringBuffer.append(this.f56822p);
        stringBuffer.append(",");
        stringBuffer.append(this.f56823q);
        stringBuffer.append(",");
        stringBuffer.append(this.f56824r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("releaseTime:");
        stringBuffer.append(this.f56810d);
        stringBuffer.append("\r\nopTimestamp:");
        stringBuffer.append(this.f56811e);
        stringBuffer.append("\r\ncontainerType:");
        stringBuffer.append(this.f56812f);
        stringBuffer.append("\r\nRawUserName:");
        stringBuffer.append(this.f56813g);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f56814h);
        stringBuffer.append("\r\nmsgtitle:");
        stringBuffer.append(this.f56815i);
        stringBuffer.append("\r\nmsgcontent:");
        stringBuffer.append(this.f56816j);
        stringBuffer.append("\r\nisRead:");
        stringBuffer.append(this.f56817k);
        stringBuffer.append("\r\nisCluster:");
        stringBuffer.append(this.f56818l);
        stringBuffer.append("\r\ntemplateid:");
        stringBuffer.append(this.f56819m);
        stringBuffer.append("\r\ntemplateUniqueMsgId:");
        stringBuffer.append(this.f56820n);
        stringBuffer.append("\r\nclusterId:");
        stringBuffer.append(this.f56821o);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f56822p);
        stringBuffer.append("\r\nclusterCount:");
        stringBuffer.append(this.f56823q);
        stringBuffer.append("\r\nopType:");
        stringBuffer.append(this.f56824r);
        return stringBuffer.toString();
    }
}

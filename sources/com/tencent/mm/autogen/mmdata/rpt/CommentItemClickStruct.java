package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class CommentItemClickStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f52997g;

    /* renamed from: k, reason: collision with root package name */
    public long f53001k;

    /* renamed from: m, reason: collision with root package name */
    public long f53003m;

    /* renamed from: n, reason: collision with root package name */
    public long f53004n;

    /* renamed from: d, reason: collision with root package name */
    public String f52994d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f52995e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f52996f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f52998h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52999i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f53000j = "";

    /* renamed from: l, reason: collision with root package name */
    public String f53002l = "";

    /* renamed from: o, reason: collision with root package name */
    public String f53005o = "";

    @Override // ql3.a
    public int g() {
        return 28477;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52994d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52995e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52996f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52997g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52998h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52999i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53000j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53001k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53002l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53003m);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53004n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53005o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f52994d);
        stringBuffer.append("\r\nContextId:");
        stringBuffer.append(this.f52995e);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f52996f);
        stringBuffer.append("\r\nCommentScene:");
        stringBuffer.append(this.f52997g);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f52998h);
        stringBuffer.append("\r\nrootCommentid:");
        stringBuffer.append(this.f52999i);
        stringBuffer.append("\r\nsubCommentid:");
        stringBuffer.append(this.f53000j);
        stringBuffer.append("\r\nenterType:");
        stringBuffer.append(this.f53001k);
        stringBuffer.append("\r\nreportJson:");
        stringBuffer.append(this.f53002l);
        stringBuffer.append("\r\nindex:");
        stringBuffer.append(this.f53003m);
        stringBuffer.append("\r\nsubCommentIndex:0\r\nclickZone:");
        stringBuffer.append(this.f53004n);
        stringBuffer.append("\r\nad_report_data:");
        stringBuffer.append(this.f53005o);
        return stringBuffer.toString();
    }
}

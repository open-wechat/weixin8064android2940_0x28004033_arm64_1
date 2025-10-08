package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class ForwardHalfPanelReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55383d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f55384e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f55385f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f55386g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f55387h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f55388i = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f55389j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55390k = "";

    /* renamed from: l, reason: collision with root package name */
    public long f55391l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f55392m = 0;

    /* renamed from: n, reason: collision with root package name */
    public String f55393n = "";

    @Override // ql3.a
    public int g() {
        return 24035;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55383d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55384e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55385f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55386g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55387h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55388i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55389j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55390k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55391l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55392m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55393n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("exit_type:");
        stringBuffer.append(this.f55383d);
        stringBuffer.append("\r\nDel_count:");
        stringBuffer.append(this.f55384e);
        stringBuffer.append("\r\nDel_list:");
        stringBuffer.append(this.f55385f);
        stringBuffer.append("\r\nfastListSeq:");
        stringBuffer.append(this.f55386g);
        stringBuffer.append("\r\nOneLineCount:");
        stringBuffer.append(this.f55387h);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f55388i);
        stringBuffer.append("\r\nMsgType:");
        stringBuffer.append(this.f55389j);
        stringBuffer.append("\r\nInnerAppMsgType:");
        stringBuffer.append(this.f55390k);
        stringBuffer.append("\r\nCostTime:");
        stringBuffer.append(this.f55391l);
        stringBuffer.append("\r\nLogVersion:");
        stringBuffer.append(this.f55392m);
        stringBuffer.append("\r\nToUser:");
        stringBuffer.append(this.f55393n);
        return stringBuffer.toString();
    }
}

package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MultiTaskItemActionStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f56462e;

    /* renamed from: g, reason: collision with root package name */
    public long f56464g;

    /* renamed from: h, reason: collision with root package name */
    public long f56465h;

    /* renamed from: i, reason: collision with root package name */
    public long f56466i;

    /* renamed from: k, reason: collision with root package name */
    public long f56468k;

    /* renamed from: l, reason: collision with root package name */
    public long f56469l;

    /* renamed from: m, reason: collision with root package name */
    public int f56470m;

    /* renamed from: d, reason: collision with root package name */
    public String f56461d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56463f = "";

    /* renamed from: j, reason: collision with root package name */
    public String f56467j = "";

    @Override // ql3.a
    public int g() {
        return 21922;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56461d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56462e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56463f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56464g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56465h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56466i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56467j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56468k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56469l);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f56470m);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ContextId:");
        stringBuffer.append(this.f56461d);
        stringBuffer.append("\r\nItemType:");
        stringBuffer.append(this.f56462e);
        stringBuffer.append("\r\nItemId:");
        stringBuffer.append(this.f56463f);
        stringBuffer.append("\r\nPosition:");
        stringBuffer.append(this.f56464g);
        stringBuffer.append("\r\nExposeTimestamp:");
        stringBuffer.append(this.f56465h);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f56466i);
        stringBuffer.append("\r\nItemSubId:");
        stringBuffer.append(this.f56467j);
        stringBuffer.append("\r\nActualExposeTimestamp:");
        stringBuffer.append(this.f56468k);
        stringBuffer.append("\r\nAddTimestamp:");
        stringBuffer.append(this.f56469l);
        stringBuffer.append("\r\naliveTime:0\r\noperationPath:");
        stringBuffer.append(this.f56470m);
        stringBuffer.append("\r\naddType:0");
        return stringBuffer.toString();
    }
}

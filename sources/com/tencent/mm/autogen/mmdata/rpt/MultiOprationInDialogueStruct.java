package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class MultiOprationInDialogueStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f56444g;

    /* renamed from: h, reason: collision with root package name */
    public long f56445h;

    /* renamed from: d, reason: collision with root package name */
    public long f56441d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f56442e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f56443f = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f56446i = 0;

    @Override // ql3.a
    public int g() {
        return 10811;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56441d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56442e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56443f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56444g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56445h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56446i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OpType:");
        stringBuffer.append(this.f56441d);
        stringBuffer.append("\r\nRecCount:");
        stringBuffer.append(this.f56442e);
        stringBuffer.append("\r\nSuccessRecCount:");
        stringBuffer.append(this.f56443f);
        stringBuffer.append("\r\nContinuousSelectCount:");
        stringBuffer.append(this.f56444g);
        stringBuffer.append("\r\nContinuousSelectItemCount:");
        stringBuffer.append(this.f56445h);
        stringBuffer.append("\r\nMultiSelectEnabled:");
        stringBuffer.append(this.f56446i);
        return stringBuffer.toString();
    }
}

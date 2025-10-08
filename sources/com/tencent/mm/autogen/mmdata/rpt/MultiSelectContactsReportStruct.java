package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class MultiSelectContactsReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56447d;

    /* renamed from: e, reason: collision with root package name */
    public long f56448e;

    /* renamed from: f, reason: collision with root package name */
    public long f56449f;

    /* renamed from: g, reason: collision with root package name */
    public long f56450g;

    /* renamed from: h, reason: collision with root package name */
    public String f56451h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56452i = "";

    /* renamed from: j, reason: collision with root package name */
    public long f56453j;

    /* renamed from: k, reason: collision with root package name */
    public long f56454k;

    /* renamed from: l, reason: collision with root package name */
    public long f56455l;

    /* renamed from: m, reason: collision with root package name */
    public long f56456m;

    @Override // ql3.a
    public int g() {
        return 29308;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56447d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56448e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56449f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56450g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56451h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56452i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56453j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56454k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56455l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56456m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("op_result:");
        stringBuffer.append(this.f56447d);
        stringBuffer.append("\r\nop_type:");
        stringBuffer.append(this.f56448e);
        stringBuffer.append("\r\nselection_type:");
        stringBuffer.append(this.f56449f);
        stringBuffer.append("\r\nsub_biz_type:");
        stringBuffer.append(this.f56450g);
        stringBuffer.append("\r\nfriend_selector_page_sessionid:");
        stringBuffer.append(this.f56451h);
        stringBuffer.append("\r\nselected_container_op:");
        stringBuffer.append(this.f56452i);
        stringBuffer.append("\r\nselection_count:");
        stringBuffer.append(this.f56453j);
        stringBuffer.append("\r\nselection_fri_count:");
        stringBuffer.append(this.f56454k);
        stringBuffer.append("\r\norigin_list_fri_count:");
        stringBuffer.append(this.f56455l);
        stringBuffer.append("\r\nsubmit_fri_count:");
        stringBuffer.append(this.f56456m);
        return stringBuffer.toString();
    }
}

package com.tencent.mm.autogen.mmdata.rpt;

import oa.b;
import ql3.a;

/* loaded from: classes10.dex */
public final class EmoticonStoreActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53304d;

    /* renamed from: e, reason: collision with root package name */
    public int f53305e;

    /* renamed from: f, reason: collision with root package name */
    public int f53306f;

    /* renamed from: j, reason: collision with root package name */
    public long f53310j;

    /* renamed from: k, reason: collision with root package name */
    public long f53311k;

    /* renamed from: l, reason: collision with root package name */
    public long f53312l;

    /* renamed from: g, reason: collision with root package name */
    public String f53307g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53308h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53309i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f53313m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f53314n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f53315o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f53316p = "";

    /* renamed from: q, reason: collision with root package name */
    public int f53317q = 0;

    @Override // ql3.a
    public int g() {
        return 18662;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53304d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53305e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53306f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53307g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53308h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53309i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53310j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53311k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53312l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53313m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53314n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53315o);
        stringBuffer.append(",");
        stringBuffer.append(this.f53316p);
        stringBuffer.append(",");
        stringBuffer.append(this.f53317q);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EnterTime:");
        stringBuffer.append(this.f53304d);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f53305e);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f53306f);
        stringBuffer.append("\r\npid:");
        stringBuffer.append(this.f53307g);
        stringBuffer.append("\r\ninfo:");
        stringBuffer.append(this.f53308h);
        stringBuffer.append("\r\nindex:");
        stringBuffer.append(this.f53309i);
        stringBuffer.append("\r\nentrance_scene:");
        stringBuffer.append(this.f53310j);
        stringBuffer.append("\r\nlinkID:");
        stringBuffer.append(this.f53311k);
        stringBuffer.append("\r\nlinkStatus:");
        stringBuffer.append(this.f53312l);
        stringBuffer.append("\r\nlinkReportInfo:");
        stringBuffer.append(this.f53313m);
        stringBuffer.append("\r\nlinkIDStr:");
        stringBuffer.append(this.f53314n);
        stringBuffer.append("\r\nlinkStatusStr:");
        stringBuffer.append(this.f53315o);
        stringBuffer.append("\r\nrequestId:");
        stringBuffer.append(this.f53316p);
        stringBuffer.append("\r\nis_teenager:");
        stringBuffer.append(this.f53317q);
        return stringBuffer.toString();
    }

    public EmoticonStoreActionStruct p(String str) {
        this.f53309i = b(b.INDEX, str, true);
        return this;
    }

    public EmoticonStoreActionStruct q(String str) {
        this.f53308h = b("info", str, true);
        return this;
    }

    public EmoticonStoreActionStruct r(String str) {
        this.f53314n = b("linkIDStr", str, true);
        return this;
    }

    public EmoticonStoreActionStruct s(String str) {
        this.f53313m = b("linkReportInfo", str, true);
        return this;
    }

    public EmoticonStoreActionStruct t(String str) {
        this.f53315o = b("linkStatusStr", str, true);
        return this;
    }

    public EmoticonStoreActionStruct u(String str) {
        this.f53307g = b("pid", str, true);
        return this;
    }

    public EmoticonStoreActionStruct v(String str) {
        this.f53316p = b("requestId", str, true);
        return this;
    }
}

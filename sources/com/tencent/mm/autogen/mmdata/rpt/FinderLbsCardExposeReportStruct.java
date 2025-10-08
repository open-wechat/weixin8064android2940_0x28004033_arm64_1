package com.tencent.mm.autogen.mmdata.rpt;

import java.util.Arrays;
import ql3.a;

/* loaded from: classes2.dex */
public final class FinderLbsCardExposeReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f54178d;

    /* renamed from: e, reason: collision with root package name */
    public String f54179e;

    /* renamed from: f, reason: collision with root package name */
    public String f54180f;

    /* renamed from: g, reason: collision with root package name */
    public String f54181g;

    /* renamed from: h, reason: collision with root package name */
    public long f54182h;

    /* renamed from: i, reason: collision with root package name */
    public String f54183i;

    /* renamed from: j, reason: collision with root package name */
    public long f54184j;

    /* renamed from: k, reason: collision with root package name */
    public long f54185k;

    /* renamed from: l, reason: collision with root package name */
    public String f54186l;

    /* renamed from: m, reason: collision with root package name */
    public String f54187m;

    /* renamed from: n, reason: collision with root package name */
    public long f54188n;

    /* renamed from: o, reason: collision with root package name */
    public long f54189o;

    /* renamed from: p, reason: collision with root package name */
    public long f54190p;

    /* renamed from: q, reason: collision with root package name */
    public String f54191q;

    /* renamed from: r, reason: collision with root package name */
    public long f54192r;

    /* renamed from: s, reason: collision with root package name */
    public long f54193s;

    /* renamed from: t, reason: collision with root package name */
    public long f54194t;

    /* renamed from: u, reason: collision with root package name */
    public long f54195u;

    /* renamed from: v, reason: collision with root package name */
    public String f54196v;

    /* renamed from: w, reason: collision with root package name */
    public String f54197w;

    /* renamed from: x, reason: collision with root package name */
    public String f54198x;

    public FinderLbsCardExposeReportStruct() {
        this.f54178d = "";
        this.f54179e = "";
        this.f54180f = "";
        this.f54181g = "";
        this.f54183i = "";
        this.f54186l = "";
        this.f54187m = "";
        this.f54191q = "";
        this.f54196v = "";
        this.f54197w = "";
        this.f54198x = "";
    }

    @Override // ql3.a
    public int g() {
        return 21567;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54178d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54179e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54180f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54181g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54182h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54183i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54184j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54185k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54186l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54187m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54188n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54189o);
        stringBuffer.append(",");
        stringBuffer.append(this.f54190p);
        stringBuffer.append(",");
        stringBuffer.append(this.f54191q);
        stringBuffer.append(",");
        stringBuffer.append(this.f54192r);
        stringBuffer.append(",");
        stringBuffer.append(this.f54193s);
        stringBuffer.append(",");
        stringBuffer.append(this.f54194t);
        stringBuffer.append(",");
        stringBuffer.append(this.f54195u);
        stringBuffer.append(",");
        stringBuffer.append(this.f54196v);
        stringBuffer.append(",");
        stringBuffer.append(this.f54197w);
        stringBuffer.append(",");
        stringBuffer.append(this.f54198x);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f54178d);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f54179e);
        stringBuffer.append("\r\nclickTabContextId:");
        stringBuffer.append(this.f54180f);
        stringBuffer.append("\r\nrefreshTime:");
        stringBuffer.append(this.f54181g);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f54182h);
        stringBuffer.append("\r\ncardid:");
        stringBuffer.append(this.f54183i);
        stringBuffer.append("\r\ncardIndex:");
        stringBuffer.append(this.f54184j);
        stringBuffer.append("\r\ncardIcon:");
        stringBuffer.append(this.f54185k);
        stringBuffer.append("\r\ncardTag:");
        stringBuffer.append(this.f54186l);
        stringBuffer.append("\r\ncardStatus:");
        stringBuffer.append(this.f54187m);
        stringBuffer.append("\r\ncardExposeTime:");
        stringBuffer.append(this.f54188n);
        stringBuffer.append("\r\ncardStartExposeTime:");
        stringBuffer.append(this.f54189o);
        stringBuffer.append("\r\ncardEndExposeTime:");
        stringBuffer.append(this.f54190p);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f54191q);
        stringBuffer.append("\r\nfeedIndex:");
        stringBuffer.append(this.f54192r);
        stringBuffer.append("\r\nfeedExposeTime:");
        stringBuffer.append(this.f54193s);
        stringBuffer.append("\r\nfeedStartExposeTime:");
        stringBuffer.append(this.f54194t);
        stringBuffer.append("\r\nfeedEndExposeTime:");
        stringBuffer.append(this.f54195u);
        stringBuffer.append("\r\nSessionBuffer:");
        stringBuffer.append(this.f54196v);
        stringBuffer.append("\r\nlat:");
        stringBuffer.append(this.f54197w);
        stringBuffer.append("\r\nlng:");
        stringBuffer.append(this.f54198x);
        return stringBuffer.toString();
    }

    public FinderLbsCardExposeReportStruct(String str) {
        String[] strArrSplit;
        this.f54178d = "";
        this.f54179e = "";
        this.f54180f = "";
        this.f54181g = "";
        this.f54183i = "";
        this.f54186l = "";
        this.f54187m = "";
        this.f54191q = "";
        this.f54196v = "";
        this.f54197w = "";
        this.f54198x = "";
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 21) {
            String[] strArr = new String[21];
            Arrays.fill(strArr, 0, 21, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f54178d = b("sessionid", strArrSplit[0], true);
        this.f54179e = b("contextid", strArrSplit[1], true);
        this.f54180f = b("clickTabContextId", strArrSplit[2], true);
        this.f54181g = b("refreshTime", strArrSplit[3], true);
        this.f54182h = h(strArrSplit[4]);
        this.f54183i = b("cardid", strArrSplit[5], true);
        this.f54184j = h(strArrSplit[6]);
        this.f54185k = h(strArrSplit[7]);
        this.f54186l = b("cardTag", strArrSplit[8], true);
        this.f54187m = b("cardStatus", strArrSplit[9], true);
        this.f54188n = h(strArrSplit[10]);
        this.f54189o = h(strArrSplit[11]);
        this.f54190p = h(strArrSplit[12]);
        this.f54191q = b("feedid", strArrSplit[13], true);
        this.f54192r = h(strArrSplit[14]);
        this.f54193s = h(strArrSplit[15]);
        this.f54194t = h(strArrSplit[16]);
        this.f54195u = h(strArrSplit[17]);
        this.f54196v = b("SessionBuffer", strArrSplit[18], true);
        this.f54197w = b("lat", strArrSplit[19], true);
        this.f54198x = b("lng", strArrSplit[20], true);
    }
}

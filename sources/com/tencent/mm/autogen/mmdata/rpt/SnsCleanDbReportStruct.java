package com.tencent.mm.autogen.mmdata.rpt;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import ql3.a;

/* loaded from: classes4.dex */
public final class SnsCleanDbReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57555d;

    /* renamed from: e, reason: collision with root package name */
    public long f57556e;

    /* renamed from: f, reason: collision with root package name */
    public long f57557f;

    /* renamed from: g, reason: collision with root package name */
    public long f57558g;

    /* renamed from: h, reason: collision with root package name */
    public long f57559h;

    /* renamed from: i, reason: collision with root package name */
    public long f57560i;

    /* renamed from: j, reason: collision with root package name */
    public int f57561j;

    /* renamed from: k, reason: collision with root package name */
    public long f57562k;

    /* renamed from: l, reason: collision with root package name */
    public int f57563l;

    /* renamed from: m, reason: collision with root package name */
    public long f57564m;

    /* renamed from: n, reason: collision with root package name */
    public long f57565n;

    /* renamed from: o, reason: collision with root package name */
    public int f57566o;

    /* renamed from: p, reason: collision with root package name */
    public int f57567p;

    /* renamed from: q, reason: collision with root package name */
    public int f57568q;

    /* renamed from: r, reason: collision with root package name */
    public long f57569r;

    /* renamed from: s, reason: collision with root package name */
    public long f57570s;

    /* renamed from: t, reason: collision with root package name */
    public long f57571t;

    /* renamed from: u, reason: collision with root package name */
    public long f57572u;

    public SnsCleanDbReportStruct() {
        this.f57555d = 0;
        this.f57556e = 0L;
        this.f57557f = 0L;
        this.f57558g = 0L;
        this.f57559h = 0L;
        this.f57560i = 0L;
        this.f57561j = 0;
        this.f57562k = 0L;
        this.f57563l = -1;
        this.f57564m = 0L;
        this.f57565n = -1L;
        this.f57566o = 0;
        this.f57567p = 0;
        this.f57568q = 0;
        this.f57569r = 0L;
        this.f57570s = 0L;
        this.f57571t = 0L;
        this.f57572u = 0L;
    }

    @Override // ql3.a
    public int g() {
        return 23030;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57555d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57556e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57557f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57558g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57559h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57560i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57561j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57562k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57563l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57564m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57565n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57566o);
        stringBuffer.append(",");
        stringBuffer.append(this.f57567p);
        stringBuffer.append(",");
        stringBuffer.append(this.f57568q);
        stringBuffer.append(",");
        stringBuffer.append(this.f57569r);
        stringBuffer.append(",");
        stringBuffer.append(this.f57570s);
        stringBuffer.append(",");
        stringBuffer.append(this.f57571t);
        stringBuffer.append(",");
        stringBuffer.append(this.f57572u);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Code:");
        stringBuffer.append(this.f57555d);
        stringBuffer.append("\r\nOriginDbCount:");
        stringBuffer.append(this.f57556e);
        stringBuffer.append("\r\nDeleteDbCount:");
        stringBuffer.append(this.f57557f);
        stringBuffer.append("\r\nOriginDbSize:");
        stringBuffer.append(this.f57558g);
        stringBuffer.append("\r\nDeleteDbSize:");
        stringBuffer.append(this.f57559h);
        stringBuffer.append("\r\nCleanCostTime:");
        stringBuffer.append(this.f57560i);
        stringBuffer.append("\r\nNeedRestUserSize:");
        stringBuffer.append(this.f57561j);
        stringBuffer.append("\r\nTimeLimit:");
        stringBuffer.append(this.f57562k);
        stringBuffer.append("\r\nIsFirstTimeClean:");
        stringBuffer.append(this.f57563l);
        stringBuffer.append("\r\nStartCleanTime:");
        stringBuffer.append(this.f57564m);
        stringBuffer.append("\r\nTimeSinceLastClean:");
        stringBuffer.append(this.f57565n);
        stringBuffer.append("\r\nReportType:");
        stringBuffer.append(this.f57566o);
        stringBuffer.append("\r\nFailTime:");
        stringBuffer.append(this.f57567p);
        stringBuffer.append("\r\nDbType:");
        stringBuffer.append(this.f57568q);
        stringBuffer.append("\r\nOriginFileSize:");
        stringBuffer.append(this.f57569r);
        stringBuffer.append("\r\nDeleteFileSize:");
        stringBuffer.append(this.f57570s);
        stringBuffer.append("\r\nOriginFileCount:");
        stringBuffer.append(this.f57571t);
        stringBuffer.append("\r\nDeleteFileCount:");
        stringBuffer.append(this.f57572u);
        return stringBuffer.toString();
    }

    public SnsCleanDbReportStruct(String str) {
        String[] strArrSplit;
        this.f57555d = 0;
        this.f57556e = 0L;
        this.f57557f = 0L;
        this.f57558g = 0L;
        this.f57559h = 0L;
        this.f57560i = 0L;
        this.f57561j = 0;
        this.f57562k = 0L;
        this.f57563l = -1;
        this.f57564m = 0L;
        this.f57565n = -1L;
        this.f57566o = 0;
        this.f57567p = 0;
        this.f57568q = 0;
        this.f57569r = 0L;
        this.f57570s = 0L;
        this.f57571t = 0L;
        this.f57572u = 0L;
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 18) {
            String[] strArr = new String[18];
            Arrays.fill(strArr, 0, 18, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f57555d = x8.O(strArrSplit[0], 0);
        this.f57556e = h(strArrSplit[1]);
        this.f57557f = h(strArrSplit[2]);
        this.f57558g = h(strArrSplit[3]);
        this.f57559h = h(strArrSplit[4]);
        this.f57560i = h(strArrSplit[5]);
        this.f57561j = x8.O(strArrSplit[6], 0);
        this.f57562k = h(strArrSplit[7]);
        this.f57563l = x8.O(strArrSplit[8], 0);
        this.f57564m = h(strArrSplit[9]);
        this.f57565n = h(strArrSplit[10]);
        this.f57566o = x8.O(strArrSplit[11], 0);
        this.f57567p = x8.O(strArrSplit[12], 0);
        this.f57568q = x8.O(strArrSplit[13], 0);
        this.f57569r = h(strArrSplit[14]);
        this.f57570s = h(strArrSplit[15]);
        this.f57571t = h(strArrSplit[16]);
        this.f57572u = h(strArrSplit[17]);
    }
}

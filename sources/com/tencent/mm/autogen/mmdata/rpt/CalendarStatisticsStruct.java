package com.tencent.mm.autogen.mmdata.rpt;

import java.util.Arrays;
import ql3.a;

/* loaded from: classes8.dex */
public final class CalendarStatisticsStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52778d;

    /* renamed from: e, reason: collision with root package name */
    public long f52779e;

    /* renamed from: f, reason: collision with root package name */
    public long f52780f;

    /* renamed from: g, reason: collision with root package name */
    public long f52781g;

    /* renamed from: h, reason: collision with root package name */
    public long f52782h;

    /* renamed from: i, reason: collision with root package name */
    public String f52783i;

    /* renamed from: j, reason: collision with root package name */
    public long f52784j;

    /* renamed from: k, reason: collision with root package name */
    public long f52785k;

    /* renamed from: l, reason: collision with root package name */
    public long f52786l;

    /* renamed from: m, reason: collision with root package name */
    public long f52787m;

    /* renamed from: n, reason: collision with root package name */
    public long f52788n;

    /* renamed from: o, reason: collision with root package name */
    public String f52789o;

    /* renamed from: p, reason: collision with root package name */
    public String f52790p;

    public CalendarStatisticsStruct() {
        this.f52778d = 0L;
        this.f52779e = 0L;
        this.f52780f = 0L;
        this.f52781g = 0L;
        this.f52782h = 0L;
        this.f52783i = "";
        this.f52784j = 0L;
        this.f52785k = 0L;
        this.f52786l = 0L;
        this.f52787m = 0L;
        this.f52788n = 0L;
        this.f52789o = "";
        this.f52790p = "";
    }

    @Override // ql3.a
    public int g() {
        return 0;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52778d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52779e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52780f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52781g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52782h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52783i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52784j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52785k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52786l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52787m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52788n);
        stringBuffer.append(",");
        stringBuffer.append(this.f52789o);
        stringBuffer.append(",");
        stringBuffer.append(this.f52790p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ds:");
        stringBuffer.append(this.f52778d);
        stringBuffer.append("\r\nfirstExposeTimeMs:");
        stringBuffer.append(this.f52779e);
        stringBuffer.append("\r\nfirstExposeCtrlType:");
        stringBuffer.append(this.f52780f);
        stringBuffer.append("\r\nexposeCount:");
        stringBuffer.append(this.f52781g);
        stringBuffer.append("\r\ntotalStayTimeSec:");
        stringBuffer.append(this.f52782h);
        stringBuffer.append("\r\nlastTipsId:");
        stringBuffer.append(this.f52783i);
        stringBuffer.append("\r\ntipsIdExposeCount:");
        stringBuffer.append(this.f52784j);
        stringBuffer.append("\r\nenterCount:");
        stringBuffer.append(this.f52785k);
        stringBuffer.append("\r\nenterWithRedDotCount:");
        stringBuffer.append(this.f52786l);
        stringBuffer.append("\r\ndropRedDotCount:");
        stringBuffer.append(this.f52787m);
        stringBuffer.append("\r\ndeepReadCount:");
        stringBuffer.append(this.f52788n);
        stringBuffer.append("\r\nstayTimeSecList:");
        stringBuffer.append(this.f52789o);
        stringBuffer.append("\r\nvvCountList:");
        stringBuffer.append(this.f52790p);
        return stringBuffer.toString();
    }

    public CalendarStatisticsStruct(String str) {
        String[] strArrSplit;
        this.f52778d = 0L;
        this.f52779e = 0L;
        this.f52780f = 0L;
        this.f52781g = 0L;
        this.f52782h = 0L;
        this.f52783i = "";
        this.f52784j = 0L;
        this.f52785k = 0L;
        this.f52786l = 0L;
        this.f52787m = 0L;
        this.f52788n = 0L;
        this.f52789o = "";
        this.f52790p = "";
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 13) {
            String[] strArr = new String[13];
            Arrays.fill(strArr, 0, 13, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f52778d = h(strArrSplit[0]);
        this.f52779e = h(strArrSplit[1]);
        this.f52780f = h(strArrSplit[2]);
        this.f52781g = h(strArrSplit[3]);
        this.f52782h = h(strArrSplit[4]);
        this.f52783i = b("lastTipsId", strArrSplit[5], true);
        this.f52784j = h(strArrSplit[6]);
        this.f52785k = h(strArrSplit[7]);
        this.f52786l = h(strArrSplit[8]);
        this.f52787m = h(strArrSplit[9]);
        this.f52788n = h(strArrSplit[10]);
        this.f52789o = b("stayTimeSecList", strArrSplit[11], true);
        this.f52790p = b("vvCountList", strArrSplit[12], true);
    }
}

package com.tencent.mm.autogen.mmdata.rpt;

import java.util.Arrays;
import ql3.a;

/* loaded from: classes8.dex */
public final class XExptClientRptStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60161d;

    /* renamed from: e, reason: collision with root package name */
    public long f60162e;

    /* renamed from: f, reason: collision with root package name */
    public long f60163f;

    /* renamed from: g, reason: collision with root package name */
    public long f60164g;

    /* renamed from: h, reason: collision with root package name */
    public long f60165h;

    /* renamed from: i, reason: collision with root package name */
    public String f60166i;

    /* renamed from: j, reason: collision with root package name */
    public String f60167j;

    /* renamed from: k, reason: collision with root package name */
    public long f60168k;

    public XExptClientRptStruct() {
        this.f60161d = 0L;
        this.f60162e = 0L;
        this.f60163f = 0L;
        this.f60164g = 0L;
        this.f60165h = 0L;
        this.f60166i = "";
        this.f60167j = "";
    }

    @Override // ql3.a
    public int g() {
        return 15452;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60161d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60162e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60163f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60164g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60165h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60166i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60167j);
        stringBuffer.append(",");
        stringBuffer.append(this.f60168k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ExptId:");
        stringBuffer.append(this.f60161d);
        stringBuffer.append("\r\nGroupId:");
        stringBuffer.append(this.f60162e);
        stringBuffer.append("\r\nExptSeq:");
        stringBuffer.append(this.f60163f);
        stringBuffer.append("\r\nStartTimeStampSec:");
        stringBuffer.append(this.f60164g);
        stringBuffer.append("\r\nEndTimeStampSec:");
        stringBuffer.append(this.f60165h);
        stringBuffer.append("\r\nExptKey:");
        stringBuffer.append(this.f60166i);
        stringBuffer.append("\r\nExptVal:");
        stringBuffer.append(this.f60167j);
        stringBuffer.append("\r\nBucketSrc:");
        stringBuffer.append(this.f60168k);
        return stringBuffer.toString();
    }

    public XExptClientRptStruct(String str) {
        String[] strArrSplit;
        this.f60161d = 0L;
        this.f60162e = 0L;
        this.f60163f = 0L;
        this.f60164g = 0L;
        this.f60165h = 0L;
        this.f60166i = "";
        this.f60167j = "";
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 8) {
            String[] strArr = new String[8];
            Arrays.fill(strArr, 0, 8, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f60161d = h(strArrSplit[0]);
        this.f60162e = h(strArrSplit[1]);
        this.f60163f = h(strArrSplit[2]);
        this.f60164g = h(strArrSplit[3]);
        this.f60165h = h(strArrSplit[4]);
        this.f60166i = b("ExptKey", strArrSplit[5], true);
        this.f60167j = b("ExptVal", strArrSplit[6], false);
        this.f60168k = h(strArrSplit[7]);
    }
}

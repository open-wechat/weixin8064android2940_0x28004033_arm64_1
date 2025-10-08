package com.tencent.mm.autogen.mmdata.rpt;

import java.util.Arrays;
import ql3.a;

/* loaded from: classes9.dex */
public final class MMKVPageFlowStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f55980d;

    /* renamed from: e, reason: collision with root package name */
    public long f55981e;

    /* renamed from: f, reason: collision with root package name */
    public long f55982f;

    /* renamed from: g, reason: collision with root package name */
    public long f55983g;

    public MMKVPageFlowStruct() {
        this.f55980d = "";
        this.f55981e = 0L;
        this.f55982f = 0L;
        this.f55983g = 0L;
    }

    @Override // ql3.a
    public int g() {
        return 0;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55980d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55981e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55982f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55983g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Name:");
        stringBuffer.append(this.f55980d);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f55981e);
        stringBuffer.append("\r\nTimeStampMs:");
        stringBuffer.append(this.f55982f);
        stringBuffer.append("\r\nHashCode:");
        stringBuffer.append(this.f55983g);
        return stringBuffer.toString();
    }

    public MMKVPageFlowStruct(String str) {
        String[] strArrSplit;
        this.f55980d = "";
        this.f55981e = 0L;
        this.f55982f = 0L;
        this.f55983g = 0L;
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 4) {
            String[] strArr = new String[4];
            Arrays.fill(strArr, 0, 4, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f55980d = b("Name", strArrSplit[0], true);
        this.f55981e = h(strArrSplit[1]);
        this.f55982f = h(strArrSplit[2]);
        this.f55983g = h(strArrSplit[3]);
    }
}

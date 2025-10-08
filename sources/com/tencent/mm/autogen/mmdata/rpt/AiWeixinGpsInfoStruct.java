package com.tencent.mm.autogen.mmdata.rpt;

import java.util.Arrays;
import ql3.a;

/* loaded from: classes8.dex */
public final class AiWeixinGpsInfoStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52372d;

    /* renamed from: e, reason: collision with root package name */
    public long f52373e;

    /* renamed from: f, reason: collision with root package name */
    public long f52374f;

    /* renamed from: g, reason: collision with root package name */
    public String f52375g;

    /* renamed from: h, reason: collision with root package name */
    public String f52376h;

    public AiWeixinGpsInfoStruct() {
        this.f52372d = 0L;
        this.f52373e = 0L;
        this.f52374f = 0L;
        this.f52375g = "";
        this.f52376h = "";
    }

    @Override // ql3.a
    public int g() {
        return 0;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52372d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52373e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52374f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52375g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52376h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("lastGpsScene:");
        stringBuffer.append(this.f52372d);
        stringBuffer.append("\r\nlastGpsTimeMs:");
        stringBuffer.append(this.f52373e);
        stringBuffer.append("\r\nlastPre:");
        stringBuffer.append(this.f52374f);
        stringBuffer.append("\r\nlongitude:");
        stringBuffer.append(this.f52375g);
        stringBuffer.append("\r\nlatitude:");
        stringBuffer.append(this.f52376h);
        return stringBuffer.toString();
    }

    public AiWeixinGpsInfoStruct(String str) {
        String[] strArrSplit;
        this.f52372d = 0L;
        this.f52373e = 0L;
        this.f52374f = 0L;
        this.f52375g = "";
        this.f52376h = "";
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 5) {
            String[] strArr = new String[5];
            Arrays.fill(strArr, 0, 5, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f52372d = h(strArrSplit[0]);
        this.f52373e = h(strArrSplit[1]);
        this.f52374f = h(strArrSplit[2]);
        this.f52375g = b("longitude", strArrSplit[3], true);
        this.f52376h = b("latitude", strArrSplit[4], true);
    }
}

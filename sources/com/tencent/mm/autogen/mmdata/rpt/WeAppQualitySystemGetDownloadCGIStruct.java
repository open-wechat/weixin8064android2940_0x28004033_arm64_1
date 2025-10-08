package com.tencent.mm.autogen.mmdata.rpt;

import com.tencent.mm.sdk.platformtools.x8;
import fl.j0;
import fl.k0;
import gl.d4;
import java.util.Arrays;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualitySystemGetDownloadCGIStruct extends a {

    /* renamed from: d */
    public String f59830d;

    /* renamed from: e */
    public String f59831e;

    /* renamed from: f */
    public long f59832f;

    /* renamed from: g */
    public j0 f59833g;

    /* renamed from: h */
    public long f59834h;

    /* renamed from: i */
    public long f59835i;

    /* renamed from: j */
    public long f59836j;

    /* renamed from: k */
    public long f59837k;

    /* renamed from: l */
    public long f59838l;

    /* renamed from: m */
    public k0 f59839m;

    /* renamed from: n */
    public long f59840n;

    /* renamed from: o */
    public String f59841o;

    /* renamed from: p */
    public long f59842p;

    /* renamed from: q */
    public long f59843q;

    /* renamed from: r */
    public String f59844r;

    public WeAppQualitySystemGetDownloadCGIStruct() {
        this.f59830d = "";
        this.f59831e = "";
        this.f59832f = 0L;
        this.f59834h = 0L;
        this.f59835i = 0L;
        this.f59836j = 0L;
        this.f59837k = 0L;
        this.f59838l = 0L;
        this.f59840n = 0L;
        this.f59841o = "";
        this.f59842p = 0L;
        this.f59844r = "";
    }

    @Override // ql3.a
    public int g() {
        return 15798;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59830d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59831e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59832f);
        stringBuffer.append(",");
        j0 j0Var = this.f59833g;
        stringBuffer.append(j0Var != null ? j0Var.f230851d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59834h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59835i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59836j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59837k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59838l);
        stringBuffer.append(",");
        k0 k0Var = this.f59839m;
        stringBuffer.append(k0Var != null ? k0Var.f230858d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59840n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59841o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59842p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59843q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59844r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59830d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59831e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59832f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59833g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59834h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59835i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59836j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59837k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59838l);
        stringBuffer.append("\r\nRet:");
        stringBuffer.append(this.f59839m);
        stringBuffer.append("\r\nNetworkType:");
        stringBuffer.append(this.f59840n);
        stringBuffer.append("\r\nusername:");
        stringBuffer.append(this.f59841o);
        stringBuffer.append("\r\nisParallel:");
        stringBuffer.append(this.f59842p);
        stringBuffer.append("\r\nisUesd:");
        stringBuffer.append(this.f59843q);
        stringBuffer.append("\r\nNetworkTypeStr:");
        stringBuffer.append(this.f59844r);
        return stringBuffer.toString();
    }

    public WeAppQualitySystemGetDownloadCGIStruct(String str) {
        String[] strArrSplit;
        k0 k0Var;
        this.f59830d = "";
        this.f59831e = "";
        this.f59832f = 0L;
        this.f59834h = 0L;
        this.f59835i = 0L;
        this.f59836j = 0L;
        this.f59837k = 0L;
        this.f59838l = 0L;
        this.f59840n = 0L;
        this.f59841o = "";
        this.f59842p = 0L;
        this.f59844r = "";
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 15) {
            String[] strArr = new String[15];
            Arrays.fill(strArr, 0, 15, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f59830d = b("InstanceId", strArrSplit[0], true);
        this.f59831e = b("AppId", strArrSplit[1], true);
        this.f59832f = h(strArrSplit[2]);
        this.f59833g = j0.a(x8.O(strArrSplit[3], 0));
        this.f59834h = h(strArrSplit[4]);
        this.f59835i = h(strArrSplit[5]);
        this.f59836j = h(strArrSplit[6]);
        this.f59837k = h(strArrSplit[7]);
        this.f59838l = h(strArrSplit[8]);
        int iO = x8.O(strArrSplit[9], 0);
        if (iO != 0) {
            k0Var = iO != 1 ? null : k0.common_fail;
        } else {
            k0Var = k0.ok;
        }
        this.f59839m = k0Var;
        this.f59840n = h(strArrSplit[10]);
        this.f59841o = b(d4.COL_USERNAME, strArrSplit[11], true);
        this.f59842p = h(strArrSplit[12]);
        this.f59843q = h(strArrSplit[13]);
        this.f59844r = b("NetworkTypeStr", strArrSplit[14], true);
    }
}

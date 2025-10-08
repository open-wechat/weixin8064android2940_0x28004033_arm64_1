package com.tencent.mm.autogen.mmdata.rpt;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import ql3.a;

/* loaded from: classes4.dex */
public final class UploadVideoInfoStruct extends a {
    public long A;
    public String B;
    public long C;
    public String D;
    public long E;
    public long F;

    /* renamed from: d, reason: collision with root package name */
    public String f58579d;

    /* renamed from: e, reason: collision with root package name */
    public String f58580e;

    /* renamed from: f, reason: collision with root package name */
    public int f58581f;

    /* renamed from: g, reason: collision with root package name */
    public String f58582g;

    /* renamed from: h, reason: collision with root package name */
    public String f58583h;

    /* renamed from: i, reason: collision with root package name */
    public String f58584i;

    /* renamed from: j, reason: collision with root package name */
    public long f58585j;

    /* renamed from: k, reason: collision with root package name */
    public long f58586k;

    /* renamed from: l, reason: collision with root package name */
    public long f58587l;

    /* renamed from: m, reason: collision with root package name */
    public long f58588m;

    /* renamed from: n, reason: collision with root package name */
    public long f58589n;

    /* renamed from: o, reason: collision with root package name */
    public long f58590o;

    /* renamed from: p, reason: collision with root package name */
    public long f58591p;

    /* renamed from: q, reason: collision with root package name */
    public long f58592q;

    /* renamed from: r, reason: collision with root package name */
    public long f58593r;

    /* renamed from: s, reason: collision with root package name */
    public int f58594s;

    /* renamed from: t, reason: collision with root package name */
    public long f58595t;

    /* renamed from: u, reason: collision with root package name */
    public long f58596u;

    /* renamed from: v, reason: collision with root package name */
    public long f58597v;

    /* renamed from: w, reason: collision with root package name */
    public long f58598w;

    /* renamed from: x, reason: collision with root package name */
    public long f58599x;

    /* renamed from: y, reason: collision with root package name */
    public long f58600y;

    /* renamed from: z, reason: collision with root package name */
    public long f58601z;

    public UploadVideoInfoStruct() {
        this.f58579d = "";
        this.f58580e = "";
        this.f58581f = 0;
        this.f58582g = "";
        this.f58583h = "";
        this.f58584i = "";
        this.f58585j = 0L;
        this.f58586k = 0L;
        this.f58587l = 0L;
        this.f58588m = 0L;
        this.f58589n = 0L;
        this.f58590o = 0L;
        this.f58591p = 0L;
        this.f58592q = 0L;
        this.f58593r = 0L;
        this.f58594s = 0;
        this.f58595t = 0L;
        this.f58596u = 0L;
        this.f58597v = 0L;
        this.f58598w = 0L;
        this.f58599x = 0L;
        this.f58600y = 0L;
        this.f58601z = 0L;
        this.A = 0L;
        this.B = "";
        this.C = 0L;
        this.D = "";
        this.E = 0L;
        this.F = 0L;
    }

    @Override // ql3.a
    public int g() {
        return 13794;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58579d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58580e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58581f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58582g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58583h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58584i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58585j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58586k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58587l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58588m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58589n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58590o);
        stringBuffer.append(",");
        stringBuffer.append(this.f58591p);
        stringBuffer.append(",");
        stringBuffer.append(this.f58592q);
        stringBuffer.append(",");
        stringBuffer.append(this.f58593r);
        stringBuffer.append(",");
        stringBuffer.append(this.f58594s);
        stringBuffer.append(",");
        stringBuffer.append(this.f58595t);
        stringBuffer.append(",");
        stringBuffer.append(this.f58596u);
        stringBuffer.append(",");
        stringBuffer.append(this.f58597v);
        stringBuffer.append(",");
        stringBuffer.append(this.f58598w);
        stringBuffer.append(",");
        stringBuffer.append(this.f58599x);
        stringBuffer.append(",");
        stringBuffer.append(this.f58600y);
        stringBuffer.append(",");
        stringBuffer.append(this.f58601z);
        stringBuffer.append(",");
        stringBuffer.append(this.A);
        stringBuffer.append(",");
        stringBuffer.append(this.B);
        stringBuffer.append(",");
        stringBuffer.append(this.C);
        stringBuffer.append(",");
        stringBuffer.append(this.D);
        stringBuffer.append(",");
        stringBuffer.append(this.E);
        stringBuffer.append(",");
        stringBuffer.append(this.F);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ToUser:");
        stringBuffer.append(this.f58579d);
        stringBuffer.append("\r\nMsgSource:");
        stringBuffer.append(this.f58580e);
        stringBuffer.append("\r\nNetType:");
        stringBuffer.append(this.f58581f);
        stringBuffer.append("\r\nFieldId:");
        stringBuffer.append(this.f58582g);
        stringBuffer.append("\r\nNewMd5:");
        stringBuffer.append(this.f58583h);
        stringBuffer.append("\r\nSnsInfoId:");
        stringBuffer.append(this.f58584i);
        stringBuffer.append("\r\nUploadStartTime:");
        stringBuffer.append(this.f58585j);
        stringBuffer.append("\r\nUploadEndTime:");
        stringBuffer.append(this.f58586k);
        stringBuffer.append("\r\nOriginalSize:");
        stringBuffer.append(this.f58587l);
        stringBuffer.append("\r\nOriginalDuration:");
        stringBuffer.append(this.f58588m);
        stringBuffer.append("\r\nOriginalVideoBitrate:");
        stringBuffer.append(this.f58589n);
        stringBuffer.append("\r\nOriginalAudioBitrate:");
        stringBuffer.append(this.f58590o);
        stringBuffer.append("\r\nOriginalFps:");
        stringBuffer.append(this.f58591p);
        stringBuffer.append("\r\nOriginalWidth:");
        stringBuffer.append(this.f58592q);
        stringBuffer.append("\r\nOriginalHeight:");
        stringBuffer.append(this.f58593r);
        stringBuffer.append("\r\nCpStatus:");
        stringBuffer.append(this.f58594s);
        stringBuffer.append("\r\nCpSize:");
        stringBuffer.append(this.f58595t);
        stringBuffer.append("\r\nCpDuration:");
        stringBuffer.append(this.f58596u);
        stringBuffer.append("\r\nCpVideoBitrate:");
        stringBuffer.append(this.f58597v);
        stringBuffer.append("\r\nCpAudioiBitrate:");
        stringBuffer.append(this.f58598w);
        stringBuffer.append("\r\nCpFps:");
        stringBuffer.append(this.f58599x);
        stringBuffer.append("\r\nCpWidth:");
        stringBuffer.append(this.f58600y);
        stringBuffer.append("\r\nCpHeight:");
        stringBuffer.append(this.f58601z);
        stringBuffer.append("\r\nSendScene:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\nCDNIp:");
        stringBuffer.append(this.B);
        stringBuffer.append("\r\nOriginalAudioChannel:");
        stringBuffer.append(this.C);
        stringBuffer.append("\r\nSnsUrl:");
        stringBuffer.append(this.D);
        stringBuffer.append("\r\nupload_speed:");
        stringBuffer.append(this.E);
        stringBuffer.append("\r\nupload_time:");
        stringBuffer.append(this.F);
        return stringBuffer.toString();
    }

    public UploadVideoInfoStruct(String str) {
        String[] strArrSplit;
        this.f58579d = "";
        this.f58580e = "";
        this.f58581f = 0;
        this.f58582g = "";
        this.f58583h = "";
        this.f58584i = "";
        this.f58585j = 0L;
        this.f58586k = 0L;
        this.f58587l = 0L;
        this.f58588m = 0L;
        this.f58589n = 0L;
        this.f58590o = 0L;
        this.f58591p = 0L;
        this.f58592q = 0L;
        this.f58593r = 0L;
        this.f58594s = 0;
        this.f58595t = 0L;
        this.f58596u = 0L;
        this.f58597v = 0L;
        this.f58598w = 0L;
        this.f58599x = 0L;
        this.f58600y = 0L;
        this.f58601z = 0L;
        this.A = 0L;
        this.B = "";
        this.C = 0L;
        this.D = "";
        this.E = 0L;
        this.F = 0L;
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 29) {
            String[] strArr = new String[29];
            Arrays.fill(strArr, 0, 29, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f58579d = b("ToUser", strArrSplit[0], true);
        this.f58580e = b("MsgSource", strArrSplit[1], true);
        this.f58581f = x8.O(strArrSplit[2], 0);
        this.f58582g = b("FieldId", strArrSplit[3], true);
        this.f58583h = b("NewMd5", strArrSplit[4], true);
        this.f58584i = b("SnsInfoId", strArrSplit[5], true);
        this.f58585j = h(strArrSplit[6]);
        this.f58586k = h(strArrSplit[7]);
        this.f58587l = h(strArrSplit[8]);
        this.f58588m = h(strArrSplit[9]);
        this.f58589n = h(strArrSplit[10]);
        this.f58590o = h(strArrSplit[11]);
        this.f58591p = h(strArrSplit[12]);
        this.f58592q = h(strArrSplit[13]);
        this.f58593r = h(strArrSplit[14]);
        this.f58594s = x8.O(strArrSplit[15], 0);
        this.f58595t = h(strArrSplit[16]);
        this.f58596u = h(strArrSplit[17]);
        this.f58597v = h(strArrSplit[18]);
        this.f58598w = h(strArrSplit[19]);
        this.f58599x = h(strArrSplit[20]);
        this.f58600y = h(strArrSplit[21]);
        this.f58601z = h(strArrSplit[22]);
        this.A = h(strArrSplit[23]);
        this.B = b("CDNIp", strArrSplit[24], true);
        this.C = h(strArrSplit[25]);
        this.D = b("SnsUrl", strArrSplit[26], true);
        this.E = h(strArrSplit[27]);
        this.F = h(strArrSplit[28]);
    }
}

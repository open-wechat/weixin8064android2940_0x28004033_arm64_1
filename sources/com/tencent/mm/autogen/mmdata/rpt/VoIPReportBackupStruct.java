package com.tencent.mm.autogen.mmdata.rpt;

import java.util.Arrays;
import ql3.a;

/* loaded from: classes13.dex */
public final class VoIPReportBackupStruct extends a {
    public long A;
    public String B;
    public String C;
    public String D;
    public long E;
    public long F;
    public long G;
    public String H;

    /* renamed from: d, reason: collision with root package name */
    public long f58729d;

    /* renamed from: e, reason: collision with root package name */
    public long f58730e;

    /* renamed from: f, reason: collision with root package name */
    public long f58731f;

    /* renamed from: g, reason: collision with root package name */
    public String f58732g;

    /* renamed from: h, reason: collision with root package name */
    public String f58733h;

    /* renamed from: i, reason: collision with root package name */
    public long f58734i;

    /* renamed from: j, reason: collision with root package name */
    public long f58735j;

    /* renamed from: k, reason: collision with root package name */
    public long f58736k;

    /* renamed from: l, reason: collision with root package name */
    public long f58737l;

    /* renamed from: m, reason: collision with root package name */
    public String f58738m;

    /* renamed from: n, reason: collision with root package name */
    public String f58739n;

    /* renamed from: o, reason: collision with root package name */
    public String f58740o;

    /* renamed from: p, reason: collision with root package name */
    public String f58741p;

    /* renamed from: q, reason: collision with root package name */
    public long f58742q;

    /* renamed from: r, reason: collision with root package name */
    public long f58743r;

    /* renamed from: s, reason: collision with root package name */
    public String f58744s;

    /* renamed from: t, reason: collision with root package name */
    public long f58745t;

    /* renamed from: u, reason: collision with root package name */
    public long f58746u;

    /* renamed from: v, reason: collision with root package name */
    public String f58747v;

    /* renamed from: w, reason: collision with root package name */
    public String f58748w;

    /* renamed from: x, reason: collision with root package name */
    public String f58749x;

    /* renamed from: y, reason: collision with root package name */
    public String f58750y;

    /* renamed from: z, reason: collision with root package name */
    public String f58751z;

    public VoIPReportBackupStruct() {
        this.f58732g = "";
        this.f58733h = "";
        this.f58738m = "";
        this.f58739n = "";
        this.f58740o = "";
        this.f58741p = "";
        this.f58744s = "";
        this.f58747v = "";
        this.f58748w = "";
        this.f58749x = "";
        this.f58750y = "";
        this.f58751z = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.H = "";
    }

    @Override // ql3.a
    public int g() {
        return 29879;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58729d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58730e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58731f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58732g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58733h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58734i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58735j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58736k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58737l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58738m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58739n);
        stringBuffer.append(",");
        stringBuffer.append(this.f58740o);
        stringBuffer.append(",");
        stringBuffer.append(this.f58741p);
        stringBuffer.append(",");
        stringBuffer.append(this.f58742q);
        stringBuffer.append(",");
        stringBuffer.append(this.f58743r);
        stringBuffer.append(",");
        stringBuffer.append(this.f58744s);
        stringBuffer.append(",");
        stringBuffer.append(this.f58745t);
        stringBuffer.append(",");
        stringBuffer.append(this.f58746u);
        stringBuffer.append(",");
        stringBuffer.append(this.f58747v);
        stringBuffer.append(",");
        stringBuffer.append(this.f58748w);
        stringBuffer.append(",");
        stringBuffer.append(this.f58749x);
        stringBuffer.append(",");
        stringBuffer.append(this.f58750y);
        stringBuffer.append(",");
        stringBuffer.append(this.f58751z);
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
        stringBuffer.append(",");
        stringBuffer.append(this.G);
        stringBuffer.append(",");
        stringBuffer.append(this.H);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("voipType:");
        stringBuffer.append(this.f58729d);
        stringBuffer.append("\r\ntotalTime:");
        stringBuffer.append(this.f58730e);
        stringBuffer.append("\r\naudioDevicePlugs:");
        stringBuffer.append(this.f58731f);
        stringBuffer.append("\r\ndoubleLinkStatus:");
        stringBuffer.append(this.f58732g);
        stringBuffer.append("\r\npreviewSize:");
        stringBuffer.append(this.f58733h);
        stringBuffer.append("\r\nuseRemovePreviewCallback:");
        stringBuffer.append(this.f58734i);
        stringBuffer.append("\r\nuseRgb2Yuv:");
        stringBuffer.append(this.f58735j);
        stringBuffer.append("\r\nuseFaceBeauty:");
        stringBuffer.append(this.f58736k);
        stringBuffer.append("\r\nuseSTFilter:");
        stringBuffer.append(this.f58737l);
        stringBuffer.append("\r\ndecodeChange:");
        stringBuffer.append(this.f58738m);
        stringBuffer.append("\r\nencodeChange:");
        stringBuffer.append(this.f58739n);
        stringBuffer.append("\r\nminiViewChange:");
        stringBuffer.append(this.f58740o);
        stringBuffer.append("\r\nfullViewChange:");
        stringBuffer.append(this.f58741p);
        stringBuffer.append("\r\navgBatteryCost:");
        stringBuffer.append(this.f58742q);
        stringBuffer.append("\r\nuseSurfaceEncode:");
        stringBuffer.append(this.f58743r);
        stringBuffer.append("\r\naudioDevicePlugChange:");
        stringBuffer.append(this.f58744s);
        stringBuffer.append("\r\ncameraStatus:");
        stringBuffer.append(this.f58745t);
        stringBuffer.append("\r\ncloseReason:");
        stringBuffer.append(this.f58746u);
        stringBuffer.append("\r\nencodeSizeChange:");
        stringBuffer.append(this.f58747v);
        stringBuffer.append("\r\nbatteryTemperate:");
        stringBuffer.append(this.f58748w);
        stringBuffer.append("\r\nringtoneUseInfo:");
        stringBuffer.append(this.f58749x);
        stringBuffer.append("\r\nvoipInfo:");
        stringBuffer.append(this.f58750y);
        stringBuffer.append("\r\nfloatCardInfo:");
        stringBuffer.append(this.f58751z);
        stringBuffer.append("\r\nisFlutterVoip:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\nvirtualBackgroundInfo:");
        stringBuffer.append(this.B);
        stringBuffer.append("\r\ncpuLoadInfo:");
        stringBuffer.append(this.C);
        stringBuffer.append("\r\ncameraPauseInfo:");
        stringBuffer.append(this.D);
        stringBuffer.append("\r\nlandscapeMode:");
        stringBuffer.append(this.E);
        stringBuffer.append("\r\nisAdaptiveRotate:");
        stringBuffer.append(this.F);
        stringBuffer.append("\r\nisMultipleUser:");
        stringBuffer.append(this.G);
        stringBuffer.append("\r\nrev:");
        stringBuffer.append(this.H);
        return stringBuffer.toString();
    }

    public VoIPReportBackupStruct(String str) {
        String[] strArrSplit;
        this.f58732g = "";
        this.f58733h = "";
        this.f58738m = "";
        this.f58739n = "";
        this.f58740o = "";
        this.f58741p = "";
        this.f58744s = "";
        this.f58747v = "";
        this.f58748w = "";
        this.f58749x = "";
        this.f58750y = "";
        this.f58751z = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.H = "";
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 31) {
            String[] strArr = new String[31];
            Arrays.fill(strArr, 0, 31, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f58729d = h(strArrSplit[0]);
        this.f58730e = h(strArrSplit[1]);
        this.f58731f = h(strArrSplit[2]);
        this.f58732g = b("doubleLinkStatus", strArrSplit[3], true);
        this.f58733h = b("previewSize", strArrSplit[4], true);
        this.f58734i = h(strArrSplit[5]);
        this.f58735j = h(strArrSplit[6]);
        this.f58736k = h(strArrSplit[7]);
        this.f58737l = h(strArrSplit[8]);
        this.f58738m = b("decodeChange", strArrSplit[9], true);
        this.f58739n = b("encodeChange", strArrSplit[10], true);
        this.f58740o = b("miniViewChange", strArrSplit[11], true);
        this.f58741p = b("fullViewChange", strArrSplit[12], true);
        this.f58742q = h(strArrSplit[13]);
        this.f58743r = h(strArrSplit[14]);
        this.f58744s = b("audioDevicePlugChange", strArrSplit[15], true);
        this.f58745t = h(strArrSplit[16]);
        this.f58746u = h(strArrSplit[17]);
        this.f58747v = b("encodeSizeChange", strArrSplit[18], true);
        this.f58748w = b("batteryTemperate", strArrSplit[19], true);
        this.f58749x = b("ringtoneUseInfo", strArrSplit[20], true);
        this.f58750y = b("voipInfo", strArrSplit[21], true);
        this.f58751z = b("floatCardInfo", strArrSplit[22], true);
        this.A = h(strArrSplit[23]);
        this.B = b("virtualBackgroundInfo", strArrSplit[24], true);
        this.C = b("cpuLoadInfo", strArrSplit[25], true);
        this.D = b("cameraPauseInfo", strArrSplit[26], true);
        this.E = h(strArrSplit[27]);
        this.F = h(strArrSplit[28]);
        this.G = h(strArrSplit[29]);
        this.H = b("rev", strArrSplit[30], true);
    }
}

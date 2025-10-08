package com.tencent.mm.autogen.mmdata.rpt;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import ql3.a;

/* loaded from: classes4.dex */
public final class DownloadVideoInfoStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f53141d;

    /* renamed from: e, reason: collision with root package name */
    public String f53142e;

    /* renamed from: f, reason: collision with root package name */
    public long f53143f;

    /* renamed from: g, reason: collision with root package name */
    public String f53144g;

    /* renamed from: h, reason: collision with root package name */
    public String f53145h;

    /* renamed from: i, reason: collision with root package name */
    public int f53146i;

    /* renamed from: j, reason: collision with root package name */
    public String f53147j;

    /* renamed from: k, reason: collision with root package name */
    public long f53148k;

    /* renamed from: l, reason: collision with root package name */
    public long f53149l;

    /* renamed from: m, reason: collision with root package name */
    public long f53150m;

    /* renamed from: n, reason: collision with root package name */
    public long f53151n;

    /* renamed from: o, reason: collision with root package name */
    public long f53152o;

    /* renamed from: p, reason: collision with root package name */
    public long f53153p;

    /* renamed from: q, reason: collision with root package name */
    public long f53154q;

    /* renamed from: r, reason: collision with root package name */
    public long f53155r;

    /* renamed from: s, reason: collision with root package name */
    public long f53156s;

    /* renamed from: t, reason: collision with root package name */
    public String f53157t;

    /* renamed from: u, reason: collision with root package name */
    public long f53158u;

    /* renamed from: v, reason: collision with root package name */
    public long f53159v;

    /* renamed from: w, reason: collision with root package name */
    public long f53160w;

    /* renamed from: x, reason: collision with root package name */
    public String f53161x;

    public DownloadVideoInfoStruct() {
        this.f53141d = "";
        this.f53142e = "";
        this.f53143f = 0L;
        this.f53144g = "";
        this.f53145h = "";
        this.f53146i = 0;
        this.f53147j = "";
        this.f53148k = 0L;
        this.f53149l = 0L;
        this.f53150m = 0L;
        this.f53151n = 0L;
        this.f53152o = 0L;
        this.f53153p = 0L;
        this.f53154q = 0L;
        this.f53155r = 0L;
        this.f53156s = 0L;
        this.f53157t = "";
        this.f53158u = 0L;
        this.f53159v = 0L;
        this.f53160w = 0L;
        this.f53161x = "";
    }

    @Override // ql3.a
    public int g() {
        return 13795;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53141d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53142e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53143f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53144g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53145h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53146i);
        stringBuffer.append(",");
        stringBuffer.append(this.f53147j);
        stringBuffer.append(",");
        stringBuffer.append(this.f53148k);
        stringBuffer.append(",");
        stringBuffer.append(this.f53149l);
        stringBuffer.append(",");
        stringBuffer.append(this.f53150m);
        stringBuffer.append(",");
        stringBuffer.append(this.f53151n);
        stringBuffer.append(",");
        stringBuffer.append(this.f53152o);
        stringBuffer.append(",");
        stringBuffer.append(this.f53153p);
        stringBuffer.append(",");
        stringBuffer.append(this.f53154q);
        stringBuffer.append(",");
        stringBuffer.append(this.f53155r);
        stringBuffer.append(",");
        stringBuffer.append(this.f53156s);
        stringBuffer.append(",");
        stringBuffer.append(this.f53157t);
        stringBuffer.append(",");
        stringBuffer.append(this.f53158u);
        stringBuffer.append(",");
        stringBuffer.append(this.f53159v);
        stringBuffer.append(",");
        stringBuffer.append(this.f53160w);
        stringBuffer.append(",");
        stringBuffer.append(this.f53161x);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FromUser:");
        stringBuffer.append(this.f53141d);
        stringBuffer.append("\r\nSession:");
        stringBuffer.append(this.f53142e);
        stringBuffer.append("\r\nChatNum:");
        stringBuffer.append(this.f53143f);
        stringBuffer.append("\r\nFileId:");
        stringBuffer.append(this.f53144g);
        stringBuffer.append("\r\nSnsUrl:");
        stringBuffer.append(this.f53145h);
        stringBuffer.append("\r\nNetType:");
        stringBuffer.append(this.f53146i);
        stringBuffer.append("\r\nNewMd5:");
        stringBuffer.append(this.f53147j);
        stringBuffer.append("\r\nDownloadStartTime:");
        stringBuffer.append(this.f53148k);
        stringBuffer.append("\r\nDownloadEndTime:");
        stringBuffer.append(this.f53149l);
        stringBuffer.append("\r\nVideoSize:");
        stringBuffer.append(this.f53150m);
        stringBuffer.append("\r\nVideoDuration:");
        stringBuffer.append(this.f53151n);
        stringBuffer.append("\r\nVideoBitrate:");
        stringBuffer.append(this.f53152o);
        stringBuffer.append("\r\nAudioBitrate:");
        stringBuffer.append(this.f53153p);
        stringBuffer.append("\r\nVideoFps:");
        stringBuffer.append(this.f53154q);
        stringBuffer.append("\r\nVideoWidth:");
        stringBuffer.append(this.f53155r);
        stringBuffer.append("\r\nVideoHeight:");
        stringBuffer.append(this.f53156s);
        stringBuffer.append("\r\nCDNIp:");
        stringBuffer.append(this.f53157t);
        stringBuffer.append("\r\nOriginalAudioChannel:");
        stringBuffer.append(this.f53158u);
        stringBuffer.append("\r\nHadPreloadSize:");
        stringBuffer.append(this.f53159v);
        stringBuffer.append("\r\nHadPreloadCompletion:");
        stringBuffer.append(this.f53160w);
        stringBuffer.append("\r\nPublishid:");
        stringBuffer.append(this.f53161x);
        return stringBuffer.toString();
    }

    public DownloadVideoInfoStruct(String str) {
        String[] strArrSplit;
        this.f53141d = "";
        this.f53142e = "";
        this.f53143f = 0L;
        this.f53144g = "";
        this.f53145h = "";
        this.f53146i = 0;
        this.f53147j = "";
        this.f53148k = 0L;
        this.f53149l = 0L;
        this.f53150m = 0L;
        this.f53151n = 0L;
        this.f53152o = 0L;
        this.f53153p = 0L;
        this.f53154q = 0L;
        this.f53155r = 0L;
        this.f53156s = 0L;
        this.f53157t = "";
        this.f53158u = 0L;
        this.f53159v = 0L;
        this.f53160w = 0L;
        this.f53161x = "";
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 21) {
            String[] strArr = new String[21];
            Arrays.fill(strArr, 0, 21, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f53141d = b("FromUser", strArrSplit[0], true);
        this.f53142e = b("Session", strArrSplit[1], true);
        this.f53143f = h(strArrSplit[2]);
        this.f53144g = b("FileId", strArrSplit[3], true);
        this.f53145h = b("SnsUrl", strArrSplit[4], true);
        this.f53146i = x8.O(strArrSplit[5], 0);
        this.f53147j = b("NewMd5", strArrSplit[6], true);
        this.f53148k = h(strArrSplit[7]);
        this.f53149l = h(strArrSplit[8]);
        this.f53150m = h(strArrSplit[9]);
        this.f53151n = h(strArrSplit[10]);
        this.f53152o = h(strArrSplit[11]);
        this.f53153p = h(strArrSplit[12]);
        this.f53154q = h(strArrSplit[13]);
        this.f53155r = h(strArrSplit[14]);
        this.f53156s = h(strArrSplit[15]);
        this.f53157t = b("CDNIp", strArrSplit[16], true);
        this.f53158u = h(strArrSplit[17]);
        this.f53159v = h(strArrSplit[18]);
        this.f53160w = h(strArrSplit[19]);
        this.f53161x = b("Publishid", strArrSplit[20], true);
    }
}

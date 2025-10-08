package com.tencent.mm.autogen.mmdata.rpt;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import ql3.a;

/* loaded from: classes4.dex */
public final class PreloadVideoInfoStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56942d;

    /* renamed from: e, reason: collision with root package name */
    public long f56943e;

    /* renamed from: f, reason: collision with root package name */
    public long f56944f;

    /* renamed from: g, reason: collision with root package name */
    public String f56945g;

    /* renamed from: h, reason: collision with root package name */
    public long f56946h;

    /* renamed from: i, reason: collision with root package name */
    public int f56947i;

    /* renamed from: j, reason: collision with root package name */
    public long f56948j;

    /* renamed from: k, reason: collision with root package name */
    public String f56949k;

    /* renamed from: l, reason: collision with root package name */
    public String f56950l;

    /* renamed from: m, reason: collision with root package name */
    public String f56951m;

    /* renamed from: n, reason: collision with root package name */
    public long f56952n;

    /* renamed from: o, reason: collision with root package name */
    public String f56953o;

    /* renamed from: p, reason: collision with root package name */
    public String f56954p;

    /* renamed from: q, reason: collision with root package name */
    public String f56955q;

    /* renamed from: r, reason: collision with root package name */
    public int f56956r;

    /* renamed from: s, reason: collision with root package name */
    public String f56957s;

    public PreloadVideoInfoStruct() {
        this.f56942d = 0L;
        this.f56943e = 0L;
        this.f56944f = 0L;
        this.f56945g = "";
        this.f56946h = 0L;
        this.f56947i = 0;
        this.f56948j = 0L;
        this.f56949k = "";
        this.f56950l = "";
        this.f56951m = "";
        this.f56952n = 0L;
        this.f56953o = "";
        this.f56954p = "";
        this.f56955q = "";
        this.f56957s = "";
    }

    @Override // ql3.a
    public int g() {
        return 14499;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56942d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56943e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56944f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56945g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56946h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56947i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56948j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56949k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56950l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56951m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56952n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56953o);
        stringBuffer.append(",");
        stringBuffer.append(this.f56954p);
        stringBuffer.append(",");
        stringBuffer.append(this.f56955q);
        stringBuffer.append(",");
        stringBuffer.append(this.f56956r);
        stringBuffer.append(",");
        stringBuffer.append(this.f56957s);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("DownloadStartTime:");
        stringBuffer.append(this.f56942d);
        stringBuffer.append("\r\nDownloadEndTime:");
        stringBuffer.append(this.f56943e);
        stringBuffer.append("\r\nDownloadSize:");
        stringBuffer.append(this.f56944f);
        stringBuffer.append("\r\nNewMd5:");
        stringBuffer.append(this.f56945g);
        stringBuffer.append("\r\nMsgType:");
        stringBuffer.append(this.f56946h);
        stringBuffer.append("\r\nDownloadSpeed:");
        stringBuffer.append(this.f56947i);
        stringBuffer.append("\r\nHadFinishSize:");
        stringBuffer.append(this.f56948j);
        stringBuffer.append("\r\nCDNIp:");
        stringBuffer.append(this.f56949k);
        stringBuffer.append("\r\nFromUser:");
        stringBuffer.append(this.f56950l);
        stringBuffer.append("\r\nSession:");
        stringBuffer.append(this.f56951m);
        stringBuffer.append("\r\nChatroomNum:");
        stringBuffer.append(this.f56952n);
        stringBuffer.append("\r\nFileId:");
        stringBuffer.append(this.f56953o);
        stringBuffer.append("\r\nSnsUrl:");
        stringBuffer.append(this.f56954p);
        stringBuffer.append("\r\nPublishid:");
        stringBuffer.append(this.f56955q);
        stringBuffer.append("\r\nBackSourceCount:");
        stringBuffer.append(this.f56956r);
        stringBuffer.append("\r\nVideoColdRuleExptGroupId:");
        stringBuffer.append(this.f56957s);
        return stringBuffer.toString();
    }

    public PreloadVideoInfoStruct(String str) {
        String[] strArrSplit;
        this.f56942d = 0L;
        this.f56943e = 0L;
        this.f56944f = 0L;
        this.f56945g = "";
        this.f56946h = 0L;
        this.f56947i = 0;
        this.f56948j = 0L;
        this.f56949k = "";
        this.f56950l = "";
        this.f56951m = "";
        this.f56952n = 0L;
        this.f56953o = "";
        this.f56954p = "";
        this.f56955q = "";
        this.f56957s = "";
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 16) {
            String[] strArr = new String[16];
            Arrays.fill(strArr, 0, 16, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f56942d = h(strArrSplit[0]);
        this.f56943e = h(strArrSplit[1]);
        this.f56944f = h(strArrSplit[2]);
        this.f56945g = b("NewMd5", strArrSplit[3], true);
        this.f56946h = h(strArrSplit[4]);
        this.f56947i = x8.O(strArrSplit[5], 0);
        this.f56948j = h(strArrSplit[6]);
        this.f56949k = b("CDNIp", strArrSplit[7], true);
        this.f56950l = b("FromUser", strArrSplit[8], true);
        this.f56951m = b("Session", strArrSplit[9], true);
        this.f56952n = h(strArrSplit[10]);
        this.f56953o = b("FileId", strArrSplit[11], true);
        this.f56954p = b("SnsUrl", strArrSplit[12], true);
        this.f56955q = b("Publishid", strArrSplit[13], true);
        this.f56956r = x8.O(strArrSplit[14], 0);
        this.f56957s = b("VideoColdRuleExptGroupId", strArrSplit[15], true);
    }
}

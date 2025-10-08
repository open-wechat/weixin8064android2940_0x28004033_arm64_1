package com.tencent.mm.autogen.mmdata.rpt;

import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;
import ql3.a;

/* loaded from: classes4.dex */
public final class MMImageExifInfoStruct extends a {
    public String A;
    public String B;
    public long C;

    /* renamed from: d, reason: collision with root package name */
    public String f55957d;

    /* renamed from: e, reason: collision with root package name */
    public long f55958e;

    /* renamed from: f, reason: collision with root package name */
    public long f55959f;

    /* renamed from: g, reason: collision with root package name */
    public long f55960g;

    /* renamed from: h, reason: collision with root package name */
    public long f55961h;

    /* renamed from: i, reason: collision with root package name */
    public long f55962i;

    /* renamed from: j, reason: collision with root package name */
    public long f55963j;

    /* renamed from: k, reason: collision with root package name */
    public long f55964k;

    /* renamed from: l, reason: collision with root package name */
    public String f55965l;

    /* renamed from: m, reason: collision with root package name */
    public String f55966m;

    /* renamed from: n, reason: collision with root package name */
    public long f55967n;

    /* renamed from: o, reason: collision with root package name */
    public long f55968o;

    /* renamed from: p, reason: collision with root package name */
    public String f55969p;

    /* renamed from: q, reason: collision with root package name */
    public String f55970q;

    /* renamed from: r, reason: collision with root package name */
    public long f55971r;

    /* renamed from: s, reason: collision with root package name */
    public long f55972s;

    /* renamed from: t, reason: collision with root package name */
    public long f55973t;

    /* renamed from: u, reason: collision with root package name */
    public long f55974u;

    /* renamed from: v, reason: collision with root package name */
    public String f55975v;

    /* renamed from: w, reason: collision with root package name */
    public String f55976w;

    /* renamed from: x, reason: collision with root package name */
    public String f55977x;

    /* renamed from: y, reason: collision with root package name */
    public long f55978y;

    /* renamed from: z, reason: collision with root package name */
    public String f55979z;

    public MMImageExifInfoStruct() {
        this.f55957d = "";
        this.f55958e = 0L;
        this.f55959f = 0L;
        this.f55960g = 0L;
        this.f55961h = 0L;
        this.f55962i = 0L;
        this.f55963j = 0L;
        this.f55964k = 0L;
        this.f55965l = "";
        this.f55966m = "";
        this.f55967n = 0L;
        this.f55968o = 0L;
        this.f55969p = "";
        this.f55970q = "";
        this.f55971r = 0L;
        this.f55972s = 0L;
        this.f55973t = 0L;
        this.f55974u = 0L;
        this.f55975v = "";
        this.f55976w = "";
        this.f55977x = "";
        this.f55978y = 0L;
        this.f55979z = "";
        this.A = "";
        this.B = "";
        this.C = 0L;
    }

    @Override // ql3.a
    public int g() {
        return 16585;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55957d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55958e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55959f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55960g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55961h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55962i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55963j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55964k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55965l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55966m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55967n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55968o);
        stringBuffer.append(",");
        stringBuffer.append(this.f55969p);
        stringBuffer.append(",");
        stringBuffer.append(this.f55970q);
        stringBuffer.append(",");
        stringBuffer.append(this.f55971r);
        stringBuffer.append(",");
        stringBuffer.append(this.f55972s);
        stringBuffer.append(",");
        stringBuffer.append(this.f55973t);
        stringBuffer.append(",");
        stringBuffer.append(this.f55974u);
        stringBuffer.append(",");
        stringBuffer.append(this.f55975v);
        stringBuffer.append(",");
        stringBuffer.append(this.f55976w);
        stringBuffer.append(",");
        stringBuffer.append(this.f55977x);
        stringBuffer.append(",");
        stringBuffer.append(this.f55978y);
        stringBuffer.append(",");
        stringBuffer.append(this.f55979z);
        stringBuffer.append(",");
        stringBuffer.append(this.A);
        stringBuffer.append(",");
        stringBuffer.append(this.B);
        stringBuffer.append(",");
        stringBuffer.append(this.C);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ID:");
        stringBuffer.append(this.f55957d);
        stringBuffer.append("\r\nMediaType:");
        stringBuffer.append(this.f55958e);
        stringBuffer.append("\r\nOriginWidth:");
        stringBuffer.append(this.f55959f);
        stringBuffer.append("\r\nOriginHeight:");
        stringBuffer.append(this.f55960g);
        stringBuffer.append("\r\nCompressedWidth:");
        stringBuffer.append(this.f55961h);
        stringBuffer.append("\r\nCompressedHeight:");
        stringBuffer.append(this.f55962i);
        stringBuffer.append("\r\nOriginSize:");
        stringBuffer.append(this.f55963j);
        stringBuffer.append("\r\nCompressedSize:");
        stringBuffer.append(this.f55964k);
        stringBuffer.append("\r\nFNumber:");
        stringBuffer.append(this.f55965l);
        stringBuffer.append("\r\nExposureTime:");
        stringBuffer.append(this.f55966m);
        stringBuffer.append("\r\nISO:");
        stringBuffer.append(this.f55967n);
        stringBuffer.append("\r\nFlash:");
        stringBuffer.append(this.f55968o);
        stringBuffer.append("\r\nLensModel:");
        stringBuffer.append(this.f55969p);
        stringBuffer.append("\r\nCreatTime:");
        stringBuffer.append(this.f55970q);
        stringBuffer.append("\r\nIsFromWeChat:");
        stringBuffer.append(this.f55971r);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f55972s);
        stringBuffer.append("\r\nsceneType:");
        stringBuffer.append(this.f55973t);
        stringBuffer.append("\r\nfileSource:");
        stringBuffer.append(this.f55974u);
        stringBuffer.append("\r\nmake:");
        stringBuffer.append(this.f55975v);
        stringBuffer.append("\r\nsoftware:");
        stringBuffer.append(this.f55976w);
        stringBuffer.append("\r\nfileExt:");
        stringBuffer.append(this.f55977x);
        stringBuffer.append("\r\nfaceCount:");
        stringBuffer.append(this.f55978y);
        stringBuffer.append("\r\nYCbCrSubSampling:");
        stringBuffer.append(this.f55979z);
        stringBuffer.append("\r\nmd5:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\npublishId:");
        stringBuffer.append(this.B);
        stringBuffer.append("\r\ndestMeidaType:");
        stringBuffer.append(this.C);
        return stringBuffer.toString();
    }

    public MMImageExifInfoStruct(String str) {
        String[] strArrSplit;
        this.f55957d = "";
        this.f55958e = 0L;
        this.f55959f = 0L;
        this.f55960g = 0L;
        this.f55961h = 0L;
        this.f55962i = 0L;
        this.f55963j = 0L;
        this.f55964k = 0L;
        this.f55965l = "";
        this.f55966m = "";
        this.f55967n = 0L;
        this.f55968o = 0L;
        this.f55969p = "";
        this.f55970q = "";
        this.f55971r = 0L;
        this.f55972s = 0L;
        this.f55973t = 0L;
        this.f55974u = 0L;
        this.f55975v = "";
        this.f55976w = "";
        this.f55977x = "";
        this.f55978y = 0L;
        this.f55979z = "";
        this.A = "";
        this.B = "";
        this.C = 0L;
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 26) {
            String[] strArr = new String[26];
            Arrays.fill(strArr, 0, 26, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f55957d = b("ID", strArrSplit[0], true);
        this.f55958e = h(strArrSplit[1]);
        this.f55959f = h(strArrSplit[2]);
        this.f55960g = h(strArrSplit[3]);
        this.f55961h = h(strArrSplit[4]);
        this.f55962i = h(strArrSplit[5]);
        this.f55963j = h(strArrSplit[6]);
        this.f55964k = h(strArrSplit[7]);
        this.f55965l = b(ExifInterface.TAG_F_NUMBER, strArrSplit[8], true);
        this.f55966m = b(ExifInterface.TAG_EXPOSURE_TIME, strArrSplit[9], true);
        this.f55967n = h(strArrSplit[10]);
        this.f55968o = h(strArrSplit[11]);
        this.f55969p = b(ExifInterface.TAG_LENS_MODEL, strArrSplit[12], true);
        this.f55970q = b("CreatTime", strArrSplit[13], true);
        this.f55971r = h(strArrSplit[14]);
        this.f55972s = h(strArrSplit[15]);
        this.f55973t = h(strArrSplit[16]);
        this.f55974u = h(strArrSplit[17]);
        this.f55975v = b("make", strArrSplit[18], true);
        this.f55976w = b("software", strArrSplit[19], true);
        this.f55977x = b("fileExt", strArrSplit[20], true);
        this.f55978y = h(strArrSplit[21]);
        this.f55979z = b(ExifInterface.TAG_Y_CB_CR_SUB_SAMPLING, strArrSplit[22], true);
        this.A = b("md5", strArrSplit[23], true);
        this.B = b("publishId", strArrSplit[24], true);
        this.C = h(strArrSplit[25]);
    }
}

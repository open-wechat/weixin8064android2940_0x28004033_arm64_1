package com.tencent.mm.autogen.mmdata.rpt;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import ql3.a;

/* loaded from: classes10.dex */
public final class MvCreateActionStruct extends a {
    public long A;
    public long B;
    public String C;
    public long D;
    public String E;
    public int F;
    public int G;
    public int H;

    /* renamed from: d */
    public String f56568d;

    /* renamed from: e */
    public String f56569e;

    /* renamed from: f */
    public String f56570f;

    /* renamed from: g */
    public String f56571g;

    /* renamed from: h */
    public String f56572h;

    /* renamed from: i */
    public String f56573i;

    /* renamed from: j */
    public String f56574j;

    /* renamed from: k */
    public long f56575k;

    /* renamed from: l */
    public long f56576l;

    /* renamed from: m */
    public String f56577m;

    /* renamed from: n */
    public String f56578n;

    /* renamed from: o */
    public String f56579o;

    /* renamed from: p */
    public long f56580p;

    /* renamed from: q */
    public String f56581q;

    /* renamed from: r */
    public String f56582r;

    /* renamed from: s */
    public String f56583s;

    /* renamed from: t */
    public String f56584t;

    /* renamed from: u */
    public String f56585u;

    /* renamed from: v */
    public long f56586v;

    /* renamed from: w */
    public long f56587w;

    /* renamed from: x */
    public long f56588x;

    /* renamed from: y */
    public long f56589y;

    /* renamed from: z */
    public long f56590z;

    public MvCreateActionStruct() {
        this.f56568d = "";
        this.f56569e = "";
        this.f56570f = "";
        this.f56571g = "";
        this.f56572h = "";
        this.f56573i = "";
        this.f56574j = "";
        this.f56577m = "";
        this.f56578n = "";
        this.f56579o = "";
        this.f56581q = "";
        this.f56582r = "";
        this.f56583s = "";
        this.f56584t = "";
        this.f56585u = "";
        this.C = "";
        this.E = "";
    }

    @Override // ql3.a
    public int g() {
        return 22259;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56568d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56569e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56570f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56571g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56572h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56573i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56574j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56575k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56576l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56577m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56578n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56579o);
        stringBuffer.append(",");
        stringBuffer.append(this.f56580p);
        stringBuffer.append(",");
        stringBuffer.append(this.f56581q);
        stringBuffer.append(",");
        stringBuffer.append(this.f56582r);
        stringBuffer.append(",");
        stringBuffer.append(this.f56583s);
        stringBuffer.append(",");
        stringBuffer.append(this.f56584t);
        stringBuffer.append(",");
        stringBuffer.append(this.f56585u);
        stringBuffer.append(",");
        stringBuffer.append(this.f56586v);
        stringBuffer.append(",");
        stringBuffer.append(this.f56587w);
        stringBuffer.append(",");
        stringBuffer.append(this.f56588x);
        stringBuffer.append(",");
        stringBuffer.append(this.f56589y);
        stringBuffer.append(",");
        stringBuffer.append(this.f56590z);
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
        StringBuffer stringBuffer = new StringBuffer("ContextId:");
        stringBuffer.append(this.f56568d);
        stringBuffer.append("\r\nCreateContextId:");
        stringBuffer.append(this.f56569e);
        stringBuffer.append("\r\nSongName:");
        stringBuffer.append(this.f56570f);
        stringBuffer.append("\r\nSongId:");
        stringBuffer.append(this.f56571g);
        stringBuffer.append("\r\nWebUrl:");
        stringBuffer.append(this.f56572h);
        stringBuffer.append("\r\nDataUrl:");
        stringBuffer.append(this.f56573i);
        stringBuffer.append("\r\nSinger:");
        stringBuffer.append(this.f56574j);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f56575k);
        stringBuffer.append("\r\nIsSave:");
        stringBuffer.append(this.f56576l);
        stringBuffer.append("\r\nMvUserId:");
        stringBuffer.append(this.f56577m);
        stringBuffer.append("\r\nMvObjectId:");
        stringBuffer.append(this.f56578n);
        stringBuffer.append("\r\nFinderSessionId:");
        stringBuffer.append(this.f56579o);
        stringBuffer.append("\r\nIsFinderNew:");
        stringBuffer.append(this.f56580p);
        stringBuffer.append("\r\nPartList:");
        stringBuffer.append(this.f56581q);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f56582r);
        stringBuffer.append("\r\nFinderUin:");
        stringBuffer.append(this.f56583s);
        stringBuffer.append("\r\nKeyWord:");
        stringBuffer.append(this.f56584t);
        stringBuffer.append("\r\nExpId:");
        stringBuffer.append(this.f56585u);
        stringBuffer.append("\r\nPosition:");
        stringBuffer.append(this.f56586v);
        stringBuffer.append("\r\nPartNum:");
        stringBuffer.append(this.f56587w);
        stringBuffer.append("\r\nPartId:");
        stringBuffer.append(this.f56588x);
        stringBuffer.append("\r\nFeedFrom:");
        stringBuffer.append(this.f56589y);
        stringBuffer.append("\r\nIsEdit:");
        stringBuffer.append(this.f56590z);
        stringBuffer.append("\r\nIsNull:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.B);
        stringBuffer.append("\r\nRequestId:");
        stringBuffer.append(this.C);
        stringBuffer.append("\r\nCreateType:");
        stringBuffer.append(this.D);
        stringBuffer.append("\r\nMaterialCount:");
        stringBuffer.append(this.E);
        stringBuffer.append("\r\nTransition:");
        stringBuffer.append(this.F);
        stringBuffer.append("\r\nHideMediaCount:");
        stringBuffer.append(this.G);
        stringBuffer.append("\r\nPageType:");
        stringBuffer.append(this.H);
        return stringBuffer.toString();
    }

    public MvCreateActionStruct(String str) {
        String[] strArrSplit;
        this.f56568d = "";
        this.f56569e = "";
        this.f56570f = "";
        this.f56571g = "";
        this.f56572h = "";
        this.f56573i = "";
        this.f56574j = "";
        this.f56577m = "";
        this.f56578n = "";
        this.f56579o = "";
        this.f56581q = "";
        this.f56582r = "";
        this.f56583s = "";
        this.f56584t = "";
        this.f56585u = "";
        this.C = "";
        this.E = "";
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 31) {
            String[] strArr = new String[31];
            Arrays.fill(strArr, 0, 31, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f56568d = b("ContextId", strArrSplit[0], true);
        this.f56569e = b("CreateContextId", strArrSplit[1], true);
        this.f56570f = b("SongName", strArrSplit[2], true);
        this.f56571g = b("SongId", strArrSplit[3], true);
        this.f56572h = b("WebUrl", strArrSplit[4], true);
        this.f56573i = b("DataUrl", strArrSplit[5], true);
        this.f56574j = b("Singer", strArrSplit[6], true);
        this.f56575k = h(strArrSplit[7]);
        this.f56576l = h(strArrSplit[8]);
        this.f56577m = b("MvUserId", strArrSplit[9], true);
        this.f56578n = b("MvObjectId", strArrSplit[10], true);
        this.f56579o = b("FinderSessionId", strArrSplit[11], true);
        this.f56580p = h(strArrSplit[12]);
        this.f56581q = b("PartList", strArrSplit[13], true);
        this.f56582r = b("FeedId", strArrSplit[14], true);
        this.f56583s = b("FinderUin", strArrSplit[15], true);
        this.f56584t = b("KeyWord", strArrSplit[16], true);
        this.f56585u = b("ExpId", strArrSplit[17], true);
        this.f56586v = h(strArrSplit[18]);
        this.f56587w = h(strArrSplit[19]);
        this.f56588x = h(strArrSplit[20]);
        this.f56589y = h(strArrSplit[21]);
        this.f56590z = h(strArrSplit[22]);
        this.A = h(strArrSplit[23]);
        this.B = h(strArrSplit[24]);
        this.C = b("RequestId", strArrSplit[25], true);
        this.D = h(strArrSplit[26]);
        this.E = b("MaterialCount", strArrSplit[27], true);
        this.F = x8.O(strArrSplit[28], 0);
        this.G = x8.O(strArrSplit[29], 0);
        this.H = x8.O(strArrSplit[30], 0);
    }
}

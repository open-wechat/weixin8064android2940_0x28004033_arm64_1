package com.tencent.mm.autogen.mmdata.rpt;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import ql3.a;

/* loaded from: classes8.dex */
public final class PageFlowDetailStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f56904d;

    /* renamed from: e, reason: collision with root package name */
    public String f56905e;

    /* renamed from: f, reason: collision with root package name */
    public long f56906f;

    /* renamed from: g, reason: collision with root package name */
    public String f56907g;

    /* renamed from: h, reason: collision with root package name */
    public long f56908h;

    /* renamed from: i, reason: collision with root package name */
    public long f56909i;

    /* renamed from: j, reason: collision with root package name */
    public long f56910j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f56911k;

    /* renamed from: l, reason: collision with root package name */
    public long f56912l;

    public PageFlowDetailStruct() {
        this.f56904d = 0;
        this.f56905e = "";
        this.f56906f = 0L;
        this.f56907g = "";
        this.f56908h = 0L;
        this.f56909i = 0L;
        this.f56910j = 0L;
        this.f56912l = 0L;
    }

    @Override // ql3.a
    public int g() {
        return 15885;
    }

    @Override // ql3.a
    public String m() {
        return p(",");
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PID:");
        stringBuffer.append(this.f56904d);
        stringBuffer.append("\r\nPName:");
        stringBuffer.append(this.f56905e);
        stringBuffer.append("\r\nSeq:");
        stringBuffer.append(this.f56906f);
        stringBuffer.append("\r\nName:");
        stringBuffer.append(this.f56907g);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f56908h);
        stringBuffer.append("\r\nTimeStampMs:");
        stringBuffer.append(this.f56909i);
        stringBuffer.append("\r\nGreenManFg:");
        stringBuffer.append(this.f56910j);
        stringBuffer.append("\r\nQueueFgBool:");
        stringBuffer.append(this.f56911k);
        stringBuffer.append("\r\nHashCode:");
        stringBuffer.append(this.f56912l);
        return stringBuffer.toString();
    }

    public String p(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56904d);
        stringBuffer.append(str);
        stringBuffer.append(this.f56905e);
        stringBuffer.append(str);
        stringBuffer.append(this.f56906f);
        stringBuffer.append(str);
        stringBuffer.append(this.f56907g);
        stringBuffer.append(str);
        stringBuffer.append(this.f56908h);
        stringBuffer.append(str);
        stringBuffer.append(this.f56909i);
        stringBuffer.append(str);
        stringBuffer.append(this.f56910j);
        stringBuffer.append(str);
        stringBuffer.append(this.f56911k ? 1 : 0);
        stringBuffer.append(str);
        stringBuffer.append(this.f56912l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    public PageFlowDetailStruct(String str) {
        String[] strArrSplit;
        this.f56904d = 0;
        this.f56905e = "";
        this.f56906f = 0L;
        this.f56907g = "";
        this.f56908h = 0L;
        this.f56909i = 0L;
        this.f56910j = 0L;
        this.f56912l = 0L;
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 9) {
            String[] strArr = new String[9];
            Arrays.fill(strArr, 0, 9, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f56904d = x8.O(strArrSplit[0], 0);
        this.f56905e = b("PName", strArrSplit[1], true);
        this.f56906f = h(strArrSplit[2]);
        this.f56907g = b("Name", strArrSplit[3], true);
        this.f56908h = h(strArrSplit[4]);
        this.f56909i = h(strArrSplit[5]);
        this.f56910j = h(strArrSplit[6]);
        this.f56911k = x8.O(strArrSplit[7], 0) != 0;
        this.f56912l = h(strArrSplit[8]);
    }
}

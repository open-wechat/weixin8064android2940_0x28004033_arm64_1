package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class NewInitPerformanceStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56780d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f56781e;

    /* renamed from: f, reason: collision with root package name */
    public long f56782f;

    /* renamed from: g, reason: collision with root package name */
    public long f56783g;

    /* renamed from: h, reason: collision with root package name */
    public long f56784h;

    /* renamed from: i, reason: collision with root package name */
    public long f56785i;

    /* renamed from: j, reason: collision with root package name */
    public int f56786j;

    /* renamed from: k, reason: collision with root package name */
    public long f56787k;

    /* renamed from: l, reason: collision with root package name */
    public long f56788l;

    /* renamed from: m, reason: collision with root package name */
    public long f56789m;

    /* renamed from: n, reason: collision with root package name */
    public long f56790n;

    /* renamed from: o, reason: collision with root package name */
    public long f56791o;

    @Override // ql3.a
    public int g() {
        return 35001;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56780d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56781e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56782f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56783g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56784h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56785i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56786j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56787k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56788l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56789m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56790n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56791o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("reversion:");
        stringBuffer.append(this.f56780d);
        stringBuffer.append("\r\ninnerVersion:");
        stringBuffer.append(this.f56781e);
        stringBuffer.append("\r\ntotalCost:");
        stringBuffer.append(this.f56782f);
        stringBuffer.append("\r\ntotalTimePerCmd:");
        stringBuffer.append(this.f56783g);
        stringBuffer.append("\r\nclientExecuteCost:");
        stringBuffer.append(this.f56784h);
        stringBuffer.append("\r\nclientExecuteCostPerCmd:");
        stringBuffer.append(this.f56785i);
        stringBuffer.append("\r\nerrCode:");
        stringBuffer.append(this.f56786j);
        stringBuffer.append("\r\ncmdCount:");
        stringBuffer.append(this.f56787k);
        stringBuffer.append("\r\nnetCost:");
        stringBuffer.append(this.f56788l);
        stringBuffer.append("\r\nfinishCmdCnt:");
        stringBuffer.append(this.f56789m);
        stringBuffer.append("\r\nmaxBatchCnt:");
        stringBuffer.append(this.f56790n);
        stringBuffer.append("\r\nisGetExptBeforeInit:");
        stringBuffer.append(this.f56791o);
        return stringBuffer.toString();
    }
}

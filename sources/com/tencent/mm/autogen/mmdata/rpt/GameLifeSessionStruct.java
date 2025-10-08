package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class GameLifeSessionStruct extends a {

    /* renamed from: d */
    public long f55504d;

    /* renamed from: e */
    public long f55505e;

    /* renamed from: f */
    public long f55506f;

    /* renamed from: g */
    public long f55507g;

    /* renamed from: h */
    public long f55508h;

    /* renamed from: k */
    public long f55511k;

    /* renamed from: m */
    public long f55513m;

    /* renamed from: o */
    public long f55515o;

    /* renamed from: r */
    public long f55518r;

    /* renamed from: i */
    public final String f55509i = "";

    /* renamed from: j */
    public String f55510j = "";

    /* renamed from: l */
    public String f55512l = "";

    /* renamed from: n */
    public String f55514n = "";

    /* renamed from: p */
    public String f55516p = "";

    /* renamed from: q */
    public String f55517q = "";

    @Override // ql3.a
    public int g() {
        return 20488;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55504d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55505e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55506f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55507g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55508h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55509i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55510j);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f55511k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55512l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55513m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55514n);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55515o);
        stringBuffer.append(",");
        stringBuffer.append(this.f55516p);
        stringBuffer.append(",");
        stringBuffer.append(this.f55517q);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f55518r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SceneID:");
        stringBuffer.append(this.f55504d);
        stringBuffer.append("\r\nUIArea:");
        stringBuffer.append(this.f55505e);
        stringBuffer.append("\r\nPositionID:");
        stringBuffer.append(this.f55506f);
        stringBuffer.append("\r\nActionID:");
        stringBuffer.append(this.f55507g);
        stringBuffer.append("\r\nSourceID:");
        stringBuffer.append(this.f55508h);
        stringBuffer.append("\r\nGameID:");
        stringBuffer.append(this.f55509i);
        stringBuffer.append("\r\nActionStatus:");
        stringBuffer.append(this.f55510j);
        stringBuffer.append("\r\nGiftID:0\r\nGiftType:0\r\nfrom_account_type:");
        stringBuffer.append(this.f55511k);
        stringBuffer.append("\r\nfrom_username:");
        stringBuffer.append(this.f55512l);
        stringBuffer.append("\r\nto_account_type:");
        stringBuffer.append(this.f55513m);
        stringBuffer.append("\r\nto_username:");
        stringBuffer.append(this.f55514n);
        stringBuffer.append("\r\nRedDot:0\r\nTotalNum:");
        stringBuffer.append(this.f55515o);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f55516p);
        stringBuffer.append("\r\nExternInfo:");
        stringBuffer.append(this.f55517q);
        stringBuffer.append("\r\nTime:0\r\nGameType:0\r\nssid:");
        stringBuffer.append(this.f55518r);
        return stringBuffer.toString();
    }

    public GameLifeSessionStruct p(String str) {
        this.f55517q = b("ExternInfo", str, true);
        return this;
    }
}

package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class GroupNoticeInfoStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55554e;

    /* renamed from: f, reason: collision with root package name */
    public long f55555f;

    /* renamed from: g, reason: collision with root package name */
    public long f55556g;

    /* renamed from: i, reason: collision with root package name */
    public long f55558i;

    /* renamed from: d, reason: collision with root package name */
    public String f55553d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55557h = "";

    @Override // ql3.a
    public int g() {
        return 24947;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55553d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55554e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55555f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55556g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55557h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55558i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f55553d);
        stringBuffer.append("\r\nRole:");
        stringBuffer.append(this.f55554e);
        stringBuffer.append("\r\nMemberCount:");
        stringBuffer.append(this.f55555f);
        stringBuffer.append("\r\nNoticeType:");
        stringBuffer.append(this.f55556g);
        stringBuffer.append("\r\nNoticeId:");
        stringBuffer.append(this.f55557h);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f55558i);
        return stringBuffer.toString();
    }
}

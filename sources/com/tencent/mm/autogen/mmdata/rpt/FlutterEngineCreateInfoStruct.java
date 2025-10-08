package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes11.dex */
public final class FlutterEngineCreateInfoStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55312e;

    /* renamed from: f, reason: collision with root package name */
    public long f55313f;

    /* renamed from: g, reason: collision with root package name */
    public long f55314g;

    /* renamed from: h, reason: collision with root package name */
    public long f55315h;

    /* renamed from: i, reason: collision with root package name */
    public long f55316i;

    /* renamed from: k, reason: collision with root package name */
    public long f55318k;

    /* renamed from: l, reason: collision with root package name */
    public long f55319l;

    /* renamed from: m, reason: collision with root package name */
    public long f55320m;

    /* renamed from: n, reason: collision with root package name */
    public long f55321n;

    /* renamed from: o, reason: collision with root package name */
    public long f55322o;

    /* renamed from: d, reason: collision with root package name */
    public String f55311d = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55317j = "";

    @Override // ql3.a
    public int g() {
        return 28393;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55311d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55312e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55313f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55314g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55315h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55316i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55317j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55318k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55319l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55320m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55321n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55322o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EngineId:");
        stringBuffer.append(this.f55311d);
        stringBuffer.append("\r\nIsRootEngine:");
        stringBuffer.append(this.f55312e);
        stringBuffer.append("\r\nCreateCost:");
        stringBuffer.append(this.f55313f);
        stringBuffer.append("\r\nSinceEngineGroupCreate:");
        stringBuffer.append(this.f55314g);
        stringBuffer.append("\r\nAllEngineCount:");
        stringBuffer.append(this.f55315h);
        stringBuffer.append("\r\nLiveEngineCount:");
        stringBuffer.append(this.f55316i);
        stringBuffer.append("\r\nRoute:");
        stringBuffer.append(this.f55317j);
        stringBuffer.append("\r\nSnapshotCost:");
        stringBuffer.append(this.f55318k);
        stringBuffer.append("\r\nSnapshotAttach:");
        stringBuffer.append(this.f55319l);
        stringBuffer.append("\r\nSnapshotTimeout:");
        stringBuffer.append(this.f55320m);
        stringBuffer.append("\r\nDetachCost:");
        stringBuffer.append(this.f55321n);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f55322o);
        return stringBuffer.toString();
    }
}

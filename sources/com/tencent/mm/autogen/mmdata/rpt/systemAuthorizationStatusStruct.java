package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class systemAuthorizationStatusStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60248d;

    /* renamed from: e, reason: collision with root package name */
    public long f60249e;

    /* renamed from: f, reason: collision with root package name */
    public long f60250f;

    /* renamed from: g, reason: collision with root package name */
    public long f60251g;

    /* renamed from: h, reason: collision with root package name */
    public long f60252h;

    /* renamed from: i, reason: collision with root package name */
    public long f60253i;

    /* renamed from: j, reason: collision with root package name */
    public long f60254j;

    /* renamed from: k, reason: collision with root package name */
    public long f60255k;

    /* renamed from: l, reason: collision with root package name */
    public String f60256l = "";

    /* renamed from: m, reason: collision with root package name */
    public long f60257m;

    @Override // ql3.a
    public int g() {
        return 33203;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60248d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60249e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60250f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60251g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60252h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60253i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60254j);
        stringBuffer.append(",");
        stringBuffer.append(this.f60255k);
        stringBuffer.append(",");
        stringBuffer.append(this.f60256l);
        stringBuffer.append(",");
        stringBuffer.append(this.f60257m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("notificationType:");
        stringBuffer.append(this.f60248d);
        stringBuffer.append("\r\nphotoLibraryStatus:");
        stringBuffer.append(this.f60249e);
        stringBuffer.append("\r\ncameraStatus:");
        stringBuffer.append(this.f60250f);
        stringBuffer.append("\r\ncontactsStatus:");
        stringBuffer.append(this.f60251g);
        stringBuffer.append("\r\nmicrophoneStatus:");
        stringBuffer.append(this.f60252h);
        stringBuffer.append("\r\nlocationStatus:");
        stringBuffer.append(this.f60253i);
        stringBuffer.append("\r\nbluetoothStatus:");
        stringBuffer.append(this.f60254j);
        stringBuffer.append("\r\nhealthKitStatus:");
        stringBuffer.append(this.f60255k);
        stringBuffer.append("\r\ncurrentPrivacyFullStatus:");
        stringBuffer.append(this.f60256l);
        stringBuffer.append("\r\nfloatStatus:");
        stringBuffer.append(this.f60257m);
        return stringBuffer.toString();
    }
}

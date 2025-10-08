package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderLivePerformanceDataStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54433d;

    /* renamed from: e, reason: collision with root package name */
    public long f54434e;

    /* renamed from: f, reason: collision with root package name */
    public long f54435f;

    /* renamed from: g, reason: collision with root package name */
    public long f54436g;

    /* renamed from: h, reason: collision with root package name */
    public long f54437h;

    /* renamed from: i, reason: collision with root package name */
    public long f54438i;

    /* renamed from: j, reason: collision with root package name */
    public long f54439j;

    /* renamed from: k, reason: collision with root package name */
    public int f54440k;

    /* renamed from: l, reason: collision with root package name */
    public long f54441l;

    /* renamed from: n, reason: collision with root package name */
    public long f54443n;

    /* renamed from: m, reason: collision with root package name */
    public String f54442m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f54444o = "";

    @Override // ql3.a
    public int g() {
        return 23799;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54433d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54434e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54435f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54436g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54437h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54438i);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54439j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54440k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54441l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54442m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54443n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54444o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sceneType:");
        stringBuffer.append(this.f54433d);
        stringBuffer.append("\r\nactionType:");
        stringBuffer.append(this.f54434e);
        stringBuffer.append("\r\nfirstFrameTime:");
        stringBuffer.append(this.f54435f);
        stringBuffer.append("\r\nstartPlayTime:");
        stringBuffer.append(this.f54436g);
        stringBuffer.append("\r\nconnectTime:");
        stringBuffer.append(this.f54437h);
        stringBuffer.append("\r\nconnectToDecodeTime:");
        stringBuffer.append(this.f54438i);
        stringBuffer.append("\r\ndecodeTime:0\r\nplayTime:");
        stringBuffer.append(this.f54439j);
        stringBuffer.append("\r\nisFirstLivePreload:");
        stringBuffer.append(this.f54440k);
        stringBuffer.append("\r\nstartPlayToFrameTime:");
        stringBuffer.append(this.f54441l);
        stringBuffer.append("\r\nsnn:");
        stringBuffer.append(this.f54442m);
        stringBuffer.append("\r\nliveid:");
        stringBuffer.append(this.f54443n);
        stringBuffer.append("\r\ndata:");
        stringBuffer.append(this.f54444o);
        return stringBuffer.toString();
    }
}

package com.tencent.mm.autogen.mmdata.rpt;

import fl.w;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityFirstRenderStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f59572f;

    /* renamed from: g, reason: collision with root package name */
    public w f59573g;

    /* renamed from: h, reason: collision with root package name */
    public long f59574h;

    /* renamed from: i, reason: collision with root package name */
    public long f59575i;

    /* renamed from: j, reason: collision with root package name */
    public long f59576j;

    /* renamed from: k, reason: collision with root package name */
    public long f59577k;

    /* renamed from: l, reason: collision with root package name */
    public long f59578l;

    /* renamed from: n, reason: collision with root package name */
    public long f59580n;

    /* renamed from: o, reason: collision with root package name */
    public long f59581o;

    /* renamed from: q, reason: collision with root package name */
    public long f59583q;

    /* renamed from: r, reason: collision with root package name */
    public long f59584r;

    /* renamed from: s, reason: collision with root package name */
    public long f59585s;

    /* renamed from: d, reason: collision with root package name */
    public String f59570d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59571e = "";

    /* renamed from: m, reason: collision with root package name */
    public String f59579m = "";

    /* renamed from: p, reason: collision with root package name */
    public String f59582p = "";

    @Override // ql3.a
    public int g() {
        return 18798;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59570d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59571e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59572f);
        stringBuffer.append(",");
        w wVar = this.f59573g;
        stringBuffer.append(wVar != null ? wVar.f230972d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59574h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59575i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59576j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59577k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59578l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59579m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59580n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59581o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59582p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59583q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59584r);
        stringBuffer.append(",");
        stringBuffer.append(this.f59585s);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59570d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59571e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59572f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59573g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59574h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59575i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59576j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59577k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59578l);
        stringBuffer.append("\r\npath:");
        stringBuffer.append(this.f59579m);
        stringBuffer.append("\r\nisPreload:");
        stringBuffer.append(this.f59580n);
        stringBuffer.append("\r\nisPreloadPageFrame:");
        stringBuffer.append(this.f59581o);
        stringBuffer.append("\r\nnetworkType:");
        stringBuffer.append(this.f59582p);
        stringBuffer.append("\r\nisSplitCodeLib:");
        stringBuffer.append(this.f59583q);
        stringBuffer.append("\r\ninitProcess:");
        stringBuffer.append(this.f59584r);
        stringBuffer.append("\r\nisFirstPageRenderingCacheAccepted:");
        stringBuffer.append(this.f59585s);
        return stringBuffer.toString();
    }
}

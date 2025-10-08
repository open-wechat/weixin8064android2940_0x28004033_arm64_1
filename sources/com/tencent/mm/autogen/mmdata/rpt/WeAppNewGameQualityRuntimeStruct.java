package com.tencent.mm.autogen.mmdata.rpt;

import fl.i;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppNewGameQualityRuntimeStruct extends a {
    public long A;
    public long B;
    public long C;

    /* renamed from: e, reason: collision with root package name */
    public long f59384e;

    /* renamed from: f, reason: collision with root package name */
    public i f59385f;

    /* renamed from: h, reason: collision with root package name */
    public long f59387h;

    /* renamed from: j, reason: collision with root package name */
    public long f59389j;

    /* renamed from: l, reason: collision with root package name */
    public long f59391l;

    /* renamed from: m, reason: collision with root package name */
    public long f59392m;

    /* renamed from: n, reason: collision with root package name */
    public long f59393n;

    /* renamed from: o, reason: collision with root package name */
    public long f59394o;

    /* renamed from: p, reason: collision with root package name */
    public long f59395p;

    /* renamed from: q, reason: collision with root package name */
    public long f59396q;

    /* renamed from: r, reason: collision with root package name */
    public long f59397r;

    /* renamed from: s, reason: collision with root package name */
    public long f59398s;

    /* renamed from: t, reason: collision with root package name */
    public long f59399t;

    /* renamed from: u, reason: collision with root package name */
    public long f59400u;

    /* renamed from: v, reason: collision with root package name */
    public long f59401v;

    /* renamed from: w, reason: collision with root package name */
    public long f59402w;

    /* renamed from: x, reason: collision with root package name */
    public long f59403x;

    /* renamed from: y, reason: collision with root package name */
    public long f59404y;

    /* renamed from: z, reason: collision with root package name */
    public long f59405z;

    /* renamed from: d, reason: collision with root package name */
    public String f59383d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f59386g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f59388i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f59390k = "";
    public String D = "";
    public final String E = "";
    public String F = "";

    @Override // ql3.a
    public int g() {
        return 33991;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59383d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59384e);
        stringBuffer.append(",");
        i iVar = this.f59385f;
        stringBuffer.append(iVar != null ? iVar.f230837d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59386g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59387h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59388i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59389j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59390k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59391l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59392m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59393n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59394o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59395p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59396q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59397r);
        stringBuffer.append(",");
        stringBuffer.append(this.f59398s);
        stringBuffer.append(",");
        stringBuffer.append(this.f59399t);
        stringBuffer.append(",");
        stringBuffer.append(this.f59400u);
        stringBuffer.append(",");
        stringBuffer.append(this.f59401v);
        stringBuffer.append(",");
        stringBuffer.append(this.f59402w);
        stringBuffer.append(",");
        stringBuffer.append(this.f59403x);
        stringBuffer.append(",");
        stringBuffer.append(this.f59404y);
        stringBuffer.append(",");
        stringBuffer.append(this.f59405z);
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
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f59383d);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59384e);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59385f);
        stringBuffer.append("\r\nInstanceId:");
        stringBuffer.append(this.f59386g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59387h);
        stringBuffer.append("\r\nNetworkType:");
        stringBuffer.append(this.f59388i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59389j);
        stringBuffer.append("\r\nLibVersion:");
        stringBuffer.append(this.f59390k);
        stringBuffer.append("\r\nRenderMode:");
        stringBuffer.append(this.f59391l);
        stringBuffer.append("\r\nMainCanvasType:");
        stringBuffer.append(this.f59392m);
        stringBuffer.append("\r\nSceneId:");
        stringBuffer.append(this.f59393n);
        stringBuffer.append("\r\nRuntimeDuration:");
        stringBuffer.append(this.f59394o);
        stringBuffer.append("\r\nFps:");
        stringBuffer.append(this.f59395p);
        stringBuffer.append("\r\nFpsEx:");
        stringBuffer.append(this.f59396q);
        stringBuffer.append("\r\nJank:");
        stringBuffer.append(this.f59397r);
        stringBuffer.append("\r\nBigJank:");
        stringBuffer.append(this.f59398s);
        stringBuffer.append("\r\nStutter:");
        stringBuffer.append(this.f59399t);
        stringBuffer.append("\r\nMemory:");
        stringBuffer.append(this.f59400u);
        stringBuffer.append("\r\nMemoryDiff:");
        stringBuffer.append(this.f59401v);
        stringBuffer.append("\r\nAvailableMemory:");
        stringBuffer.append(this.f59402w);
        stringBuffer.append("\r\nGPUMemory:");
        stringBuffer.append(this.f59403x);
        stringBuffer.append("\r\nGPUUtilizationDevice:");
        stringBuffer.append(this.f59404y);
        stringBuffer.append("\r\nCPUUtilization:");
        stringBuffer.append(this.f59405z);
        stringBuffer.append("\r\nCPUUtilizationDevice:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\nBatteryLevel:");
        stringBuffer.append(this.B);
        stringBuffer.append("\r\nBatteryInfo:");
        stringBuffer.append(this.C);
        stringBuffer.append("\r\nExtraInfo:");
        stringBuffer.append(this.D);
        stringBuffer.append("\r\nHostAppId:");
        stringBuffer.append(this.E);
        stringBuffer.append("\r\nRuntimePlatformInfo:");
        stringBuffer.append(this.F);
        return stringBuffer.toString();
    }
}

package com.tencent.mm.plugin.appbrand.report.model;

import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.plugin.appbrand.report.z2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.q07;

/* loaded from: classes8.dex */
public final class k0 {

    /* renamed from: n, reason: collision with root package name */
    public static final k0 f82917n = new k0(true, y.f83026a);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f82918a;

    /* renamed from: b, reason: collision with root package name */
    public final y f82919b;

    /* renamed from: c, reason: collision with root package name */
    public String f82920c;

    /* renamed from: d, reason: collision with root package name */
    public String f82921d;

    /* renamed from: e, reason: collision with root package name */
    public int f82922e;

    /* renamed from: f, reason: collision with root package name */
    public String f82923f;

    /* renamed from: g, reason: collision with root package name */
    public int f82924g;

    /* renamed from: h, reason: collision with root package name */
    public String f82925h;

    /* renamed from: i, reason: collision with root package name */
    public String f82926i;

    /* renamed from: j, reason: collision with root package name */
    public int f82927j;

    /* renamed from: k, reason: collision with root package name */
    public int f82928k;

    /* renamed from: l, reason: collision with root package name */
    public String f82929l;

    /* renamed from: m, reason: collision with root package name */
    public int f82930m;

    public k0(boolean z16, y yVar) {
        this.f82918a = z16;
        this.f82919b = yVar;
    }

    public void a(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        w wVar;
        this.f82926i = bVar.f1();
        y yVar = this.f82919b;
        v vVarO = yVar.o(bVar);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        this.f82929l = (vVarO == null || (wVar = vVarO.f83022d) == null) ? null : wVar.f83023a;
        this.f82930m = yVar.c(this.f82926i) ? 1 : 0;
        if (this.f82918a) {
            return;
        }
        String strSubstring = this.f82926i;
        boolean z16 = x8.f182599a;
        if ((strSubstring == null ? "" : strSubstring).length() > 1024) {
            strSubstring = strSubstring.substring(0, 1024);
        }
        this.f82926i = strSubstring;
        String strSubstring2 = this.f82929l;
        if ((strSubstring2 == null ? "" : strSubstring2).length() > 1024) {
            strSubstring2 = strSubstring2.substring(0, 1024);
        }
        this.f82929l = strSubstring2;
        q07 q07Var = new q07();
        q07Var.f407876d = 1;
        q07Var.f407877e = this.f82920c;
        q07Var.f407878f = this.f82926i;
        q07Var.f407879g = 0;
        q07Var.f407880h = (int) x8.i1();
        q07Var.f407881i = 1;
        q07Var.f407882m = "";
        q07Var.f407883n = this.f82928k;
        q07Var.f407884o = this.f82921d;
        q07Var.f407885p = n2.b(a3.f181960a);
        q07Var.f407886q = this.f82922e;
        q07Var.f407887r = this.f82927j;
        q07Var.f407888s = this.f82923f;
        q07Var.f407889t = this.f82929l;
        q07Var.f407890u = this.f82924g;
        q07Var.f407891v = this.f82925h;
        q07Var.f407892w = this.f82930m;
        ((com.tencent.mm.plugin.appbrand.report.a3) z2.f83342a.invoke()).a(q07Var);
        m2.j("MicroMsg.AppBrand.Report.kv_14004", "report " + toString(), null);
    }

    public String toString() {
        return "kv_14004{appId='" + this.f82920c + "', sessionId='" + this.f82921d + "', scene=" + this.f82922e + ", sceneNote='" + this.f82923f + "', preScene=" + this.f82924g + ", preSceneNote='" + this.f82925h + "', pagePath='" + this.f82926i + "', usedState=" + this.f82927j + ", appState=" + this.f82928k + ", referPagePath='" + this.f82929l + "', isEntrance=" + this.f82930m + '}';
    }
}

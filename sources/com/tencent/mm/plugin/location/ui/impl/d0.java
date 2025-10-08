package com.tencent.mm.plugin.location.ui.impl;

import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.lr4;

/* loaded from: classes10.dex */
public class d0 {

    /* renamed from: a */
    public String f136104a;

    /* renamed from: b */
    public String f136105b;

    /* renamed from: c */
    public double f136106c;

    /* renamed from: d */
    public double f136107d;

    /* renamed from: e */
    public final String f136108e;

    /* renamed from: f */
    public String f136109f;

    /* renamed from: g */
    public String f136110g;

    /* renamed from: h */
    public String f136111h;

    /* renamed from: i */
    public String f136112i;

    /* renamed from: j */
    public Addr f136113j;

    /* renamed from: k */
    public final String f136114k;

    /* renamed from: l */
    public String f136115l;

    /* renamed from: m */
    public int f136116m;

    /* renamed from: n */
    public String f136117n;

    /* renamed from: o */
    public String f136118o;

    /* renamed from: p */
    public String f136119p;

    /* renamed from: q */
    public int f136120q = -1;

    public d0() {
    }

    public boolean a(Addr addr) {
        this.f136113j = addr;
        if (!x8.K0(addr.f66773d)) {
            this.f136104a = addr.f66773d;
        }
        if (!x8.K0(addr.f66778i)) {
            this.f136105b = addr.f66778i;
        }
        if (!x8.K0(addr.f66779m)) {
            this.f136105b += addr.f66779m;
        }
        if (!x8.K0(addr.f66780n)) {
            this.f136105b += addr.f66780n;
        }
        if (!x8.K0(addr.f66781o)) {
            this.f136105b += addr.f66781o;
        }
        this.f136107d = addr.f66786t;
        this.f136106c = addr.f66787u;
        this.f136109f = addr.f66775f;
        this.f136110g = addr.f66776g;
        this.f136111h = addr.f66778i;
        this.f136112i = addr.f66781o;
        this.f136115l = addr.f66785s;
        if (x8.K0(this.f136104a) && x8.K0(this.f136105b)) {
            return false;
        }
        this.f136117n = addr.f66790x;
        return true;
    }

    public d0(lr4 lr4Var, String str) {
        this.f136104a = lr4Var.f404340d;
        this.f136105b = lr4Var.f404341e;
        this.f136106c = lr4Var.f404342f;
        this.f136107d = lr4Var.f404343g;
        this.f136108e = lr4Var.f404344h;
        this.f136109f = lr4Var.f404347n;
        this.f136110g = lr4Var.f404348o;
        this.f136111h = lr4Var.f404349p;
        this.f136112i = lr4Var.f404351r;
        this.f136114k = str;
        this.f136118o = (x8.K0(lr4Var.f404353t) || lr4Var.f404353t.equals("0")) ? null : lr4Var.f404353t;
        this.f136119p = lr4Var.f404354u;
        Addr addr = new Addr();
        this.f136113j = addr;
        addr.f66773d = this.f136105b;
        String str2 = this.f136110g;
        addr.f66776g = str2;
        addr.f66777h = str2;
        addr.f66778i = this.f136111h;
        addr.f66780n = this.f136112i;
        addr.f66784r = this.f136104a;
        addr.f66775f = this.f136109f;
        addr.f66787u = (float) lr4Var.f404342f;
        addr.f66786t = (float) lr4Var.f404343g;
        this.f136116m = 0;
    }
}

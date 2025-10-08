package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.wallet_core.model.c1;
import java.util.ArrayList;
import java.util.List;
import wq4.no3;
import wq4.oo3;

/* loaded from: classes10.dex */
public class e {

    /* renamed from: c */
    public oo3 f171117c;

    /* renamed from: d */
    public no3 f171118d;

    /* renamed from: m */
    public int f171127m;

    /* renamed from: o */
    public String f171129o;

    /* renamed from: p */
    public String f171130p;

    /* renamed from: q */
    public String f171131q;

    /* renamed from: r */
    public int f171132r;

    /* renamed from: s */
    public int f171133s;

    /* renamed from: a */
    public final ArrayList f171115a = new ArrayList();

    /* renamed from: b */
    public final ArrayList f171116b = new ArrayList();

    /* renamed from: e */
    public int f171119e = 1;

    /* renamed from: f */
    public String f171120f = null;

    /* renamed from: g */
    public int f171121g = 0;

    /* renamed from: h */
    public String f171122h = null;

    /* renamed from: i */
    public String f171123i = null;

    /* renamed from: j */
    public String f171124j = null;

    /* renamed from: k */
    public final List f171125k = new ArrayList();

    /* renamed from: l */
    public String f171126l = null;

    /* renamed from: n */
    public boolean f171128n = false;

    public n1 a(dg4.e eVar, boolean z16) {
        int i16 = z16 ? 2 : 1;
        if (!this.f171128n) {
            return new c1(eVar.f211211c, i16, this.f171127m, this.f171119e, eVar.f211212d, eVar.f211214f, eVar.f211215g, eVar.f211216h, eVar.f211217i);
        }
        int i17 = this.f171127m;
        if (!(i17 == 2)) {
            no3 no3Var = this.f171118d;
            no3Var.f405862m = eVar.f211215g;
            no3Var.f405859g = eVar.f211212d;
            no3Var.f405857e = eVar.f211217i;
            no3Var.f405858f = eVar.f211216h;
            no3Var.f405856d = eVar.f211211c;
            no3Var.f405861i = eVar.f211214f;
        }
        return new eg4.q(i17, i16, eVar.f211211c, this.f171117c, this.f171118d);
    }
}

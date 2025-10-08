package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.utils.k2;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class k0 {

    /* renamed from: d */
    public static int f78118d;

    /* renamed from: a */
    public final List f78119a = new LinkedList();

    /* renamed from: b */
    public final k2 f78120b;

    /* renamed from: c */
    public final Runnable f78121c;

    public k0(h0 h0Var) {
        int iQ5 = f0.f78099e.q5();
        f78118d = iQ5;
        this.f78121c = new h0(this);
        this.f78120b = new k2(iQ5, new i0(this));
    }

    public boolean a(m5 m5Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        boolean zIsEmpty;
        f0 f0Var = f0.f78099e;
        if (f0Var.C2()) {
            if (m5Var == null || lVar == null || !f0Var.X4(lVar, m5Var)) {
                return false;
            }
            m5Var.k();
            m5Var.m();
            return true;
        }
        if (m5Var == null || lVar == null || !f0Var.X4(lVar, m5Var)) {
            return false;
        }
        synchronized (this.f78119a) {
            zIsEmpty = this.f78119a.isEmpty();
            if (this.f78119a.isEmpty()) {
                ((LinkedList) this.f78119a).add(m5Var);
            } else if (((m5) ((LinkedList) this.f78119a).get(0)).equals(m5Var)) {
                ((LinkedList) this.f78119a).add(0, m5Var);
                ((LinkedList) this.f78119a).remove(1);
            } else {
                ((LinkedList) this.f78119a).remove(m5Var);
                ((LinkedList) this.f78119a).add(m5Var);
            }
        }
        if (!zIsEmpty || this.f78120b.a(new Object[0])) {
            return true;
        }
        m5Var.k();
        zc1.k0.a().b(this.f78121c, f78118d);
        return true;
    }
}

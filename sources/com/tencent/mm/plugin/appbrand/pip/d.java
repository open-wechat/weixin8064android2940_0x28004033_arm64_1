package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f82343a;

    /* renamed from: b, reason: collision with root package name */
    public final p5 f82344b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f82345c;

    /* renamed from: d, reason: collision with root package name */
    public l61.m f82346d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f82347e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f82348f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f82349g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f82350h;

    /* renamed from: i, reason: collision with root package name */
    public final Map f82351i;

    public d(p5 p5Var) {
        String str = "MicroMsg.AppBrand.AppBrandPageScopedPipInfo#" + hashCode();
        this.f82343a = str;
        this.f82346d = null;
        this.f82347e = new boolean[0];
        this.f82348f = new LinkedList();
        this.f82349g = new LinkedList();
        this.f82350h = new LinkedList();
        this.f82351i = new ConcurrentHashMap();
        this.f82344b = p5Var;
        this.f82345c = p5Var.R;
        m2.j(str, "mIsCurPageForeground: " + this.f82345c, null);
        p5Var.A(new a(this));
        p5Var.x(new b(this));
    }

    public void a(l61.n nVar, String str) {
        m2.j(this.f82343a, "addPipRelatedKey, type: %s, key: %s", nVar, str);
        synchronized (this.f82347e) {
            int iOrdinal = nVar.ordinal();
            if (iOrdinal == 0) {
                this.f82348f.remove(str);
                this.f82348f.addFirst(str);
            } else if (iOrdinal == 1) {
                this.f82349g.remove(str);
                this.f82349g.addFirst(str);
            } else if (iOrdinal == 2) {
                this.f82350h.remove(str);
                this.f82350h.addFirst(str);
            }
        }
    }

    public String b() {
        synchronized (this.f82347e) {
            if (!this.f82349g.isEmpty()) {
                return (String) this.f82349g.getFirst();
            }
            if (!this.f82350h.isEmpty()) {
                return (String) this.f82350h.getFirst();
            }
            if (this.f82348f.isEmpty()) {
                return null;
            }
            return (String) this.f82348f.getFirst();
        }
    }

    public void c(l61.n nVar, String str) {
        m2.j(this.f82343a, "removePipRelatedKey, type: %s, key: %s", nVar, str);
        synchronized (this.f82347e) {
            int iOrdinal = nVar.ordinal();
            if (iOrdinal == 0) {
                this.f82348f.remove(str);
            } else if (iOrdinal == 1) {
                this.f82349g.remove(str);
            } else if (iOrdinal == 2) {
                this.f82350h.remove(str);
            }
        }
    }
}

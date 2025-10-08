package nt0;

import android.content.Context;

/* loaded from: classes4.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public eo.e f314252a;

    /* renamed from: c, reason: collision with root package name */
    public eo.c f314254c;

    /* renamed from: d, reason: collision with root package name */
    public g f314255d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f314256e = false;

    /* renamed from: b, reason: collision with root package name */
    public final Context f314253b = com.tencent.mm.sdk.platformtools.a3.f181960a;

    public boolean a() {
        return b(false);
    }

    public boolean b(boolean z16) {
        eo.e eVar = this.f314252a;
        boolean zA = eVar != null ? eVar.a() : false;
        this.f314256e = false;
        if (z16) {
            this.f314252a = null;
            this.f314254c = null;
            this.f314255d = null;
        }
        return zA;
    }

    public boolean c(g gVar) {
        this.f314255d = gVar;
        h hVar = new h(this, null);
        if (this.f314252a == null) {
            this.f314252a = new eo.e(this.f314253b);
        }
        if (this.f314254c != hVar) {
            this.f314254c = hVar;
        }
        eo.e eVar = this.f314252a;
        eo.c cVar = this.f314254c;
        eo.d dVar = eVar.f222288b;
        if (dVar != null) {
            ((eo.g) dVar).f222309c = cVar;
        }
        if (eVar == null || this.f314256e) {
            return false;
        }
        eVar.b();
        this.f314256e = true;
        return true;
    }
}

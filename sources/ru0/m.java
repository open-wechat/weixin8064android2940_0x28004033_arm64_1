package ru0;

import android.os.Bundle;

/* loaded from: classes11.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f349590d;

    /* renamed from: e */
    public final /* synthetic */ double f349591e;

    /* renamed from: f */
    public final /* synthetic */ double f349592f;

    /* renamed from: g */
    public final /* synthetic */ int f349593g;

    /* renamed from: h */
    public final /* synthetic */ double f349594h;

    /* renamed from: i */
    public final /* synthetic */ double f349595i;

    /* renamed from: m */
    public final /* synthetic */ double f349596m;

    /* renamed from: n */
    public final /* synthetic */ n f349597n;

    public m(n nVar, boolean z16, double d16, double d17, int i16, double d18, double d19, double d26) {
        this.f349597n = nVar;
        this.f349590d = z16;
        this.f349591e = d16;
        this.f349592f = d17;
        this.f349593g = i16;
        this.f349594h = d18;
        this.f349595i = d19;
        this.f349596m = d26;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle bundle = new Bundle();
        n nVar = this.f349597n;
        bundle.putString("indoor_building_floor", nVar.f349598b.f349621r);
        bundle.putString("indoor_building_id", nVar.f349598b.f349620q);
        bundle.putInt("indoor_building_type", nVar.f349598b.f349622s);
        p.c(nVar.f349598b, this.f349590d, this.f349591e, this.f349592f, this.f349593g, this.f349594h, this.f349595i, this.f349596m, bundle);
    }
}

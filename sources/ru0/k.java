package ru0;

import android.os.Bundle;

/* loaded from: classes11.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f349581d;

    /* renamed from: e */
    public final /* synthetic */ double f349582e;

    /* renamed from: f */
    public final /* synthetic */ double f349583f;

    /* renamed from: g */
    public final /* synthetic */ int f349584g;

    /* renamed from: h */
    public final /* synthetic */ double f349585h;

    /* renamed from: i */
    public final /* synthetic */ double f349586i;

    /* renamed from: m */
    public final /* synthetic */ double f349587m;

    /* renamed from: n */
    public final /* synthetic */ l f349588n;

    public k(l lVar, boolean z16, double d16, double d17, int i16, double d18, double d19, double d26) {
        this.f349588n = lVar;
        this.f349581d = z16;
        this.f349582e = d16;
        this.f349583f = d17;
        this.f349584g = i16;
        this.f349585h = d18;
        this.f349586i = d19;
        this.f349587m = d26;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle bundle = new Bundle();
        l lVar = this.f349588n;
        bundle.putString("indoor_building_floor", lVar.f349589b.f349621r);
        bundle.putString("indoor_building_id", lVar.f349589b.f349620q);
        bundle.putInt("indoor_building_type", lVar.f349589b.f349622s);
        p.c(lVar.f349589b, this.f349581d, this.f349582e, this.f349583f, this.f349584g, this.f349585h, this.f349586i, this.f349587m, bundle);
    }
}

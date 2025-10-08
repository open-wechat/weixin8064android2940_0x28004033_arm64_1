package com.tencent.mm.xwebutil;

import android.location.Location;

/* loaded from: classes11.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f201477d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f201478e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f201479f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f201480g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f201481h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o0 f201482i;

    public m0(o0 o0Var, double d16, double d17, double d18, double d19, double d26) {
        this.f201482i = o0Var;
        this.f201477d = d16;
        this.f201478e = d17;
        this.f201479f = d18;
        this.f201480g = d19;
        this.f201481h = d26;
    }

    @Override // java.lang.Runnable
    public void run() {
        Location location = new Location("xweb");
        location.setLatitude(this.f201477d);
        location.setLongitude(this.f201478e);
        location.setAccuracy((float) this.f201479f);
        location.setAltitude(this.f201480g);
        location.setSpeed((float) this.f201481h);
        location.setTime(System.currentTimeMillis());
        this.f201482i.f201486b.getClass();
        zf5.j.d(80030, new Object[]{location});
    }
}

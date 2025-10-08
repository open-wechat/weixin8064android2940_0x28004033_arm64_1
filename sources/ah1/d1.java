package ah1;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3337d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3338e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3339f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3340g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3341h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3342i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t1 f3343m;

    public d1(String str, long j16, long j17, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, t1 t1Var) {
        this.f3337d = str;
        this.f3338e = j16;
        this.f3339f = j17;
        this.f3340g = arrayList;
        this.f3341h = arrayList2;
        this.f3342i = arrayList3;
        this.f3343m = t1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v55.i1.a("filterRestoreMediaAsync " + this.f3337d, new c1(this.f3338e, this.f3337d, this.f3339f, this.f3340g, this.f3341h, this.f3342i, this.f3343m));
    }
}

package ld2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.plugin.on;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import qb2.nc;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f297739a;

    /* renamed from: b, reason: collision with root package name */
    public final int f297740b;

    /* renamed from: c, reason: collision with root package name */
    public final long f297741c;

    /* renamed from: d, reason: collision with root package name */
    public final long f297742d;

    /* renamed from: e, reason: collision with root package name */
    public volatile j f297743e;

    /* renamed from: f, reason: collision with root package name */
    public volatile qb2.g f297744f;

    /* renamed from: g, reason: collision with root package name */
    public volatile int f297745g;

    /* renamed from: h, reason: collision with root package name */
    public volatile int f297746h;

    /* renamed from: i, reason: collision with root package name */
    public volatile long f297747i;

    /* renamed from: j, reason: collision with root package name */
    public volatile boolean f297748j;

    /* renamed from: k, reason: collision with root package name */
    public volatile boolean f297749k;

    /* renamed from: l, reason: collision with root package name */
    public i f297750l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f297751m;

    /* renamed from: n, reason: collision with root package name */
    public volatile View f297752n;

    /* renamed from: o, reason: collision with root package name */
    public final k2 f297753o;

    /* renamed from: p, reason: collision with root package name */
    public final View.OnTouchListener f297754p;

    /* renamed from: q, reason: collision with root package name */
    public final k f297755q;

    /* renamed from: r, reason: collision with root package name */
    public final e4 f297756r;

    /* renamed from: s, reason: collision with root package name */
    public final e4 f297757s;

    public p() {
        int i16 = nc.K;
        this.f297739a = i16 <= 0 ? 5 : i16;
        int i17 = nc.L;
        this.f297740b = i17 <= 0 ? 1000 : i17;
        this.f297741c = 500L;
        this.f297742d = 100L;
        this.f297743e = j.f297680d;
        this.f297744f = new qb2.g(0L);
        this.f297748j = true;
        this.f297751m = true;
        this.f297753o = new k2();
        this.f297754p = new o(this);
        this.f297755q = new k(this);
        this.f297756r = new e4("ContinuousClickManager::Timer", (d4) new n(this), true);
        this.f297757s = new e4("ContinuousClickManager::longClickTimer", (d4) new m(this), true);
    }

    public static final /* synthetic */ String a(p pVar) {
        pVar.getClass();
        return "Finder.ContinuousClickManager";
    }

    public final void b() {
        ah0.v.B(this.f297755q);
        e4 e4Var = this.f297757s;
        e4Var.d();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ContinuousClickManager", "cancelLongClickState: longClickTimer.stopped = " + e4Var.e(), null);
    }

    public final void c() {
        int i16 = this.f297745g - this.f297746h;
        if (i16 >= this.f297739a) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ContinuousClickManager", "checkComboBatchSize: clickCnt = " + this.f297745g + ", lastClickCnt = " + this.f297746h, null);
            this.f297746h = this.f297745g;
            i iVar = this.f297750l;
            if (iVar != null) {
                i.b(iVar, this.f297752n, this.f297745g, i16, this.f297743e, this.f297744f, false, false, 96, null);
            }
            k2 k2Var = this.f297753o;
            k2Var.a("checkComboBatchSize", i16, k2Var.b(true));
            if (this.f297756r.e()) {
                return;
            }
            this.f297756r.d();
            e4 e4Var = this.f297756r;
            long j16 = this.f297740b;
            e4Var.c(j16, j16);
        }
    }

    public final void d(View view) {
        LiveMutableData liveMutableData;
        if (this.f297752n == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ContinuousClickManager", "unRegisterView view null", null);
            return;
        }
        if (!kotlin.jvm.internal.o.b(this.f297752n, view)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ContinuousClickManager", "unRegisterView view not eqauls", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ContinuousClickManager", "unRegisterView view: " + view, null);
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null && (liveMutableData = ((h62.t) eVar.a(h62.t.class)).f259308p) != null) {
            View view2 = this.f297752n;
            liveMutableData.postValue(Integer.valueOf(view2 != null ? view2.hashCode() : 0));
        }
        View view3 = this.f297752n;
        if (view3 != null) {
            view3.setOnTouchListener(null);
        }
        this.f297752n = null;
        this.f297756r.d();
        b();
        int i16 = this.f297745g - this.f297746h;
        if (i16 > 0) {
            i iVar = this.f297750l;
            if (iVar != null) {
                ((on) iVar).c(this.f297752n, this.f297745g, i16, this.f297743e, this.f297744f, true, this.f297749k);
            }
            k2 k2Var = this.f297753o;
            k2Var.a("unRegisterView", i16, k2Var.b(false));
        }
        this.f297749k = false;
        this.f297750l = null;
        e(j.f297680d);
        this.f297748j = true;
    }

    public final void e(j jVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ContinuousClickManager", "updateState: newState = " + jVar, null);
        this.f297743e = jVar;
        int iOrdinal = jVar.ordinal();
        if (iOrdinal == 0) {
            this.f297745g = 0;
            this.f297746h = 0;
            k2 k2Var = this.f297753o;
            synchronized (k2Var.f297696a) {
                k2Var.f297696a.clear();
            }
            this.f297744f = new qb2.g(0L);
            return;
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            this.f297745g++;
            this.f297753o.c(this.f297744f, 1);
            int i16 = this.f297745g - this.f297746h;
            i iVar = this.f297750l;
            if (iVar != null) {
                i.a(iVar, this.f297752n, this.f297745g, jVar, this.f297744f, i16, false, 32, null);
            }
            this.f297753o.a(String.valueOf(jVar), i16, this.f297753o.b(false));
            c();
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        this.f297745g++;
        this.f297753o.c(this.f297744f, 1);
        int i17 = this.f297745g - this.f297746h;
        i iVar2 = this.f297750l;
        if (iVar2 != null) {
            i.a(iVar2, this.f297752n, this.f297745g, jVar, this.f297744f, i17, false, 32, null);
        }
        this.f297753o.a(String.valueOf(jVar), i17, this.f297753o.b(false));
        c();
    }
}

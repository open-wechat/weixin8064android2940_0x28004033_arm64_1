package com.tencent.mm.plugin.appbrand.jsapi.storage;

import com.tencent.mm.plugin.appbrand.appstorage.x1;
import h21.o0;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes8.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f78522d;

    /* renamed from: e */
    public final /* synthetic */ int f78523e;

    /* renamed from: f */
    public final /* synthetic */ String f78524f;

    /* renamed from: g */
    public final /* synthetic */ int f78525g;

    /* renamed from: h */
    public final /* synthetic */ int f78526h;

    /* renamed from: i */
    public final /* synthetic */ long f78527i;

    /* renamed from: m */
    public final /* synthetic */ o0 f78528m;

    /* renamed from: n */
    public final /* synthetic */ s f78529n;

    public q(s sVar, WeakReference weakReference, int i16, String str, int i17, int i18, long j16, o0 o0Var) {
        this.f78529n = sVar;
        this.f78522d = weakReference;
        this.f78523e = i16;
        this.f78524f = str;
        this.f78525g = i17;
        this.f78526h = i18;
        this.f78527i = j16;
        this.f78528m = o0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) this.f78522d.get();
        if (lVar == null) {
            return;
        }
        vd.a aVar = (vd.a) uc.f.a(vd.a.class);
        s sVar = this.f78529n;
        Object[] objArrP = ((com.tencent.mm.plugin.appbrand.luggage.customize.b) aVar).b(sVar.D(lVar), this.f78523e, this.f78524f).p(this.f78525g, sVar.D(lVar));
        List list = (List) objArrP[0];
        int iCeil = (int) Math.ceil(((Integer) objArrP[1]).doubleValue() / 1000.0d);
        s.C(this.f78529n, list, iCeil, (int) Math.ceil(((Integer) objArrP[2]).doubleValue() / 1000.0d), lVar, this.f78526h);
        int i16 = iCeil * 1000;
        o0 o0Var = this.f78528m;
        sVar.getClass();
        x1.a(2, 3, i16, list != null ? list.size() : 0, System.currentTimeMillis() - this.f78527i, o0Var);
    }
}

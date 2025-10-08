package com.tencent.mm.plugin.appbrand.service;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class v extends bd.c {

    /* renamed from: f */
    public final /* synthetic */ Context f83633f;

    /* renamed from: g */
    public final /* synthetic */ j f83634g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(j jVar, Context context, com.tencent.mm.plugin.appbrand.jsruntime.t tVar, Context context2) {
        super(context, tVar);
        this.f83634g = jVar;
        this.f83633f = context2;
    }

    @Override // bd.c, bd.g
    public void c(com.tencent.magicbrush.a aVar) {
        super.c(aVar);
        float fI = d31.i.f207716c.i(this.f83633f);
        ki5.v[] vVarArr = com.tencent.magicbrush.b0.G;
        aVar.f30046m.b(aVar, vVarArr[6], Float.valueOf(fI));
        aVar.f30051r.b(aVar, vVarArr[9], Boolean.valueOf(((Boolean) d31.n.f207728c.e()).booleanValue()));
        if ((this.f14189b instanceof com.tencent.mm.plugin.appbrand.jsruntime.o0) && ((Boolean) d31.s.f207733c.e()).booleanValue()) {
            aVar.e(ng.b.NativeLocker);
        }
        aVar.f30042i = new t(this);
        j jVar = this.f83634g;
        aVar.f(jVar.N().f28912a.getNativeHandle());
        aVar.f30057x.b(aVar, vVarArr[15], Boolean.valueOf(((Integer) d31.d.f207711c.e()).intValue() != 0));
        String strA = com.tencent.mm.plugin.appbrand.jsruntime.l1.a();
        if (!TextUtils.isEmpty(strA)) {
            strA = w6.i(strA, true);
        }
        aVar.g(strA);
        aVar.f30040g = new u(this, new WeakReference((c0) jVar.F()));
        int i16 = MBRuntime.f30016i;
    }

    @Override // bd.g
    public void d(MagicBrush magicBrush, long j16) {
        com.tencent.mm.plugin.appbrand.report.quality.h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
        j jVar = this.f83634g;
        hVar.i(((c0) jVar.F()).a0(), ((c0) jVar.F()).getAppId(), j16);
    }
}

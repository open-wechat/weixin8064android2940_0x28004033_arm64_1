package b31;

import android.content.Context;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.b0;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsruntime.l1;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import iw1.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import ki5.v;

/* loaded from: classes8.dex */
public final class j extends bd.b {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f11512g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(a aVar, Context context, com.tencent.mm.plugin.appbrand.jsruntime.t tVar, boolean z16) {
        super(context, tVar, z16);
        this.f11512g = aVar;
    }

    @Override // bd.g
    public void b(AppBrandRuntime appBrandRuntime) {
        boolean z16;
        super.b(appBrandRuntime);
        a aVar = this.f11512g;
        QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(((c0) aVar.F()).getAppId(), true);
        if (qualitySessionRuntimeB == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.report.quality.r rVar = qualitySessionRuntimeB.f83062z;
        synchronized (rVar) {
            z16 = rVar.f83213h != null;
        }
        if (z16) {
            fg.h hVar = aVar.y().f30024h;
            synchronized (hVar.f228814a) {
                if (hVar.f228814a.f30017a != 0) {
                    MBRuntime mBRuntime = hVar.f228814a;
                    mBRuntime.nativeSetEnableInspectFpsVariance(mBRuntime.f30017a, true);
                }
            }
        }
    }

    @Override // bd.b, bd.g
    public void c(com.tencent.magicbrush.a aVar) {
        super.c(aVar);
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_magicbrush_allow_antialias, false);
        v[] vVarArr = b0.G;
        aVar.f30044k.b(aVar, vVarArr[4], Boolean.valueOf(zNa));
        d31.i iVar = d31.i.f207716c;
        a aVar2 = this.f11512g;
        aVar.f30046m.b(aVar, vVarArr[6], Float.valueOf(iVar.i(((c0) aVar2.F()).getF139119d())));
        boolean zBooleanValue = ((Boolean) d31.r.f207732c.e()).booleanValue();
        if (aVar2.O0() && ((Boolean) d31.s.f207733c.e()).booleanValue()) {
            aVar.e(ng.b.NativeLocker);
        } else if (!zBooleanValue) {
            aVar.e(ng.b.EglSurfaceSwapLocker);
        } else if (aVar2.O0()) {
            aVar.e(ng.b.ChoreographerInMainThread);
        } else {
            aVar.e(ng.b.ChoreographerInJsThread);
        }
        if (((Boolean) d31.o.f207729c.e()).booleanValue()) {
            aVar.f30042i = new o31.e(aVar2);
        } else {
            aVar.f30042i = new o31.i(aVar2);
        }
        m2.j("MicroMsg.AppBrandGameServiceLogicImpWC", "hy: use animation handler: %s", aVar.a().toString());
        aVar.f30051r.b(aVar, vVarArr[9], Boolean.valueOf(((Boolean) d31.n.f207728c.e()).booleanValue()));
        aVar.f30052s.b(aVar, vVarArr[10], Boolean.valueOf(((Integer) d31.c.f207710c.e()).intValue() != 0));
        aVar.f(aVar2.N().f28912a.getNativeHandle());
        aVar.f30055v.b(aVar, vVarArr[13], Boolean.valueOf(((Integer) d31.a.f207708c.e()).intValue() != 0));
        aVar.f30057x.b(aVar, vVarArr[15], Boolean.valueOf(((Integer) d31.d.f207711c.e()).intValue() != 0));
        aVar.C.b(aVar, vVarArr[20], Integer.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_parallel_shader_compile_android, 0)));
        aVar.D.b(aVar, vVarArr[22], Boolean.valueOf(((Integer) d31.b.f207709c.e()).intValue() != 0));
        aVar.E.b(aVar, vVarArr[23], Boolean.valueOf(((Integer) d31.e.f207712c.e()).intValue() != 0));
        String strA = l1.a();
        if (!TextUtils.isEmpty(strA)) {
            strA = w6.i(strA, true);
        }
        aVar.g(strA);
        aVar.f30040g = new i(this, new WeakReference((c0) aVar2.F()));
        int i16 = MBRuntime.f30016i;
    }

    @Override // bd.g
    public void d(MagicBrush magicBrush, long j16) {
        com.tencent.mm.plugin.appbrand.report.quality.h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
        a aVar = this.f11512g;
        hVar.i(((c0) aVar.F()).a0(), ((c0) aVar.F()).getAppId(), j16);
    }
}

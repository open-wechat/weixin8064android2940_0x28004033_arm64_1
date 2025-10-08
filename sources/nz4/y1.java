package nz4;

import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.appbrand.service.m4;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class y1 implements ra1.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final MaterialModel f315784a;

    /* renamed from: b, reason: collision with root package name */
    public final m4 f315785b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f315786c;

    public y1(b2 ui6, MaterialModel materialModel, m4 openMaterialService) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(materialModel, "materialModel");
        kotlin.jvm.internal.o.g(openMaterialService, "openMaterialService");
        this.f315784a = materialModel;
        this.f315785b = openMaterialService;
        this.f315786c = new WeakReference(ui6);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    @Override // ra1.a1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(boolean r10, com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection r11) {
        /*
            r9 = this;
            java.lang.String r0 = "openMaterialCollection"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.ref.WeakReference r0 = r9.f315786c
            java.lang.Object r0 = r0.get()
            nz4.b2 r0 = (nz4.b2) r0
            r1 = 0
            java.lang.String r2 = "MicroMsg.File.LoadOpenMaterialsUIC"
            if (r0 != 0) goto L19
            java.lang.String r10 = "loadOpenMaterials#onMyOpenMaterialsGot, ui is null"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r1)
            return
        L19:
            if (r10 != 0) goto L21
            java.lang.String r10 = "loadOpenMaterials#onMyOpenMaterialsGot, fail"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r1)
            return
        L21:
            com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel r10 = r9.f315784a
            java.lang.String r10 = r10.f81229f
            r0.f315638d = r10
            r0.f315639e = r11
            jy4.e r10 = r0.I3()
            if (r10 == 0) goto L35
            boolean r10 = r10.F
            r3 = 1
            if (r10 != r3) goto L35
            goto L36
        L35:
            r3 = 0
        L36:
            if (r3 != 0) goto L3e
            java.lang.String r10 = "loadOpenMaterials#onMyOpenMaterialsGot, download not finish"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r1)
            return
        L3e:
            com.tencent.mm.plugin.appbrand.service.m4 r10 = r9.f315785b
            r10.getClass()
            ra1.a r3 = ra1.n.f343766o
            boolean r10 = r3.a(r11)
            if (r10 != 0) goto L51
            java.lang.String r10 = "loadOpenMaterials#onMyOpenMaterialsGot, can not create"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r1)
            return
        L51:
            ra1.v0 r10 = r0.f315640f
            if (r10 == 0) goto L58
            r10.dead()
        L58:
            ta1.g r10 = ta1.g.ATTACH
            r10.toString()
            ra1.n.f343767p = r10
            android.app.Activity r4 = r0.getContext()
            r5 = 0
            r7 = 0
            r8 = 0
            r6 = r11
            ra1.v0 r10 = r3.b(r4, r5, r6, r7, r8)
            r0.f315640f = r10
            androidx.appcompat.app.AppCompatActivity r10 = r0.getActivity()
            java.lang.String r11 = "activity"
            kotlin.jvm.internal.o.g(r10, r11)
            d05.z r11 = d05.z.f207384a
            d05.v r10 = r11.a(r10)
            java.lang.Class<nz4.v> r11 = nz4.v.class
            androidx.lifecycle.c1 r10 = r10.a(r11)
            nz4.v r10 = (nz4.v) r10
            r10.getClass()
            java.lang.String r10 = "loadOpenMaterials#onMyOpenMaterialsGot, bottomSheet is null"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.y1.a(boolean, com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection):void");
    }
}

package sa1;

import com.tencent.mm.plugin.appbrand.app.k0;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import ph5.n0;
import wq4.d93;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f354216a = new b();

    public final String a(List materialModelList) {
        kotlin.jvm.internal.o.g(materialModelList, "materialModelList");
        t0.d dVar = new t0.d(0);
        Iterator it = materialModelList.iterator();
        while (it.hasNext()) {
            MaterialModel materialModel = (MaterialModel) it.next();
            String mimeType = materialModel.f81227d;
            kotlin.jvm.internal.o.f(mimeType, "mimeType");
            if ((mimeType.length() > 0) && !dVar.contains(materialModel.f81227d) && !kotlin.jvm.internal.o.b(materialModel.f81227d, "unsupported")) {
                dVar.add(materialModel.f81227d);
            }
        }
        return n0.e0(n0.B0(dVar), "#", null, null, 0, null, null, 62, null);
    }

    public final h65.b b(MaterialModel materialModel) {
        kotlin.jvm.internal.o.g(materialModel, "materialModel");
        String materialExtension = materialModel.f81228e;
        kotlin.jvm.internal.o.f(materialExtension, "materialExtension");
        if (materialExtension.length() > 0) {
            String strConcat = "OpenMaterialsRsp###".concat(materialExtension);
            String strConcat2 = "OpenMaterialsRspTime###_".concat(materialExtension);
            k0 k0Var = k0.f70805a;
            r4 r4VarA = k0Var.a();
            String string = r4VarA != null ? r4VarA.getString(strConcat, null) : null;
            r4 r4VarA2 = k0Var.a();
            Long lValueOf = r4VarA2 != null ? Long.valueOf(r4VarA2.getLong(strConcat2, 0L)) : null;
            if (!(string == null || string.length() == 0)) {
                m2.j("MicroMsg.AppBrand.OpenMaterialDataCache", "get, got rawCgiRsp for cacheKey: " + strConcat, null);
                try {
                    d93 d93Var = new d93();
                    byte[] bytes = string.getBytes(wk5.c.f393262c);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    d93Var.parseFrom(bytes);
                    return h65.j.c(d93Var, lValueOf);
                } catch (Exception e16) {
                    m2.s("MicroMsg.AppBrand.OpenMaterialDataCache", "get, parse rawCgiRsp fail since " + e16, null);
                    return null;
                }
            }
        }
        String mimeType = materialModel.f81227d;
        kotlin.jvm.internal.o.f(mimeType, "mimeType");
        if (x8.K0(mimeType)) {
            return null;
        }
        String strConcat3 = "OpenMaterialsRsp###".concat(mimeType);
        String strConcat4 = "OpenMaterialsRspTime###_".concat(mimeType);
        k0 k0Var2 = k0.f70805a;
        r4 r4VarA3 = k0Var2.a();
        String string2 = r4VarA3 != null ? r4VarA3.getString(strConcat3, null) : null;
        r4 r4VarA4 = k0Var2.a();
        Long lValueOf2 = r4VarA4 != null ? Long.valueOf(r4VarA4.getLong(strConcat4, 0L)) : null;
        if (string2 == null || string2.length() == 0) {
            return null;
        }
        m2.j("MicroMsg.AppBrand.OpenMaterialDataCache", "get, got rawCgiRsp for cacheKeyFallback: " + strConcat3, null);
        r4 r4VarA5 = k0Var2.a();
        if (r4VarA5 != null) {
            r4VarA5.remove(strConcat3);
        }
        if (materialExtension.length() > 0) {
            String strConcat5 = "OpenMaterialsRsp###".concat(materialExtension);
            r4 r4VarA6 = k0Var2.a();
            if (r4VarA6 != null) {
                r4VarA6.putString(strConcat5, string2);
            }
        }
        try {
            d93 d93Var2 = new d93();
            byte[] bytes2 = string2.getBytes(wk5.c.f393262c);
            kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
            d93Var2.parseFrom(bytes2);
            return h65.j.c(d93Var2, lValueOf2);
        } catch (Exception e17) {
            m2.s("MicroMsg.AppBrand.OpenMaterialDataCache", "get, parse rawCgiRsp fail since " + e17, null);
            return null;
        }
    }
}

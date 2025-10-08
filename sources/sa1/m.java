package sa1;

import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.plugin.appbrand.app.k0;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import ra1.a1;
import wq4.d93;

/* loaded from: classes6.dex */
public final class m implements v {

    /* renamed from: a */
    public final /* synthetic */ MaterialModel f354230a;

    /* renamed from: b */
    public final /* synthetic */ a1 f354231b;

    public m(MaterialModel materialModel, a1 a1Var) {
        this.f354230a = materialModel;
        this.f354231b = a1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        StringBuilder sb6 = new StringBuilder("fetchOpenMaterialsByCgi#onCgiBack, errType: ");
        sb6.append(i16);
        sb6.append(", errCode: ");
        sb6.append(i17);
        sb6.append(", errMsg: ");
        sb6.append(str);
        sb6.append(", material_type: ");
        MaterialModel materialModel = this.f354230a;
        sb6.append(materialModel.f81227d);
        sb6.append(", material_suffix: ");
        String str2 = materialModel.f81228e;
        sb6.append(str2);
        m2.j("MicroMsg.AppBrand.WeChatOpenMaterialDataSource", sb6.toString(), null);
        a1 a1Var = this.f354231b;
        if (i16 != 0 || i17 != 0) {
            m2.s("MicroMsg.AppBrand.WeChatOpenMaterialDataSource", "fetchOpenMaterialsByCgi#onCgiBack, cgi back not ok", null);
            ah0.v.V(new l(a1Var, materialModel));
            return;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        if (!(fVar instanceof d93)) {
            m2.s("MicroMsg.AppBrand.WeChatOpenMaterialDataSource", "fetchOpenMaterialsByCgi#onCgiBack, responseProtoBuf is not GetMaterialRecommWxaCardResponse", null);
            ah0.v.V(new k(a1Var, materialModel));
            return;
        }
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetMaterialRecommWxaCardResponse");
        d93 d93Var = (d93) fVar;
        String str3 = d93Var.f397237f;
        if (!(str3 == null || str3.length() == 0)) {
            materialModel.f81227d = d93Var.f397237f;
        }
        if (a1Var != null) {
            p pVar = p.f354237b;
            ah0.v.V(new n(this.f354231b, d93Var, System.currentTimeMillis(), this.f354230a));
        }
        if (str2.length() == 0) {
            str2 = materialModel.f81227d;
        }
        kotlin.jvm.internal.o.f(str2, "ifEmpty(...)");
        if (str2.length() == 0) {
            m2.j("MicroMsg.AppBrand.OpenMaterialDataCache", "set, not need", null);
            return;
        }
        String strConcat = "OpenMaterialsRsp###".concat(str2);
        m2.j("MicroMsg.AppBrand.OpenMaterialDataCache", "set, cacheKey: " + strConcat, null);
        k0 k0Var = k0.f70805a;
        r4 r4VarA = k0Var.a();
        if (r4VarA != null) {
            byte[] byteArray = d93Var.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            r4VarA.putString(strConcat, new String(byteArray, wk5.c.f393262c));
        }
        String strConcat2 = "OpenMaterialsRspTime###_".concat(str2);
        r4 r4VarA2 = k0Var.a();
        if (r4VarA2 != null) {
            r4VarA2.putLong(strConcat2, System.currentTimeMillis());
        }
    }
}

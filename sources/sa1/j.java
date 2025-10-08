package sa1;

import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.plugin.appbrand.app.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import wq4.qe;

/* loaded from: classes6.dex */
public final class j implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f354224a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f354225b;

    public j(List list, String str) {
        this.f354224a = list;
        this.f354225b = str;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        m2.j("MicroMsg.AppBrand.WeChatOpenMaterialDataSource", "fetchMultiSelectOpenMaterialsByCgi#onCgiBack, errType: " + i16 + ", errCode: " + i17 + ", errMsg: " + str, null);
        String str2 = this.f354225b;
        if (i16 != 0 || i17 != 0) {
            m2.s("MicroMsg.AppBrand.WeChatOpenMaterialDataSource", "fetchMultiSelectOpenMaterialsByCgi#onCgiBack, cgi back not ok", null);
            ah0.v.V(new i(str2));
            return;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        if (!(fVar instanceof qe)) {
            m2.s("MicroMsg.AppBrand.WeChatOpenMaterialDataSource", "fetchMultiSelectOpenMaterialsByCgi#onCgiBack, responseProtoBuf is not BatchGetMaterialRecommWxaResponse", null);
            ah0.v.V(new g(str2));
            return;
        }
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BatchGetMaterialRecommWxaResponse");
        qe qeVar = (qe) fVar;
        b bVar = b.f354216a;
        List list = this.f354224a;
        if (list == null || list.isEmpty()) {
            m2.j("MicroMsg.AppBrand.OpenMaterialDataCache", "materialModelList is null, set, not need", null);
        } else {
            String strA = bVar.a(list);
            if (x8.K0(strA)) {
                m2.s("MicroMsg.AppBrand.OpenMaterialDataCache", "materialModelListKey is null, materialModelList:" + list.size() + " return", null);
            } else {
                String strConcat = "OpenMaterialsMultiRsp###".concat(strA);
                m2.j("MicroMsg.AppBrand.OpenMaterialDataCache", "set, cacheKey: " + strConcat, null);
                k0 k0Var = k0.f70805a;
                r4 r4VarA = k0Var.a();
                if (r4VarA != null) {
                    byte[] byteArray = qeVar.toByteArray();
                    kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
                    r4VarA.putString(strConcat, new String(byteArray, wk5.c.f393262c));
                }
                String strConcat2 = "OpenMaterialsMultiRspTime###_".concat(strA);
                r4 r4VarA2 = k0Var.a();
                if (r4VarA2 != null) {
                    r4VarA2.putLong(strConcat2, System.currentTimeMillis());
                }
            }
        }
        ah0.v.V(new h(str2, qeVar));
        m2.j("MicroMsg.AppBrand.WeChatOpenMaterialDataSource", "fetchMultiSelectOpenMaterialsByCgi rsp:" + qeVar, null);
    }
}

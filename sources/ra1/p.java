package ra1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;
import wq4.d84;
import wq4.d93;
import wq4.pe;
import wq4.qe;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes6.dex */
public final class p extends bv4.w implements m4 {

    /* renamed from: d */
    public static final p f343788d = new p();

    public boolean Ba(ta1.g openMaterialScene) {
        kotlin.jvm.internal.o.g(openMaterialScene, "openMaterialScene");
        boolean z16 = (qy1.d.g().i(openMaterialScene.f362823f, openMaterialScene.f362824g, true, true) & openMaterialScene.f362822e) != 0;
        m2.j("MicroMsg.AppBrand.AppBrandOpenMaterialService", "isEnabled(" + openMaterialScene + "): " + z16, null);
        return z16;
    }

    public boolean Ca(i1 bottomSheet, AppBrandOpenMaterialCollection openMaterialCollection) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        int i16 = bottomSheet.I1;
        boolean zIsEmpty = true;
        List appBrandOpenMaterialDetailModels = openMaterialCollection.f81210g;
        if (i16 == 0) {
            List appBrandOpenMaterialModels = openMaterialCollection.f81209f;
            kotlin.jvm.internal.o.f(appBrandOpenMaterialModels, "appBrandOpenMaterialModels");
            if (!(!appBrandOpenMaterialModels.isEmpty())) {
                kotlin.jvm.internal.o.f(appBrandOpenMaterialDetailModels, "appBrandOpenMaterialDetailModels");
                if (!(!appBrandOpenMaterialDetailModels.isEmpty())) {
                    zIsEmpty = false;
                }
            }
        } else {
            kotlin.jvm.internal.o.f(appBrandOpenMaterialDetailModels, "appBrandOpenMaterialDetailModels");
            zIsEmpty = true ^ appBrandOpenMaterialDetailModels.isEmpty();
        }
        m2.j("MicroMsg.AppBrand.AppBrandOpenMaterialService", "needEnhance, needEnhance: " + zIsEmpty, null);
        return zIsEmpty;
    }

    public AppBrandOpenMaterialCollection Fa(MaterialModel materialModel) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(materialModel, "materialModel");
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollectionA = null;
        m2.j("MicroMsg.AppBrand.OpenMaterialsTempStorage", "getCollectionInner, materialModel: " + materialModel + ", remove: false", null);
        JSONObject jSONObjectE = sa1.d.e(materialModel);
        if (jSONObjectE == null || (string = jSONObjectE.toString()) == null) {
            return AppBrandOpenMaterialCollection.a(materialModel);
        }
        r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA != null && (string2 = r4VarA.getString(string, null)) != null) {
            try {
                appBrandOpenMaterialCollectionA = sa1.d.a(new JSONObject(string2));
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.OpenMaterialsTempStorage", "getCollectionInner, fail since " + e16, null);
            }
        }
        return appBrandOpenMaterialCollectionA == null ? AppBrandOpenMaterialCollection.a(materialModel) : appBrandOpenMaterialCollectionA;
    }

    public w0 Ia(ta1.g openMaterialScene, MaterialModel materialModel, AppBrandOpenMaterialCollection openMaterialCollection, boolean z16) {
        kotlin.jvm.internal.o.g(openMaterialScene, "openMaterialScene");
        kotlin.jvm.internal.o.g(materialModel, "materialModel");
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        sa1.c cVar = sa1.c.f354217a;
        return new va1.f(2L, openMaterialScene, openMaterialCollection, z16 ? cVar.a(materialModel, true) : cVar.a(materialModel, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean aa(java.util.List r8) {
        /*
            r7 = this;
            r0 = 1
            if (r8 != 0) goto L4
            return r0
        L4:
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto Lb
            return r0
        Lb:
            java.util.Iterator r8 = r8.iterator()
        Lf:
            boolean r1 = r8.hasNext()
            r2 = 0
            if (r1 == 0) goto La7
            java.lang.Object r1 = r8.next()
            r3 = r1
            com.tencent.mm.plugin.scanner.ImageQBarDataBean r3 = (com.tencent.mm.plugin.scanner.ImageQBarDataBean) r3
            int r4 = r3.f149282e
            java.lang.String r3 = r3.f149281d
            java.lang.Class<w80.c2> r5 = w80.c2.class
            bv4.m r6 = bv4.n0.c(r5)
            w80.c2 r6 = (w80.c2) r6
            v80.z1 r6 = (v80.z1) r6
            r6.getClass()
            boolean r6 = com.tencent.mm.plugin.scanner.y0.d(r4, r3)
            if (r6 != 0) goto La3
            bv4.m r6 = bv4.n0.c(r5)
            w80.c2 r6 = (w80.c2) r6
            v80.z1 r6 = (v80.z1) r6
            r6.getClass()
            boolean r6 = com.tencent.mm.plugin.scanner.y0.h(r4, r3)
            if (r6 != 0) goto La3
            bv4.m r6 = bv4.n0.c(r5)
            w80.c2 r6 = (w80.c2) r6
            v80.z1 r6 = (v80.z1) r6
            r6.getClass()
            boolean r6 = com.tencent.mm.plugin.scanner.y0.l(r4, r3)
            if (r6 != 0) goto La3
            bv4.m r6 = bv4.n0.c(r5)
            w80.c2 r6 = (w80.c2) r6
            v80.z1 r6 = (v80.z1) r6
            r6.getClass()
            boolean r6 = com.tencent.mm.plugin.scanner.y0.n(r4, r3)
            if (r6 != 0) goto La3
            bv4.m r6 = bv4.n0.c(r5)
            w80.c2 r6 = (w80.c2) r6
            v80.z1 r6 = (v80.z1) r6
            r6.getClass()
            boolean r6 = com.tencent.mm.plugin.scanner.y0.o(r4, r3)
            if (r6 != 0) goto La3
            bv4.m r6 = bv4.n0.c(r5)
            w80.c2 r6 = (w80.c2) r6
            v80.z1 r6 = (v80.z1) r6
            r6.getClass()
            boolean r6 = com.tencent.mm.plugin.scanner.y0.k(r4, r3)
            if (r6 != 0) goto La3
            bv4.m r5 = bv4.n0.c(r5)
            w80.c2 r5 = (w80.c2) r5
            v80.z1 r5 = (v80.z1) r5
            r5.getClass()
            boolean r3 = com.tencent.mm.plugin.scanner.y0.m(r4, r3)
            if (r3 != 0) goto La3
            boolean r3 = com.tencent.mm.plugin.scanner.i1.b(r4)
            if (r3 == 0) goto La1
            goto La3
        La1:
            r3 = r2
            goto La4
        La3:
            r3 = r0
        La4:
            if (r3 == 0) goto Lf
            goto La8
        La7:
            r1 = 0
        La8:
            if (r1 != 0) goto Lab
            goto Lac
        Lab:
            r0 = r2
        Lac:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ra1.p.aa(java.util.List):boolean");
    }

    public z0 da(ta1.g openMaterialScene, Context context, i1 bottomSheet, AppBrandOpenMaterialCollection openMaterialCollection, v0 v0Var, c1 c1Var) {
        kotlin.jvm.internal.o.g(openMaterialScene, "openMaterialScene");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        openMaterialCollection.toString();
        z0 z0VarA = v.f343802n.a(2L, openMaterialScene, context, bottomSheet, openMaterialCollection, v0Var, c1Var);
        z0VarA.n(y0.ENABLE);
        return z0VarA;
    }

    public void fa(List materialModelList, a1 a1Var) {
        kotlin.jvm.internal.o.g(materialModelList, "materialModelList");
        materialModelList.toString();
        int i16 = sa1.a.f354215a;
        sa1.p pVar = sa1.p.f354237b;
        String strA = sa1.b.f354216a.a(materialModelList);
        m2.j("MicroMsg.AppBrand.WeChatOpenMaterialDataSource", "fetchMultiSelectOpenMaterials materialModelList:" + materialModelList, null);
        HashMap map = sa1.p.f354238c;
        synchronized (map) {
            sa1.f fVar = new sa1.f(a1Var, materialModelList);
            if (map.containsKey(strA)) {
                if (a1Var != null) {
                    Object obj = map.get(strA);
                    kotlin.jvm.internal.o.d(obj);
                    ((ArrayList) obj).add(fVar);
                }
                return;
            }
            map.put(strA, new ArrayList());
            if (a1Var != null) {
                Object obj2 = map.get(strA);
                kotlin.jvm.internal.o.d(obj2);
                ((ArrayList) obj2).add(fVar);
            }
            m2.j("MicroMsg.AppBrand.WeChatOpenMaterialDataSource", "fetchMultiSelectOpenMaterialsByCgi requestKey:" + strA + " materialModelList:" + materialModelList, null);
            com.tencent.mm.ipcinvoker.wx_extension.x xVar = (com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/batchgetmaterialrecommwxa";
            lVar.f66577d = 16463;
            pe peVar = new pe();
            t0.d dVar = new t0.d(0);
            Iterator it = materialModelList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                LinkedList linkedList = peVar.f407305d;
                if (!zHasNext) {
                    linkedList.size();
                    lVar.f66574a = peVar;
                    lVar.f66575b = new qe();
                    ((z30.i) xVar).aa(lVar.a(), new sa1.j(materialModelList, strA));
                    return;
                }
                MaterialModel materialModel = (MaterialModel) it.next();
                String mimeType = materialModel.f81227d;
                kotlin.jvm.internal.o.f(mimeType, "mimeType");
                if ((mimeType.length() > 0) && !dVar.contains(materialModel.f81227d)) {
                    d84 d84Var = new d84();
                    d84Var.f397218d = materialModel.f81227d;
                    d84Var.f397219e = materialModel.f81228e;
                    linkedList.add(d84Var);
                    dVar.add(materialModel.f81227d);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection ga(java.util.List r12) {
        /*
            r11 = this;
            java.lang.String r0 = "materialModelList"
            kotlin.jvm.internal.o.g(r12, r0)
            r12.toString()
            sa1.p r0 = sa1.p.f354237b
            sa1.b r1 = sa1.b.f354216a
            boolean r2 = r12.isEmpty()
            r3 = 1
            r4 = 0
            r5 = 0
            java.lang.String r6 = "MicroMsg.AppBrand.OpenMaterialDataCache"
            if (r2 == 0) goto L1e
            java.lang.String r1 = "materialModelList is null, get fail"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r5)
            goto Lc3
        L1e:
            java.lang.String r1 = r1.a(r12)
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r2 == 0) goto L44
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "materialModelListKey is null, get fail, materialModelList:"
            r1.<init>(r2)
            int r2 = r12.size()
            r1.append(r2)
            java.lang.String r2 = " return"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r6, r1, r5)
            goto Lc3
        L44:
            java.lang.String r2 = "OpenMaterialsMultiRsp###"
            java.lang.String r2 = r2.concat(r1)
            com.tencent.mm.plugin.appbrand.app.k0 r7 = com.tencent.mm.plugin.appbrand.app.k0.f70805a
            com.tencent.mm.sdk.platformtools.r4 r8 = r7.a()
            if (r8 == 0) goto L57
            java.lang.String r8 = r8.getString(r2, r5)
            goto L58
        L57:
            r8 = r5
        L58:
            java.lang.String r9 = "OpenMaterialsMultiRspTime###_"
            java.lang.String r1 = r9.concat(r1)
            com.tencent.mm.sdk.platformtools.r4 r7 = r7.a()
            r9 = 0
            if (r7 == 0) goto L6a
            long r9 = r7.getLong(r1, r9)
        L6a:
            if (r8 == 0) goto L75
            int r1 = r8.length()
            if (r1 != 0) goto L73
            goto L75
        L73:
            r1 = r4
            goto L76
        L75:
            r1 = r3
        L76:
            if (r1 != 0) goto Lc3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "get, got rawCgiRsp for cacheKey: "
            r1.<init>(r7)
            r1.append(r2)
            java.lang.String r2 = " rawCgiRsp:"
            r1.append(r2)
            int r2 = r8.length()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r5)
            wq4.qe r1 = new wq4.qe     // Catch: java.lang.Exception -> Lb1
            r1.<init>()     // Catch: java.lang.Exception -> Lb1
            java.nio.charset.Charset r2 = wk5.c.f393262c     // Catch: java.lang.Exception -> Lb1
            byte[] r2 = r8.getBytes(r2)     // Catch: java.lang.Exception -> Lb1
            java.lang.String r7 = "getBytes(...)"
            kotlin.jvm.internal.o.f(r2, r7)     // Catch: java.lang.Exception -> Lb1
            r1.parseFrom(r2)     // Catch: java.lang.Exception -> Lb1
            java.lang.Long r2 = java.lang.Long.valueOf(r9)     // Catch: java.lang.Exception -> Lb1
            h65.b r1 = h65.j.c(r1, r2)     // Catch: java.lang.Exception -> Lb1
            goto Lc4
        Lb1:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r7 = "get, parse rawCgiRsp fail since "
            r2.<init>(r7)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r6, r1, r5)
        Lc3:
            r1 = r5
        Lc4:
            if (r1 != 0) goto Lce
            java.lang.String r12 = "MicroMsg.AppBrand.WeChatOpenMaterialDataSource"
            java.lang.String r0 = "fetchMultiSelectOpenMaterialsQuickly, cachedCgiRsp is null"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r0, r5)
            goto Lec
        Lce:
            java.lang.Object r2 = r1.a(r4)
            java.lang.String r4 = "$1(...)"
            kotlin.jvm.internal.o.f(r2, r4)
            wq4.qe r2 = (wq4.qe) r2
            java.lang.Object r1 = r1.a(r3)
            java.lang.String r3 = "$2(...)"
            kotlin.jvm.internal.o.f(r1, r3)
            java.lang.Number r1 = (java.lang.Number) r1
            long r3 = r1.longValue()
            com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection r5 = r0.c(r2, r3, r12)
        Lec:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ra1.p.ga(java.util.List):com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection");
    }

    public void ma(MaterialModel materialModel, a1 fetchOpenMaterialsCallback) {
        kotlin.jvm.internal.o.g(materialModel, "materialModel");
        kotlin.jvm.internal.o.g(fetchOpenMaterialsCallback, "fetchOpenMaterialsCallback");
        materialModel.toString();
        sa1.p pVar = sa1.p.f354237b;
        h65.b bVarB = sa1.b.f354216a.b(materialModel);
        if (bVarB == null) {
            m2.j("MicroMsg.AppBrand.WeChatOpenMaterialDataSource", "fetchOpenMaterials, cachedCgiRsp is null", null);
            pVar.b(materialModel, fetchOpenMaterialsCallback);
            return;
        }
        Object objA = bVarB.a(0);
        kotlin.jvm.internal.o.f(objA, "$1(...)");
        Object objA2 = bVarB.a(1);
        kotlin.jvm.internal.o.f(objA2, "$2(...)");
        ah0.v.V(new sa1.n(fetchOpenMaterialsCallback, (d93) objA, ((Number) objA2).longValue(), materialModel));
        pVar.b(materialModel, null);
    }

    public AppBrandOpenMaterialCollection sa(MaterialModel materialModel) {
        kotlin.jvm.internal.o.g(materialModel, "materialModel");
        int i16 = sa1.a.f354215a;
        sa1.p pVar = sa1.p.f354237b;
        h65.b bVarB = sa1.b.f354216a.b(materialModel);
        if (bVarB == null) {
            return null;
        }
        Object objA = bVarB.a(0);
        kotlin.jvm.internal.o.f(objA, "$1(...)");
        Object objA2 = bVarB.a(1);
        kotlin.jvm.internal.o.f(objA2, "$2(...)");
        return pVar.d((d93) objA, ((Number) objA2).longValue(), materialModel);
    }

    public w0 ya(long j16, long j17, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection, String str) {
        ta1.g gVar;
        ta1.g gVar2;
        if (j16 != 1) {
            ta1.g gVar3 = ta1.g.IMAGE;
            if (j16 != 2) {
                if (j16 == 3) {
                    gVar2 = ta1.g.VIDEO;
                } else if (j16 == 4) {
                    gVar2 = ta1.g.ATTACH;
                } else if (j16 == 5) {
                    gVar2 = ta1.g.SNS_IMAGE;
                } else if (j16 == 6) {
                    gVar2 = ta1.g.SNS_VIDEO;
                }
            }
            gVar = gVar3;
            return new va1.f(j17, gVar, appBrandOpenMaterialCollection, str);
        }
        gVar2 = ta1.g.WEB_VIEW;
        gVar = gVar2;
        return new va1.f(j17, gVar, appBrandOpenMaterialCollection, str);
    }
}

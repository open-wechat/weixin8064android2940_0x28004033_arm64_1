package ps0;

import bv4.n0;
import com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsAlbumTemplateEntrance;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import iw1.e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.p0;
import rg0.j1;
import v55.c1;
import v55.y;

/* loaded from: classes6.dex */
public final class o {

    /* renamed from: a */
    public static final o f330478a = new o();

    public final boolean a() {
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("SnsVideoDefaultTemplatetBgmRecommendEnabled", 1) == 1;
        m2.j("SnsMaasConfigImpl", "enableDefaultBGMRecommend() called enable: " + z16, null);
        return z16;
    }

    public final boolean b() {
        boolean zD = d(y.RepairerConfig_Maas_RecommendTempalteBgmRecommendEnable_Int, "SnsVideoNondefaultTemplateBgmRecommendEnabled", true);
        m2.j("SnsMaasConfigImpl", "enableRecommendBGMRecommend() called enable: " + zD, null);
        return zD;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c() {
        /*
            r6 = this;
            ls0.g5 r0 = ls0.g5.f299614a
            boolean r0 = r0.m()
            r1 = 0
            java.lang.String r2 = "SnsMaasConfigImpl"
            r3 = 0
            if (r0 != 0) goto L12
            java.lang.String r0 = "enableUseAsyncExport: false, unable MaasCoreUsageCount"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            return r3
        L12:
            v55.c1 r0 = v55.c1.f378898a
            com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsAlbumTemplateAsyncClip r4 = new com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsAlbumTemplateAsyncClip
            r4.<init>()
            int r0 = r0.g(r4)
            r4 = 1
            if (r0 == r4) goto L38
            r5 = 2
            if (r0 == r5) goto L39
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsAlbumTemplateAsyncClip r5 = new com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsAlbumTemplateAsyncClip
            r5.<init>()
            oy1.e r0 = (oy1.e) r0
            int r0 = r0.Ta(r5)
            if (r0 != r4) goto L39
        L38:
            r3 = r4
        L39:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "enableUseAsyncExport="
            r0.<init>(r4)
            r0.append(r3)
            java.lang.String r4 = ", enableMaasCoreUsageCount=true"
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ps0.o.c():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(y yVar, String str, boolean z16) {
        Integer numValueOf = Integer.valueOf(c1.f378898a.i(yVar, -1));
        if ((numValueOf.intValue() != -1) == false) {
            numValueOf = null;
        }
        return (numValueOf != null ? numValueOf.intValue() : ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b(str, z16 ? 1 : 0)) == 1;
    }

    public final List e() {
        Object objM311constructorimpl;
        Object objM311constructorimpl2;
        m2.j("SnsMaasConfigImpl", "getDefaultTemplateIdList", null);
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("SnsVideoDefaultTemplate");
        if (strD == null) {
            strD = "";
        }
        m2.j("SnsMaasConfigImpl", "getDefaultTemplateIdList: ".concat(strD), null);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(new JSONObject(strD));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        JSONObject jSONObject = (JSONObject) objM311constructorimpl;
        p0 p0Var = p0.f327427d;
        if (jSONObject == null) {
            return p0Var;
        }
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray("tpls");
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                String string = jSONArray.optJSONObject(i16).getString(d4.COL_ID);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                arrayList.add(string);
            }
            objM311constructorimpl2 = Result.m311constructorimpl(arrayList);
        } catch (Throwable th7) {
            Result.Companion companion3 = Result.INSTANCE;
            objM311constructorimpl2 = Result.m311constructorimpl(ResultKt.createFailure(th7));
        }
        List list = (List) (Result.m317isFailureimpl(objM311constructorimpl2) ? null : objM311constructorimpl2);
        return list == null ? p0Var : list;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:135|(1:137)(1:138)|(9:140|(0)|145|230|146|150|(1:152)|153|(19:232|155|(1:157)|240|158|162|(1:164)|165|(1:167)(1:168)|169|(11:173|(1:175)(1:176)|177|(9:234|179|180|185|(1:187)(1:188)|(1:191)|192|193|(0)(0))|184|185|(0)(0)|(0)|192|193|(0)(0))|183|184|185|(0)(0)|(0)|192|193|(0)(0))(1:241))(1:143)|144|145|230|146|150|(0)|153|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x00b1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x00b2, code lost:
    
        r4 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m311constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Path cross not found for [B:183:0x0157, B:173:0x0131], limit reached: 116 */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x01c3 A[LOOP:0: B:196:0x018d->B:211:0x01c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x01fc -> B:219:0x01fd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:220:0x0201 -> B:221:0x0204). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(kotlin.coroutines.Continuation r19) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ps0.o.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean g(long j16) {
        if (j16 <= 1038042) {
            return h() && d(y.RepairerConfig_Maas_SnsShowCreateSameEntry_Int, "SnsVideoTemplateUseSameTemplateEnabled", false);
        }
        m2.j("SnsMaasConfigImpl", "showCutSameEntry: templateMin is " + j16 + ", sdk is 1038042", null);
        return false;
    }

    public boolean h() {
        RepairerConfigSnsAlbumTemplateEntrance repairerConfigSnsAlbumTemplateEntrance = new RepairerConfigSnsAlbumTemplateEntrance();
        boolean z16 = c1.f378898a.g(repairerConfigSnsAlbumTemplateEntrance) != 2 && 1 == ((oy1.e) ((e0) n0.c(e0.class))).Ta(repairerConfigSnsAlbumTemplateEntrance);
        m2.j("SnsMaasConfigImpl", "enableSnsShowAlbumTemplateEntrance: result:" + z16, null);
        return z16 && d(y.RepairerConfig_Maas_SnsShowPostMainEntry_Int, "SnsVideoTemplateEnabled", false) && as0.b.f8844a.a();
    }
}

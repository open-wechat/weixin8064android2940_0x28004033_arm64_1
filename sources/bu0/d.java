package bu0;

import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static String f17805a = "";

    /* renamed from: b, reason: collision with root package name */
    public static long f17806b;

    public static boolean a() {
        int iIntValue;
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_BIZ_ATTR_SYNC_OPEN_FLAG_INT, null);
        if (objM == null || !(objM instanceof Integer)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAttrRenovator", "openFlag is null.", null);
            iIntValue = 1;
        } else {
            iIntValue = ((Integer) objM).intValue();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAttrRenovator", "openFlag is %d.", Integer.valueOf(iIntValue));
        return iIntValue == 1;
    }

    public final boolean b(vj.o oVar) {
        if (oVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAttrRenovator", "BizInfo is null.", null);
            return false;
        }
        if (!a()) {
            return false;
        }
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMBizAttrSyncFreq", -1);
        if (iB == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAttrRenovator", "MMBizAttrSyncFreq is null.", null);
            iB = 3600;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = oVar.field_incrementUpdateTime;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAttrRenovator", "currentMS(%d), lastUpdateTime(%d), freq(%d), version(%s).", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Integer.valueOf(iB), oVar.field_attrSyncVersion);
        return jCurrentTimeMillis - j16 >= ((long) iB) * 1000;
    }

    public boolean c(String str, c cVar) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAttrRenovator", "try2UpdateBizAttributes failed, username is null or nil.", null);
            return false;
        }
        if (x8.D0(f17805a, str) && System.currentTimeMillis() - f17806b < 1000) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAttrRenovator", "try2UpdateBizAttributes failed, username is just delete.", null);
            return false;
        }
        vj.o oVarG1 = x2.Ka().g1(str);
        if (!b(oVarG1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAttrRenovator", "do not need to update biz attrs now.", null);
            return false;
        }
        if (str.equals("gh_f0a92aa7146c")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAttrRenovator", "username == ContactStorageLogic.SPUSER_WXPAY_COLLECTION\uff0cgo NetScene Plugin", null);
            rg0.j1.n().f345592b.g(new r2(new b(this, str)));
        }
        rg0.j1.n().f345592b.g(new k2(str, oVarG1.field_attrSyncVersion, new a(this, str, new WeakReference(cVar), oVarG1)));
        return true;
    }
}

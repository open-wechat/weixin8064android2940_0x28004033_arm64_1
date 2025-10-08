package ig1;

import aw0.t2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.f2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.o3;
import java.util.HashSet;
import java.util.Set;
import nt0.kc;
import p53.t0;
import rn0.q;

/* loaded from: classes7.dex */
public abstract class e {

    /* renamed from: a */
    public static final Set f269904a = new HashSet();

    /* renamed from: b */
    public static final Set f269905b = new HashSet();

    /* renamed from: c */
    public static final Set f269906c = new HashSet();

    /* JADX WARN: Removed duplicated region for block: B:128:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.util.Map r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 818
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ig1.e.a(java.util.Map, boolean):void");
    }

    public static int b(String str) {
        if (str == null || str.length() <= 0) {
            return -1;
        }
        int iIndexOf = str.indexOf(58);
        if (iIndexOf == -1 || !str.substring(0, iIndexOf).contains("<")) {
            return iIndexOf;
        }
        return -1;
    }

    public static t2 c(String str) {
        if (!x8.K0(str)) {
            return f.f().e().h().g(str);
        }
        m2.e("MicroMsg.BackupStorageLogic", "getVideoInfoByFileName fileName is null.", null);
        return null;
    }

    public static String d(i8 i8Var, String str, boolean z16) {
        return ((y40.b) ((t0) n0.c(t0.class))).sb(i8Var, str, z16);
    }

    public static com.tencent.mm.pluginsdk.model.app.d e(long j16, String str, String str2) {
        q qVarU = q.u(str2);
        if (qVarU == null) {
            return null;
        }
        String strE = com.tencent.mm.pluginsdk.model.app.t0.e(com.tencent.mm.pluginsdk.model.app.t0.k(), qVarU.f347423f, qVarU.f347455n);
        int i16 = qVarU.f347419e;
        String str3 = qVarU.f347415d;
        String str4 = qVarU.f347459o;
        long j17 = qVarU.f347447l;
        com.tencent.mm.pluginsdk.model.app.d dVar = new com.tencent.mm.pluginsdk.model.app.d();
        dVar.field_fileFullPath = strE;
        dVar.field_appId = str3;
        dVar.field_sdkVer = i16;
        dVar.field_mediaSvrId = str4;
        dVar.field_totalLen = j17;
        StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = false, stack = ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
        dVar.field_status = 101;
        dVar.field_isUpload = false;
        dVar.field_createTime = kc.a();
        dVar.field_lastModifyTime = kc.e();
        dVar.field_msgInfoId = j16;
        dVar.field_msgInfoTalker = str;
        dVar.field_netTimes = 0L;
        return dVar;
    }

    public static void f(String str) {
        HashSet hashSet = (HashSet) f269904a;
        if (hashSet.contains(str)) {
            return;
        }
        hashSet.add(str);
        d3 d3VarN = ((o3) f.f().e().c()).n(str, true);
        if (d3VarN.o2()) {
            ((HashSet) f269905b).add(d3VarN.h1());
        }
        if (d3VarN.z2()) {
            ((HashSet) f269906c).add(d3VarN.h1());
        }
        if (((int) d3VarN.f61774x2) == 0) {
            if (!x8.K0(str)) {
                m2.j("MicroMsg.BackupStorageLogic", "insertAndPushContact push, talker = " + str, null);
                c cVarD = f.f().d();
                cVarD.f269886a.add(new b(cVarD, 2, str));
                ((o3) f.f().e().c()).h0(new d3(str));
                return;
            }
            if (str.endsWith("@chatroom")) {
                d dVarE = f.f().e();
                if (dVarE.f269902o == 0) {
                    throw new nt0.c();
                }
                if (((f2) dVarE.f269896i).d1(str) == null) {
                    c cVarD2 = f.f().d();
                    cVarD2.f269886a.add(new b(cVarD2, 2, str));
                }
            }
        }
    }

    public static long g(i8 i8Var, boolean z16) {
        long jPa = z16 ? ((k8) f.f().e().g()).Pa(i8Var) : ((k8) f.f().e().g()).Na(i8Var);
        if (jPa < 0) {
            m2.e("MicroMsg.BackupStorageLogic", "insertMsgWithContact failed: type:%d, talker:%s", Integer.valueOf(i8Var.getType()), i8Var.V0());
        }
        return jPa;
    }

    public static boolean h(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return d3.E4(str);
    }
}

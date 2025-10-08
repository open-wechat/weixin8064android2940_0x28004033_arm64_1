package oh3;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import nt0.kc;
import r53.i3;

/* loaded from: classes7.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static l0 f319636a;

    public static com.tencent.mm.pluginsdk.model.app.d a(String str, long j16, String str2) {
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).R0(j16, str2);
        if (dVarR0 == null) {
            dVarR0 = new com.tencent.mm.pluginsdk.model.app.d();
            if (x8.K0(str)) {
                dVarR0 = null;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "getAppAttachInfoByAttachId %s", str);
                long jU = x8.U(str, -1L);
                if (jU != -1) {
                    ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).G0(jU, dVarR0);
                    if (dVarR0.systemRowid != jU && ((dVarR0 = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).O0(str)) == null || !dVarR0.field_mediaSvrId.equals(str))) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "summerbig getAppAttachInfoByAttachId set appAttachInfo null 1", null);
                        dVarR0 = null;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "getAppAttachInfoByAttachId %s id %s", str, Long.valueOf(jU));
                } else {
                    dVarR0 = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).O0(str);
                    if (dVarR0 == null || !dVarR0.field_mediaSvrId.equals(str)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "summerbig getAppAttachInfoByAttachId set appAttachInfo null 2", null);
                        dVarR0 = null;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "getAppAttachInfoByAttachId %s id %s", str, Long.valueOf(jU));
                }
            }
        }
        if (dVarR0 != null) {
            Long lValueOf = Long.valueOf(dVarR0.systemRowid);
            Boolean boolValueOf = Boolean.valueOf(dVarR0.field_isUpload);
            String str3 = dVarR0.field_fileFullPath;
            Long lValueOf2 = Long.valueOf(dVarR0.field_totalLen);
            Long lValueOf3 = Long.valueOf(dVarR0.field_offset);
            String str4 = dVarR0.field_mediaSvrId;
            String str5 = dVarR0.field_mediaId;
            Long lValueOf4 = Long.valueOf(dVarR0.field_msgInfoId);
            Long lValueOf5 = Long.valueOf(dVarR0.field_type);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "summerbig getAppAttachInfo info[%s], rowid[%d], isUpload[%b], fullpath[%s], totallen[%d], offset[%d], mediaSvrId[%s], mediaid[%s], msgid[%d], type[%d], stack[%s]", dVarR0, lValueOf, boolValueOf, str3, lValueOf2, lValueOf3, str4, str5, lValueOf4, lValueOf5, new c4());
        } else {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppMsgLogic", "summerbig getAppAttachInfo is null stack[%s]", new c4());
        }
        return dVarR0;
    }

    public static String b(long j16, String str, String str2, String str3) {
        String str4 = str3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "summerbig initDownloadAttach msgLocalId[%d], msgXml[%s], downloadPath[%s]", Long.valueOf(j16), str2, str4);
        rn0.q qVarU = rn0.q.u(str2);
        if (qVarU == null) {
            return null;
        }
        if (str4 == null) {
            String strT = vj0.b.t();
            String str5 = qVarU.f347423f;
            String str6 = qVarU.f347455n;
            z7 z7VarA = z7.a(strT);
            String str7 = z7VarA.f199965f;
            if (str7 != null) {
                String strK = e8.k(str7, false, false);
                if (!str7.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
            com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            if (x8.K0(str5)) {
                str4 = strT + "da_" + System.currentTimeMillis();
                if (!x8.K0(str6)) {
                    str4 = str4 + "." + str6;
                }
            } else {
                if (!x8.K0(str6) && !str5.endsWith(str6)) {
                    str5 = str5 + "." + str6;
                }
                String str8 = strT + str5;
                if (w6.k(str8)) {
                    int i16 = 1;
                    while (true) {
                        if (i16 >= 20) {
                            str4 = str8;
                            break;
                        }
                        if (!w6.k(strT + i16 + "_" + str5)) {
                            str4 = strT + i16 + "_" + str5;
                            break;
                        }
                        i16++;
                    }
                    if (i16 == 20) {
                        str4 = strT + "da_" + System.currentTimeMillis();
                        if (!x8.K0(str6)) {
                            str4 = str4 + "." + str6;
                        }
                    }
                } else {
                    str4 = str8;
                }
            }
            try {
                if (!new r6(str4).r().o().equalsIgnoreCase(new r6(z7.a(strT)).o())) {
                    str4 = strT + "da_" + System.currentTimeMillis();
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppMsgLogic", "maybe DirTraversal attach. %s", str4);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppMsgLogic", e16, "", new Object[0]);
                str4 = strT + "da_" + System.currentTimeMillis();
                if (!x8.K0(str6)) {
                    str4 = str4 + "." + str6;
                }
            }
        }
        String str9 = str4;
        if (x8.K0(qVarU.f347459o) && !x8.K0(qVarU.K)) {
            qVarU.f347459o = "" + qVarU.K.hashCode();
        }
        int i17 = qVarU.f347419e;
        String str10 = qVarU.f347415d;
        String str11 = qVarU.f347459o;
        long j17 = qVarU.f347447l;
        int i18 = qVarU.f347435i;
        int i19 = qVarU.f347479t;
        com.tencent.mm.pluginsdk.model.app.d dVar = new com.tencent.mm.pluginsdk.model.app.d();
        dVar.field_fileFullPath = str9;
        dVar.field_appId = str10;
        dVar.field_sdkVer = i17;
        dVar.field_mediaSvrId = str11;
        dVar.field_totalLen = j17;
        ((com.tencent.mm.pluginsdk.model.app.a3) ((vr.x1) bv4.n0.c(vr.x1.class))).aa(false);
        dVar.field_status = 101;
        dVar.field_isUpload = false;
        dVar.field_createTime = kc.a();
        dVar.field_lastModifyTime = kc.e();
        dVar.field_msgInfoId = j16;
        dVar.field_msgInfoTalker = str;
        dVar.field_netTimes = 0L;
        dVar.field_type = i18;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "summerbig initDownloadAttach ret[%b], rowid[%d], field_totalLen[%d], type[%d], isLargeFile[%d], destFile[%s], stack[%s]", Boolean.valueOf(((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).insert(dVar)), Long.valueOf(dVar.systemRowid), Long.valueOf(dVar.field_totalLen), Long.valueOf(dVar.field_type), Integer.valueOf(i19), str9, new c4());
        return str11;
    }

    public static boolean c(i8 i8Var, com.tencent.mm.pluginsdk.model.app.d dVar) {
        if (dVar == null || !w6.k(dVar.field_fileFullPath)) {
            return false;
        }
        return dVar.y0() || (i8Var.J0() == 1 && dVar.field_isUpload);
    }

    public static void d(long j16) {
        i8 i8VarCh;
        ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).m1(j16, 198L);
        com.tencent.mm.pluginsdk.model.app.d dVar = new com.tencent.mm.pluginsdk.model.app.d();
        ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).G0(j16, dVar);
        long j17 = dVar.field_msgInfoId;
        if (j17 > 0 && (i8VarCh = sn0.g0.ch(dVar.field_msgInfoTalker, j17)) != null && i8VarCh.getMsgId() == dVar.field_msgInfoId) {
            if (i8VarCh.getType() == 1090519089 && i8VarCh.c2() == 1) {
                ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ma(i8VarCh, dVar, 3, true);
            } else {
                i8VarCh.C1(5);
            }
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(i8VarCh.getMsgId(), i8VarCh, true);
        }
    }
}

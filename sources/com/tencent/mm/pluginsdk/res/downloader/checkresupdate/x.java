package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public abstract class x {
    public static void a(com.tencent.mm.pluginsdk.res.downloader.model.n0 n0Var, boolean z16, boolean z17) throws Throwable {
        int i16;
        int i17;
        String str = "MicroMsg.ResDownloader.CheckResUpdate.DoDecryptLogic";
        if (n0Var == null) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoDecryptLogic", "get null record, skip", null);
            return;
        }
        String str2 = n0Var.field_urlKey;
        String str3 = n0Var.field_filePath;
        String str4 = n0Var.field_md5;
        boolean z18 = n0Var.field_fileCompress;
        boolean z19 = n0Var.field_fileEncrypt;
        byte[] bArr = n0Var.field_eccSignature;
        int iO = x8.O(n0Var.field_fileVersion, 0);
        int i18 = n0Var.field_keyVersion;
        String str5 = n0Var.field_encryptKey;
        boolean z26 = n0Var.field_deleted;
        m2.j("MicroMsg.ResDownloader.CheckResUpdate.DoDecryptLogic", "queried info: deleted = " + z26 + ", filePath = " + str3 + ", md5 = " + str4 + ", originalMd5 = " + n0Var.field_originalMd5 + ", fileCompress = " + z18 + ", fileEncrypt = " + z19 + ", eccSignature = " + bArr + ", fileVersion = " + iO + ", (encrypt key == empty) = " + x8.K0(str5), null);
        if (z19) {
            i16 = iO;
        } else {
            if (z16) {
                i17 = iO;
                e0.a(n0Var.field_reportId, 53L);
                e0.a(n0Var.field_reportId, 45L);
            } else {
                i17 = iO;
            }
            if (!z18) {
                m2.e("MicroMsg.ResDownloader.CheckResUpdate.DoDecryptLogic", "file is not encrypted nor compressed, just return", null);
                return;
            } else {
                str = "MicroMsg.ResDownloader.CheckResUpdate.DoDecryptLogic";
                i16 = i17;
            }
        }
        if (i18 != i16 && z19) {
            m2.j(str, "file version(%d) != key version(%d), skip", Integer.valueOf(i16), Integer.valueOf(i18));
            if (i18 >= 0) {
                e0.a(n0Var.field_reportId, 52L);
                e0.a(n0Var.field_reportId, 45L);
                return;
            }
            return;
        }
        if (z26) {
            m2.j(str, "this file should have been deleted, skip this decrypt-op", null);
            e0.a(n0Var.field_reportId, 51L);
            e0.a(n0Var.field_reportId, 45L);
            return;
        }
        if (x8.K0(str5) && z19) {
            m2.j(str, "encryptKey invalid, skip", null);
            e0.a(n0Var.field_reportId, 54L);
            e0.a(n0Var.field_reportId, 45L);
            return;
        }
        if (x8.K0(str4) || x8.K0(str3)) {
            m2.j(str, "this decrypt-op is invalid, record.md5 = %s, record.filePath = %s", str4, str3);
            return;
        }
        com.tencent.mm.pluginsdk.res.downloader.model.l0 l0Var = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a;
        if (l0Var.c(str2)) {
            m2.j(str, "request(%s) is downloading or queueing, hold this decrypt-op", str2);
            return;
        }
        String strQ = w6.q(str3);
        if (strQ == null) {
            strQ = "";
        }
        if (!strQ.equals(str4)) {
            m2.j(str, "md5 not match, file spoiled, skip this decrypt-op", null);
            n0Var.field_status = 3;
            l0Var.g(n0Var, true);
            e0.a(n0Var.field_reportId, 56L);
            e0.a(n0Var.field_reportId, 45L);
            return;
        }
        if (l0Var.c(str2)) {
            return;
        }
        m2.j(str, "request supposed to complete, send decrypt request %s", n0Var.field_urlKey);
        p pVarC = p.c();
        int i19 = n0Var.field_resType;
        int i26 = n0Var.field_subType;
        String str6 = n0Var.field_groupId2;
        pVarC.i(i19, i26, 1, (str6 != null ? str6 : "").equals("NewXml"));
        if (!z17) {
            p.c().a(n0Var);
            return;
        }
        p pVarC2 = p.c();
        pVarC2.getClass();
        m2.j("MicroMsg.ResDownloader.CheckResUpdateHelper", "performDecryptDirectly, urlkey %s", n0Var.field_urlKey);
        pVarC2.f179334b.getClass();
        new g0(a.b(n0Var)).run();
    }
}

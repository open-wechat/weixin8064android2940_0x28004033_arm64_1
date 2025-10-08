package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Map;
import nt0.kc;
import nt0.n8;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class e4 implements ap4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p4 f178648a;

    public e4(p4 p4Var) {
        this.f178648a = p4Var;
    }

    @Override // ap4.f
    public void a(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "onUploadFailure, errCode:%s, uploadID:%s", Integer.valueOf(i16), str);
        p4 p4Var = this.f178648a;
        long j16 = p4Var.f178780f.systemRowid;
        Map map = ms.a.f306462a;
        ms.b bVar = new ms.b();
        bVar.f306463a = 4;
        String string = new JSONObject().put("errCode", i16).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        bVar.f306464b = string;
        t0.N(j16, bVar);
        l5.aa().get(p4Var.f178783i, p4Var.f178780f);
        p4Var.f178780f.field_signature = "";
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadAppAttach", "summerbig cdnCallback startRet[%d] rowid[%d], reset signature ret[%b]", -1, Long.valueOf(p4Var.f178783i), Boolean.valueOf(l5.aa().update(p4Var.f178780f, new String[0])));
        p4Var.f178779e.onSceneEnd(3, i16, "", p4Var);
        p4.K(p4Var, null);
    }

    @Override // ap4.f
    public void b(float f16, long j16) {
        e eVarAa = l5.aa();
        p4 p4Var = this.f178648a;
        eVarAa.get(p4Var.f178783i, p4Var.f178780f);
        d dVar = p4Var.f178780f;
        long j17 = dVar.field_status;
        if (j17 == 105 || j17 == 199) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadAppAttach", "summerbig parallelUpload onUploadProgress, upload has paused, status:%s", Long.valueOf(j17));
            ap4.e eVar = p4Var.f178788q;
            if (eVar != null) {
                eVar.f();
            }
            if (p4Var.f178789r) {
                return;
            }
            p4Var.f178789r = true;
            p4Var.f178779e.onSceneEnd(3, 0, "attach  has paused, status" + p4Var.f178780f.field_status, p4Var);
            return;
        }
        dVar.field_lastModifyTime = kc.e();
        d dVar2 = p4Var.f178780f;
        if (dVar2.field_offset < j16) {
            dVar2.field_offset = j16;
        }
        boolean zUpdate = l5.aa().update(p4Var.f178780f, new String[0]);
        if (zUpdate) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "summerbig cdnCallback onGYNetEnd update info ret:" + zUpdate, null);
        eo.k.a();
        p4Var.getClass();
        p4Var.f178779e.onSceneEnd(3, -1, "", p4Var);
    }

    @Override // ap4.f
    public void c(ap4.k kVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "upload success, field_aesKey:%s, fileId:%s, fileLen:%s", kVar.f8669b, kVar.f8668a, Long.valueOf(kVar.f8671d));
        boolean z16 = x8.f182599a;
        System.currentTimeMillis();
        p4 p4Var = this.f178648a;
        long j16 = p4Var.f178790s;
        dm.g gVar = new dm.g();
        gVar.field_aesKey = kVar.f8669b;
        gVar.field_fileId = kVar.f8668a;
        gVar.field_filemd5 = kVar.f8670c;
        gVar.field_fileLength = kVar.f8671d;
        hu0.h1 h1VarKa = hu0.c3.Ka();
        String str = p4Var.f178780f.field_fileFullPath;
        h1VarKa.getClass();
        gVar.field_filecrc = CdnLogic.calcFileCrc32(w6.i(str, false));
        p4.K(p4Var, kVar.f8670c);
        p4Var.f178780f.field_status = 199L;
        boolean zUpdate = l5.aa().update(p4Var.f178780f, new String[0]);
        if (zUpdate) {
            d dVar = p4Var.f178780f;
            t0.y(dVar.field_msgInfoId, dVar.field_msgInfoTalker, dVar.field_mediaSvrId, gVar, true);
            d dVar2 = p4Var.f178780f;
            n8.e().g(new z3(dVar2.field_msgInfoTalker, dVar2.field_msgInfoId, true, gVar, new g4(p4Var), p4Var.f178787p, dVar2));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "summerbig cdnCallback onGYNetEnd update info ret:" + zUpdate, null);
        eo.k.a();
        p4Var.getClass();
        p4Var.f178779e.onSceneEnd(3, 0, "", p4Var);
    }
}

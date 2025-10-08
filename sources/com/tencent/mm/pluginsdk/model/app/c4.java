package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.io.ByteArrayOutputStream;
import nt0.n8;

/* loaded from: classes7.dex */
public class c4 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dm.g f178623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p4 f178624e;

    public c4(p4 p4Var, dm.g gVar) {
        this.f178624e = p4Var;
        this.f178623d = gVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "cdn callback: %s, %s", str, Integer.valueOf(i16));
        p4 p4Var = this.f178624e;
        if (i16 != 0) {
            t0.N(p4Var.f178780f.systemRowid, ms.a.b(i16));
            p4Var.f178779e.onSceneEnd(3, i16, "", p4Var);
            return 0;
        }
        if (fVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "cdn callback progress: %s, %s, %s", Integer.valueOf(fVar.field_status), Long.valueOf(fVar.field_finishedLength), Long.valueOf(fVar.field_toltalLength));
        }
        if (gVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "cdn callback result: %s, %s", Integer.valueOf(gVar.field_retCode), gVar.f214929g);
            int i17 = gVar.field_retCode;
            if (i17 == 0) {
                p4Var.f178780f.field_status = 199L;
                l5.aa().update(p4Var.f178780f, new String[0]);
                d dVar = p4Var.f178780f;
                i8 i8VarCh = sn0.g0.ch(dVar.field_msgInfoTalker, dVar.field_msgInfoId);
                i8VarCh.g1(rn0.q.t(rn0.q.u(i8VarCh.j()), p4Var.f178780f.field_mediaSvrId, gVar));
                ((k8) n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
                d dVar2 = p4Var.f178780f;
                n8.e().g(new z3(dVar2.field_msgInfoTalker, dVar2.field_msgInfoId, true, this.f178623d, new b4(this), p4Var.f178787p, dVar2));
            } else {
                t0.N(p4Var.f178780f.systemRowid, ms.a.a(i17));
                p4Var.f178779e.onSceneEnd(3, gVar.field_retCode, "", p4Var);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}

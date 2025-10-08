package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class d4 extends kq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p4 f178636a;

    public d4(p4 p4Var) {
        this.f178636a = p4Var;
    }

    @Override // kq.j
    public void a(int i16, String str, dm.g gVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "EmojiUploadByCdn Success:%d", Integer.valueOf(i16));
        p4 p4Var = this.f178636a;
        if (i16 != 0) {
            t0.N(p4Var.f178780f.systemRowid, ms.a.a(i16));
            p4Var.f178779e.onSceneEnd(3, i16, "", p4Var);
            return;
        }
        d dVar = p4Var.f178780f;
        i8 i8VarCh = sn0.g0.ch(dVar.field_msgInfoTalker, dVar.field_msgInfoId);
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        String strK3 = com.tencent.mm.modelimage.c2.ya().k3(i8VarCh, v55.w.f378984i, i8VarCh.I0());
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_EmojiUploadCDN";
        lVar.field_mediaId = "emoji_upload_" + p4Var.f178784m + System.currentTimeMillis();
        lVar.field_appType = 1;
        lVar.field_fileType = 3;
        lVar.field_thumbpath = strK3;
        lVar.field_bzScene = 0;
        lVar.field_force_aeskeycdn = true;
        lVar.field_talker = i8VarCh.V0();
        lVar.f214949f = new c4(p4Var, gVar);
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar);
    }
}

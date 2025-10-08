package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.n8;

/* loaded from: classes7.dex */
public class l4 implements mp4.d {

    /* renamed from: a */
    public final /* synthetic */ n4 f178735a;

    public l4(n4 n4Var) {
        this.f178735a = n4Var;
    }

    @Override // mp4.d
    public void a(String str, String str2, String str3, String str4, String str5, String str6, long j16) {
        Object[] objArr = new Object[8];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = x8.G1(str3);
        objArr[3] = x8.G1(str4);
        objArr[4] = x8.G1(str5);
        objArr[5] = x8.G1(str6);
        n4 n4Var = this.f178735a;
        objArr[6] = Boolean.valueOf(n4Var.f178752b.f178759d.f178781g == null);
        objArr[7] = Boolean.valueOf(n4Var.f178752b.f178759d.f178786o);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summerbig NetSceneCheckBigFileUpload2 exist_whencheck call back new errMsg:[%s], md5[%s], aesKey[%s], signature[%s], aesKey[%s], signature[%s], amc null[%b], enableHitcheck[%b]", objArr);
        if (x8.K0(str4)) {
            d dVar = n4Var.f178752b.f178759d.f178780f;
            i8 i8VarCh = sn0.g0.ch(dVar.field_msgInfoTalker, dVar.field_msgInfoId);
            i8VarCh.C1(5);
            ms.a.e(i8VarCh.getMsgId(), ms.a.c(0, 0, str, 727));
            ((k8) n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "NetSceneCheckBigFileUpload2 get signature fail", null);
            return;
        }
        p4 p4Var = n4Var.f178752b.f178759d;
        d dVar2 = p4Var.f178780f;
        dVar2.field_signature = str4;
        dVar2.field_fakeAeskey = str5;
        dVar2.field_fakeSignature = str6;
        rn0.q qVar = p4Var.f178781g;
        if (qVar != null) {
            qVar.S = str3;
            i8 i8VarCh2 = sn0.g0.ch(dVar2.field_msgInfoTalker, dVar2.field_msgInfoId);
            i8VarCh2.g1(rn0.q.t(n4Var.f178752b.f178759d.f178781g, null, null));
            ((k8) n8.b().v()).vb(i8VarCh2.getMsgId(), i8VarCh2, true);
        }
        rg0.j1.e().j(new k4(this));
    }
}

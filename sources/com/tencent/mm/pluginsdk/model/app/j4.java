package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.g9;
import nt0.kc;
import nt0.n8;

/* loaded from: classes7.dex */
public class j4 implements mp4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f178702a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o4 f178703b;

    public j4(o4 o4Var, int i16) {
        this.f178703b = o4Var;
        this.f178702a = i16;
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
        o4 o4Var = this.f178703b;
        objArr[6] = Boolean.valueOf(o4Var.f178759d.f178781g == null);
        objArr[7] = Boolean.valueOf(o4Var.f178759d.f178786o);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summerbig NetSceneCheckBigFileUpload not exist_whencheck call back new errMsg[%s], md5[%s], aesKey[%s], signature[%s], aesKey[%s], signature[%s], amc null[%b], enableHitcheck[%b]", objArr);
        if (x8.K0(str4)) {
            d dVar = o4Var.f178759d.f178780f;
            i8 i8VarCh = sn0.g0.ch(dVar.field_msgInfoTalker, dVar.field_msgInfoId);
            i8VarCh.C1(5);
            ms.a.e(i8VarCh.getMsgId(), ms.a.c(0, 0, str, 727));
            ((k8) n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
            i8 i8Var = new i8();
            i8Var.h1(g9.o(o4Var.f178759d.f178782h));
            i8Var.G1(o4Var.f178759d.f178782h);
            i8Var.g1(str);
            i8Var.setType(10000);
            i8Var.C1(6);
            i8Var.p1(0);
            ((k8) n8.b().v()).Ka(i8Var);
            return;
        }
        d dVar2 = o4Var.f178759d.f178780f;
        dVar2.field_signature = str4;
        dVar2.field_fakeAeskey = str5;
        dVar2.field_fakeSignature = str6;
        dVar2.field_lastModifyTime = kc.e();
        p4 p4Var = o4Var.f178759d;
        rn0.q qVar = p4Var.f178781g;
        if (qVar != null) {
            qVar.f347475s = str2;
            qVar.S = str3;
            qVar.f347447l = j16;
            d dVar3 = p4Var.f178780f;
            i8 i8VarCh2 = sn0.g0.ch(dVar3.field_msgInfoTalker, dVar3.field_msgInfoId);
            i8VarCh2.g1(rn0.q.t(o4Var.f178759d.f178781g, null, null));
            ((k8) n8.b().v()).vb(i8VarCh2.getMsgId(), i8VarCh2, true);
        }
        o4Var.f178759d.f178786o = false;
        boolean zUpdate = l5.aa().update(o4Var.f178759d.f178780f, new String[0]);
        if (zUpdate) {
            rg0.j1.e().j(new i4(this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadAppAttach", "summerbig cdnCallback onGYNetEnd update info ret:" + zUpdate, null);
        p4 p4Var2 = o4Var.f178759d;
        eo.k.a();
        p4Var2.getClass();
        p4 p4Var3 = o4Var.f178759d;
        p4Var3.f178779e.onSceneEnd(3, this.f178702a, "", p4Var3);
    }
}

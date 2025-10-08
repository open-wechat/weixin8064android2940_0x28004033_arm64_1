package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.g9;
import nt0.n8;

/* loaded from: classes7.dex */
public class h4 implements mp4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f178686a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dm.g f178687b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o4 f178688c;

    public h4(o4 o4Var, int i16, dm.g gVar) {
        this.f178688c = o4Var;
        this.f178686a = i16;
        this.f178687b = gVar;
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
        o4 o4Var = this.f178688c;
        objArr[6] = Boolean.valueOf(o4Var.f178759d.f178781g == null);
        objArr[7] = Boolean.valueOf(o4Var.f178759d.f178786o);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summerbig NetSceneCheckBigFileUpload exist_whencheck call back new errMsg:[%s], md5[%s], aesKey[%s], signature[%s], aesKey[%s], signature[%s], amc null[%b], enableHitcheck[%b]", objArr);
        if (!x8.K0(str4)) {
            d dVar = o4Var.f178759d.f178780f;
            dVar.field_signature = str4;
            dVar.field_fakeAeskey = str5;
            dVar.field_fakeSignature = str6;
            o4Var.a(this.f178686a, this.f178687b);
            return;
        }
        d dVar2 = o4Var.f178759d.f178780f;
        i8 i8VarCh = sn0.g0.ch(dVar2.field_msgInfoTalker, dVar2.field_msgInfoId);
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
    }
}

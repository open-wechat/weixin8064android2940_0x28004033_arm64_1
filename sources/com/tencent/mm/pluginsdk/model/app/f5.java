package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.g9;
import nt0.kc;
import nt0.n8;

/* loaded from: classes7.dex */
public class f5 implements mp4.d {

    /* renamed from: a */
    public final /* synthetic */ i8 f178662a;

    /* renamed from: b */
    public final /* synthetic */ d f178663b;

    /* renamed from: c */
    public final /* synthetic */ long f178664c;

    /* renamed from: d */
    public final /* synthetic */ String f178665d;

    /* renamed from: e */
    public final /* synthetic */ j5 f178666e;

    public f5(j5 j5Var, i8 i8Var, d dVar, long j16, String str) {
        this.f178666e = j5Var;
        this.f178662a = i8Var;
        this.f178663b = dVar;
        this.f178664c = j16;
        this.f178665d = str;
    }

    @Override // mp4.d
    public void a(String str, String str2, String str3, String str4, String str5, String str6, long j16) {
        int iT;
        boolean zK0 = x8.K0(str4);
        i8 i8Var = this.f178662a;
        if (zK0) {
            i8Var.C1(5);
            ms.a.e(i8Var.getMsgId(), ms.a.c(0, 0, str, 727));
            ((k8) n8.b().v()).sb(i8Var.getMsgId(), i8Var);
            i8 i8Var2 = new i8();
            i8Var2.h1(g9.o(i8Var.V0()));
            i8Var2.G1(i8Var.V0());
            i8Var2.g1(str);
            i8Var2.setType(10000);
            i8Var2.C1(6);
            i8Var2.p1(0);
            ((k8) n8.b().v()).Ka(i8Var2);
            this.f178666e.f178712n = false;
            return;
        }
        d dVar = this.f178663b;
        dVar.field_signature = str4;
        dVar.field_fakeAeskey = str5;
        dVar.field_fakeSignature = str6;
        dVar.field_lastModifyTime = kc.e();
        String strJ = i8Var.j();
        if (com.tencent.mm.storage.d3.E4(i8Var.V0()) && (iT = g9.t(i8Var.j())) != -1) {
            strJ = (i8Var.j() + " ").substring(iT + 2).trim();
        }
        rn0.q qVarU = rn0.q.u(strJ);
        if (qVarU != null) {
            qVarU.f347475s = str2;
            qVarU.S = str3;
            qVarU.f347447l = j16;
            i8 i8VarCh = sn0.g0.ch(dVar.field_msgInfoTalker, dVar.field_msgInfoId);
            i8VarCh.g1(rn0.q.t(qVarU, null, null));
            ((k8) n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
        }
        l5.aa().update(dVar, new String[0]);
        n8.e().g(new p4(this.f178664c, null, this.f178665d));
    }
}

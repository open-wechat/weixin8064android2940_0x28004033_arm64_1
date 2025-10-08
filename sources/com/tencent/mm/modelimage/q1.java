package com.tencent.mm.modelimage;

import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class q1 {

    /* renamed from: a */
    public final /* synthetic */ r1 f67035a;

    public q1(r1 r1Var, com.tencent.mm.modelbase.k1 k1Var) {
        this.f67035a = r1Var;
    }

    public void a() throws Throwable {
        r1 r1Var = this.f67035a;
        long j16 = r1Var.f67053h;
        long j17 = r1Var.f67054i;
        e0 e0VarQ = j16 == j17 ? r1Var.Q() : r1Var.S();
        if (e0VarQ.f66898w == 1) {
            com.tencent.mm.plugin.report.service.f0.b(23);
            com.tencent.mm.plugin.report.service.f0.b(21);
        }
        Object[] objArr = {r1.M(r1Var, r1Var.Q())};
        String str = r1Var.f67049d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "UploadEndWrapper onUploadEnd %s done", objArr);
        int iA7 = c2.ya().a7(Long.valueOf(j17), r1Var.Q());
        long j18 = r1Var.f67053h;
        if (iA7 < 0) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "update db failed local id:" + j17 + " server id:" + r1Var.Q().f66877b, null);
            Map map = g73.b.f236582a;
            g73.c cVar = new g73.c();
            cVar.f236583a = 4;
            cVar.f236584b = new JSONObject().toString();
            r0.c(j18, cVar);
            r0.a(j18);
            r1Var.f67051f.onSceneEnd(3, -1, "", r1Var);
        }
        if (j17 != j18) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "UploadEndWrapper onUploadEnd OriImg %s done", r1.M(r1Var, r1Var.S()));
            c2.ya().a7(Long.valueOf(j18), r1Var.S());
        }
        if (vs4.c.a()) {
            List listS4 = c2.ya().s4();
            int i16 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) listS4;
                if (i16 >= arrayList.size()) {
                    break;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "UploadEndWrapper onUploadEnd duminfo %s %s", Integer.valueOf(i16), r1.M(r1Var, (e0) arrayList.get(i16)));
                i16++;
            }
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        x3.h(new f1(r1Var, j17));
        if (j18 != j17) {
            x3.h(new f1(r1Var, j18));
        }
        String str3 = r1Var.M;
        r1Var.W(str3, j17);
        if (j18 != j17) {
            r1Var.W(str3, j18);
        }
        r1Var.O(r1Var.f67065v);
        r1Var.B = null;
        t30.b bVar = (t30.b) ((qr.s0) bv4.n0.c(qr.s0.class));
        i8 i8Var = r1Var.f67066w;
        bVar.Sa(i8Var, false);
        if (j18 != j17) {
            String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(r1Var.f67066w, v55.w.f378982g, r1Var.Q().f66880e, "", "");
            if (i8Var != null && !x8.K0(strBa)) {
                lx.b bVarIa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strBa, i8Var.getType(), null, null);
                com.tencent.mm.sdk.platformtools.m2.j(str, "imageCheckOriginDup %s ret:%s hitCache:%s copyResult:%s replaceResult:%s", strBa, Integer.valueOf(bVarIa.f301238a), Boolean.valueOf(bVarIa.f301239b), Boolean.valueOf(bVarIa.f301240c), Long.valueOf(bVarIa.f301241d));
            }
        }
        r1.K(r1Var, v55.w.f378983h, e0VarQ.f66881f);
        r1.K(r1Var, v55.w.f378985m, e0VarQ.f66882g + "hd");
    }
}

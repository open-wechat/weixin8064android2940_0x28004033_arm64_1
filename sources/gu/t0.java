package gu;

import com.tencent.mm.storage.i8;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.LinkedList;

@cv4.b
/* loaded from: classes12.dex */
public final class t0 extends bv4.w implements iu.i {
    public com.tencent.wechat.mm.brand_service.h aa(i8 info, boolean z16, boolean z17, int i16, int i17, boolean z18, String rankSessionId) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(rankSessionId, "rankSessionId");
        com.tencent.wechat.mm.brand_service.h hVar = new com.tencent.wechat.mm.brand_service.h();
        hVar.f203802f = info.G0();
        hVar.f203803g = info.P0();
        hVar.f203804h = info.getCreateTime();
        hVar.f203805i = 0;
        hVar.f203806m = 0;
        hVar.f203807n = z18;
        hVar.f203808o = z17;
        hVar.f203809p = i16 != 1 && z16;
        hVar.f203810q = z16;
        hVar.F = info.getMsgId();
        hVar.f203811r = rankSessionId;
        hVar.A = i17;
        com.tencent.wechat.mm.brand_service.k kVar = new com.tencent.wechat.mm.brand_service.k();
        LinkedList<rn0.q0> linkedList = ((rn0.p0) ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(info.getMsgId(), info.j())).f347349i;
        if (linkedList != null) {
            for (rn0.q0 q0Var : linkedList) {
                kotlin.jvm.internal.o.d(q0Var);
                com.tencent.wechat.mm.brand_service.j jVar = new com.tencent.wechat.mm.brand_service.j();
                String str = q0Var.f347508d;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                jVar.f203842d = str;
                String str3 = q0Var.f347509e;
                if (str3 == null) {
                    str3 = "";
                }
                jVar.f203843e = str3;
                jVar.f203844f = q0Var.f347512h;
                String str4 = q0Var.f347513i;
                if (str4 == null) {
                    str4 = "";
                }
                jVar.f203845g = str4;
                String str5 = q0Var.D;
                if (str5 == null) {
                    str5 = "";
                }
                jVar.f203846h = str5;
                String str6 = q0Var.f347515n;
                if (str6 == null) {
                    str6 = "";
                }
                jVar.f203847i = str6;
                jVar.f203848m = q0Var.f347516o;
                jVar.f203849n = q0Var.f347519q;
                String str7 = q0Var.f347530z;
                if (str7 == null) {
                    str7 = "";
                }
                jVar.f203850o = str7;
                jVar.f203852q = q0Var.C;
                jVar.f203853r = q0Var.I == 1;
                String str8 = q0Var.G;
                if (str8 == null) {
                    str8 = "";
                }
                jVar.f203854s = str8;
                jVar.f203855t = q0Var.E;
                jVar.f203856u = q0Var.F;
                String str9 = q0Var.P;
                if (str9 == null) {
                    str9 = "";
                }
                jVar.f203857v = str9;
                String str10 = q0Var.Q;
                if (str10 == null) {
                    str10 = "";
                }
                jVar.f203858w = str10;
                String str11 = q0Var.R;
                if (str11 == null) {
                    str11 = "";
                }
                jVar.f203859x = str11;
                jVar.f203860y = q0Var.S;
                AbstractCollection arrayList = q0Var.f347527x0;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                jVar.f203861z.addAll(arrayList);
                jVar.A = q0Var.f347529y0;
                String str12 = q0Var.T;
                if (str12 == null) {
                    str12 = "";
                }
                jVar.B = str12;
                jVar.C = q0Var.U == 1;
                AbstractCollection arrayList2 = q0Var.H;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                jVar.D.addAll(arrayList2);
                xi1.h hVar2 = xi1.h.f423997a;
                String semiXmlContent = q0Var.M;
                kotlin.jvm.internal.o.f(semiXmlContent, "semiXmlContent");
                rn0.o0 o0VarE = hVar2.e(semiXmlContent, 0);
                com.tencent.wechat.mm.brand_service.f fVar = new com.tencent.wechat.mm.brand_service.f();
                fVar.f203759d = o0VarE.f347377d;
                fVar.f203760e = o0VarE.f347378e;
                fVar.f203761f = o0VarE.f347379f;
                fVar.f203762g = o0VarE.f347380g;
                fVar.f203763h = o0VarE.f347381h;
                fVar.f203764i = o0VarE.f347382i;
                fVar.f203765m = o0VarE.f347383m;
                fVar.f203766n = o0VarE.f347384n;
                fVar.f203767o = o0VarE.f347385o;
                fVar.f203768p = o0VarE.f347386p;
                fVar.f203769q = o0VarE.f347387q;
                fVar.f203770r = o0VarE.f347388r;
                fVar.f203771s = o0VarE.f347389s;
                fVar.f203772t = o0VarE.f347390t;
                fVar.f203773u = o0VarE.f347391u;
                jVar.E = fVar;
                rn0.j1 j1Var = q0Var.V;
                jVar.F = j1Var.f347341d;
                String str13 = j1Var.f347342e;
                if (str13 == null) {
                    str13 = "";
                }
                jVar.G = str13;
                String str14 = j1Var.f347343f;
                if (str14 == null) {
                    str14 = "";
                }
                jVar.H = str14;
                String str15 = q0Var.X;
                if (str15 != null) {
                    str2 = str15;
                }
                jVar.I = str2;
                kVar.f203868d.add(jVar);
            }
        }
        hVar.f203801e = kVar;
        return hVar;
    }

    public int da() {
        if (!r.f256012a.f()) {
            return 0;
        }
        com.tencent.wechat.mm.brand_service.e0 e0VarC = cv.n2.f206282a.c();
        return (int) (e0VarC != null ? e0VarC.d() : 199L);
    }
}

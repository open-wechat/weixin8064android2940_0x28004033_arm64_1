package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderUserPageResponse;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.ct2;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class p3 extends qp2.o {

    /* renamed from: t */
    public final String f235630t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(String username, int i16, String str, int i17, long j16, int i18, kotlin.jvm.internal.i iVar) {
        super(null, null, 2, null);
        String str2 = (i18 & 4) != 0 ? null : str;
        int i19 = (i18 & 8) != 0 ? 0 : i17;
        long j17 = (i18 & 16) != 0 ? 0L : j16;
        kotlin.jvm.internal.o.g(username, "username");
        this.f235630t = "Finder.CgiFinderUserPage";
        ct2 ct2Var = new ct2();
        ct2Var.set(1, username);
        ct2Var.set(8, Integer.valueOf(i16));
        ct2Var.set(3, "");
        ct2Var.set(4, np2.c.f(this.f338750n));
        i4 i4Var = i4.f235504a;
        ct2Var.set(6, i4Var.b(3736, null));
        rq0 rq0Var = (rq0) ct2Var.getCustom(6);
        if (rq0Var != null) {
            rq0Var.set(1, 0);
        }
        ct2Var.set(9, i4Var.m());
        ct2Var.set(23, str2);
        ct2Var.set(16, Integer.valueOf(i19));
        ct2Var.set(17, Long.valueOf(j17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ct2Var;
        FinderUserPageResponse finderUserPageResponse = new FinderUserPageResponse();
        finderUserPageResponse.setBaseResponse(new kd());
        kd baseResponse = finderUserPageResponse.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = finderUserPageResponse;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderuserpage";
        lVar.f66577d = 3736;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderUserPage", "init username:" + username + ", enterType:" + i16, null);
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        FinderUserPageResponse resp = (FinderUserPageResponse) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList<FinderObject> object = resp.getObject();
        kotlin.jvm.internal.o.f(object, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(object, 10));
        for (FinderObject finderObject : object) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.o
    public long B() {
        com.tencent.mm.protobuf.f fVar = this.f66557f.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageRequest");
        rq0 rq0Var = (rq0) ((ct2) fVar).getCustom(6);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // qp2.o, qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        FinderUserPageResponse resp = (FinderUserPageResponse) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        super.z(i16, i17, str, resp, n1Var);
        com.tencent.mm.sdk.platformtools.m2.j(this.f235630t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(String username, long j16, com.tencent.mm.protobuf.g gVar, int i16, al2 al2Var, long j17, String biz_username, long j18, boolean z16) {
        rq0 rq0Var;
        super(null, null, 2, null);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(biz_username, "biz_username");
        this.f235630t = "Finder.CgiFinderUserPage";
        new ct2();
        b32.s1 s1VarB = b32.h.f11556a.b(username);
        String str = s1VarB != null ? s1VarB.field_firstPageMD5 : null;
        str = str == null ? "" : str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderuserpage";
        lVar.f66577d = 3736;
        ct2 ct2Var = new ct2();
        ct2Var.set(1, username);
        ct2Var.set(2, Long.valueOf(j16));
        ct2Var.set(3, str);
        ct2Var.set(4, np2.c.f(al2Var));
        ct2Var.set(11, 0);
        ct2Var.set(10, Long.valueOf(j17));
        i4 i4Var = i4.f235504a;
        ct2Var.set(6, i4Var.b(3736, al2Var));
        rq0 rq0Var2 = (rq0) ct2Var.getCustom(6);
        if (rq0Var2 != null) {
            rq0Var2.set(1, Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0));
        }
        if (z16 && (rq0Var = (rq0) ct2Var.getCustom(6)) != null) {
            rq0Var.set(3, Integer.valueOf(rq0Var.getInteger(3) | 524288));
        }
        ct2Var.set(5, Integer.valueOf((wk5.i0.o(ct2Var.getString(1), ct2Var.getString(4), false, 2, null) || ((Boolean) a20.f118939a.q0().p()).booleanValue()) ? 1 : 0));
        ct2Var.set(7, gVar);
        ct2Var.set(9, i4Var.m());
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        ct2Var.set(14, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        ct2Var.set(15, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        ct2Var.set(12, Long.valueOf(j18));
        if (biz_username.length() > 0) {
            ct2Var.set(8, Integer.valueOf(j18 != 0 ? 23 : 24));
            ct2Var.set(13, biz_username);
        }
        long j19 = (!i4Var.p() || j18 == 0 || j18 == -1) ? j17 : j18;
        rq0 rq0Var3 = (rq0) ct2Var.getCustom(6);
        rq0 rq0Var4 = (rq0) ct2Var.getCustom(6);
        i4Var.h(rq0Var3, ph5.b0.c(new oh5.l(Integer.valueOf(rq0Var4 != null ? rq0Var4.getInteger(1) : 0), Long.valueOf(j19))), null);
        FinderUserPageResponse finderUserPageResponse = new FinderUserPageResponse();
        lVar.f66574a = ct2Var;
        lVar.f66575b = finderUserPageResponse;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderUserPage", "NetSceneFinderUserPage init maxId " + j16 + " username " + username + " pullType " + i16 + " fpMD5 " + str, null);
    }
}

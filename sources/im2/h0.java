package im2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.w5;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wq4.mf2;
import wq4.ns0;

/* loaded from: classes2.dex */
public final class h0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f270971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f270972e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dm.g f270973f;

    public h0(j0 j0Var, List list, dm.g gVar) {
        this.f270971d = j0Var;
        this.f270972e = list;
        this.f270973f = gVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j1.d().s(3870, this);
        j0 j0Var = this.f270971d;
        m2.j(j0Var.f270985h, "errType " + i16 + " , errCode " + i17 + ", errMsg " + str, null);
        kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.cgi.NetSceneFinderOplog");
        w5 w5Var = (w5) n1Var;
        List listO = w5Var.O();
        com.tencent.mm.modelbase.o oVar = w5Var.f235781h;
        kotlin.jvm.internal.o.d(oVar);
        com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderOplogRequest");
        LinkedList list = ((mf2) fVar).getList(2);
        kotlin.jvm.internal.o.f(list, "getCmdList(...)");
        if (i16 == 0 && i17 == 0 && kotlin.jvm.internal.o.b(this.f270972e, list)) {
            Iterator it = listO.iterator();
            int i18 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i18 = -1;
                    break;
                }
                ns0 ns0Var = (ns0) it.next();
                if (ns0Var.getInteger(0) == 1 && ns0Var.getInteger(1) == 0) {
                    break;
                } else {
                    i18++;
                }
            }
            String str2 = j0Var.f270985h;
            dm.g gVar = this.f270973f;
            if (i18 != -1) {
                m2.j(str2, "update coverImg succ", null);
                String field_fileUrl = gVar.field_fileUrl;
                kotlin.jvm.internal.o.f(field_fileUrl, "field_fileUrl");
                j0.e(j0Var, field_fileUrl, true);
                j0Var.b(pj0.u.f327774f);
                return;
            }
            m2.j(str2, "update coverImg failed", null);
            String field_fileUrl2 = gVar.field_fileUrl;
            kotlin.jvm.internal.o.f(field_fileUrl2, "field_fileUrl");
            j0.e(j0Var, field_fileUrl2, false);
            j0Var.b(pj0.u.f327775g);
        }
    }
}
